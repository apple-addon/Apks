.class public final Lxc/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lwc/b;
.implements Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxc/d$a;,
        Lxc/d$b;,
        Lxc/d$c;
    }
.end annotation


# static fields
.field public static final o:Lxc/d$a;


# instance fields
.field public final a:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;

.field public final b:LUj/d;

.field public c:Lwc/b$b;

.field public d:I

.field public e:Lxc/d$b;

.field public final f:Ljava/util/LinkedHashSet;

.field public g:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

.field public h:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

.field public i:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

.field public j:[Lwc/a;

.field public k:LNj/J0;

.field public final l:Ljava/util/LinkedHashSet;

.field public m:Ljava/lang/String;

.field public final n:LPj/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lxc/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lxc/d;->o:Lxc/d$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxc/d;->a:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;

    .line 5
    .line 6
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 7
    .line 8
    sget-object v0, LXj/b;->b:LXj/b;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, LXj/b;->v0(ILjava/lang/String;)LNj/C;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lxc/d;->b:LUj/d;

    .line 21
    .line 22
    sget-object v0, Lwc/b$b;->IDLE:Lwc/b$b;

    .line 23
    .line 24
    iput-object v0, p0, Lxc/d;->c:Lwc/b$b;

    .line 25
    .line 26
    const/4 v0, -0x1

    .line 27
    iput v0, p0, Lxc/d;->d:I

    .line 28
    .line 29
    sget-object v0, Lxc/d$b;->CLOSED:Lxc/d$b;

    .line 30
    .line 31
    iput-object v0, p0, Lxc/d;->e:Lxc/d$b;

    .line 32
    .line 33
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lxc/d;->f:Ljava/util/LinkedHashSet;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    new-array v1, v0, [Lwc/a;

    .line 42
    .line 43
    iput-object v1, p0, Lxc/d;->j:[Lwc/a;

    .line 44
    .line 45
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 46
    .line 47
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v1, p0, Lxc/d;->l:Ljava/util/LinkedHashSet;

    .line 51
    .line 52
    const/4 v1, 0x7

    .line 53
    invoke-static {v0, v1, v2}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lxc/d;->n:LPj/c;

    .line 58
    .line 59
    invoke-interface {p1, p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;->addListener(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method


# virtual methods
.method public final a([B)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;->newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "newBuilder(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$Builder;)Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType;->RemoteControl:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl;->setMessageType(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType;)V

    .line 19
    .line 20
    .line 21
    array-length v1, p1

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-static {p1, v2, v1}, Lcom/google/protobuf/h;->f([BII)Lcom/google/protobuf/h$h;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, p1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl;->setPayload(Lcom/google/protobuf/h;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl;->_build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lcom/google/protobuf/b;->toByteArray()[B

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "toByteArray(...)"

    .line 39
    .line 40
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lxc/d;->f([B)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lxc/d;->c:Lwc/b$b;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lxc/d;->c:Lwc/b$b;

    .line 7
    .line 8
    sget-object v1, Lwc/b$b;->INITIALIZED:Lwc/b$b;

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl;->Companion:Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl$Companion;

    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->newBuilder()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "newBuilder(...)"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;)Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p4}, Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl;->setIdentifier(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    sget-object p4, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;->BasicIdentity:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;

    .line 31
    .line 32
    invoke-virtual {v0, p4}, Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl;->setType(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p3}, Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl;->setDisplayName(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/UserIdentityProtobufKt$Dsl;->_build()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 39
    .line 40
    .line 41
    move-result-object p4

    .line 42
    iput-object p4, p0, Lxc/d;->g:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 43
    .line 44
    sget-object p4, Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl;->Companion:Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl$Companion;

    .line 45
    .line 46
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p4, v0}, Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;)Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl;

    .line 54
    .line 55
    .line 56
    move-result-object p4

    .line 57
    iget-object v0, p0, Lxc/d;->g:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 58
    .line 59
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p4, v0}, Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl;->setIdentity(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p4}, Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl;->_build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    .line 66
    .line 67
    .line 68
    move-result-object p4

    .line 69
    invoke-virtual {p4}, Lcom/google/protobuf/b;->toByteArray()[B

    .line 70
    .line 71
    .line 72
    move-result-object p4

    .line 73
    const/4 v0, 0x2

    .line 74
    invoke-static {p4, v0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p4

    .line 78
    const-string v0, "FasySyncConnectionWrapper.createSession(\""

    .line 79
    .line 80
    const-string v1, "\", \""

    .line 81
    .line 82
    invoke-static {v0, p1, v1, p2, v1}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    const-string p2, "\", \"com.apple.private.alloy.groupRemoteControl.cloud\", \"com.apple.private.alloy.groupRemoteControl.session\", \""

    .line 87
    .line 88
    const-string v0, "\", \"\")"

    .line 89
    .line 90
    invoke-static {p1, p3, p2, p4, v0}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    new-instance p2, LS/Q;

    .line 95
    .line 96
    const/4 p3, 0x6

    .line 97
    invoke-direct {p2, p0, p3}, LS/Q;-><init>(Ljava/lang/Object;I)V

    .line 98
    .line 99
    .line 100
    iget-object p3, p0, Lxc/d;->a:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;

    .line 101
    .line 102
    invoke-interface {p3, p1, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;->evaluateJavaScript(Ljava/lang/String;Loi/l;)V

    .line 103
    .line 104
    .line 105
    sget-object p1, Lwc/b$b;->CONNECTING:Lwc/b$b;

    .line 106
    .line 107
    invoke-virtual {p0, p1}, Lxc/d;->g(Lwc/b$b;)V

    .line 108
    .line 109
    .line 110
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lxc/d;->c:Lwc/b$b;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lxc/d;->c:Lwc/b$b;

    .line 7
    .line 8
    sget-object v1, Lwc/b$b;->CONNECTING:Lwc/b$b;

    .line 9
    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    sget-object v1, Lwc/b$b;->CONNECTED:Lwc/b$b;

    .line 13
    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 19
    new-array v0, v0, [Lwc/a;

    .line 20
    .line 21
    iput-object v0, p0, Lxc/d;->j:[Lwc/a;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Lxc/d;->g:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 25
    .line 26
    iput-object v0, p0, Lxc/d;->h:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 27
    .line 28
    iput-object v0, p0, Lxc/d;->i:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 29
    .line 30
    iput-object v0, p0, Lxc/d;->m:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v1, p0, Lxc/d;->k:LNj/J0;

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1, v0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget-object v0, p0, Lxc/d;->l:Ljava/util/LinkedHashSet;

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 42
    .line 43
    .line 44
    iget v0, p0, Lxc/d;->d:I

    .line 45
    .line 46
    const-string v1, "FasySyncConnectionWrapper.close("

    .line 47
    .line 48
    const-string v2, ")"

    .line 49
    .line 50
    invoke-static {v0, v1, v2}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v1, Lbb/a;

    .line 55
    .line 56
    const/16 v2, 0x9

    .line 57
    .line 58
    invoke-direct {v1, p0, v2}, Lbb/a;-><init>(Ljava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    iget-object v2, p0, Lxc/d;->a:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;

    .line 62
    .line 63
    invoke-interface {v2, v0, v1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;->evaluateJavaScript(Ljava/lang/String;Loi/l;)V

    .line 64
    .line 65
    .line 66
    const/4 v0, -0x1

    .line 67
    iput v0, p0, Lxc/d;->d:I

    .line 68
    .line 69
    return-void
.end method

.method public final d(Lwc/b$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lxc/d;->f:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lxc/d;->f:Ljava/util/LinkedHashSet;

    .line 5
    .line 6
    invoke-interface {v1, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lxc/d;->f:Ljava/util/LinkedHashSet;

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Set;->size()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    monitor-exit v0

    .line 18
    throw p0
.end method

.method public final e()V
    .locals 4

    .line 1
    iget-object v0, p0, Lxc/d;->f:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lxc/d;->b:LUj/d;

    .line 5
    .line 6
    new-instance v2, Lxc/d$d;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v2, p0, v3}, Lxc/d$d;-><init>(Lxc/d;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x3

    .line 13
    invoke-static {v1, v3, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    monitor-exit v0

    .line 20
    throw p0
.end method

.method public final f([B)V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {p1, v0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget v0, p0, Lxc/d;->d:I

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v2, "FasySyncConnectionWrapper.sendMessage("

    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, ", \""

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string p1, "\")"

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object p0, p0, Lxc/d;->a:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;

    .line 36
    .line 37
    invoke-interface {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;->evaluateJavaScript(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final g(Lwc/b$b;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lxc/d;->c:Lwc/b$b;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lxc/d;->c:Lwc/b$b;

    .line 6
    .line 7
    iget-object v1, p0, Lxc/d;->f:Ljava/util/LinkedHashSet;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    iget-object v2, p0, Lxc/d;->b:LUj/d;

    .line 11
    .line 12
    new-instance v3, Lxc/g;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct {v3, v0, p1, p0, v4}, Lxc/g;-><init>(Lwc/b$b;Lwc/b$b;Lxc/d;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    invoke-static {v2, v4, v4, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    monitor-exit v1

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    monitor-exit v1

    .line 26
    throw p0

    .line 27
    :cond_0
    return-void
.end method

.method public final h()V
    .locals 5

    .line 1
    iget-object v0, p0, Lxc/d;->e:Lxc/d$b;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lxc/d;->e:Lxc/d$b;

    .line 7
    .line 8
    sget-object v1, Lxc/d$b;->OPEN:Lxc/d$b;

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lxc/d;->k:LNj/J0;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 17
    .line 18
    new-instance v1, Lxc/d$e;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, p0, v2}, Lxc/d$e;-><init>(Lxc/d;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    iget-object v4, p0, Lxc/d;->b:LUj/d;

    .line 26
    .line 27
    invoke-static {v4, v0, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lxc/d;->k:LNj/J0;

    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final onHandleError(Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p0, "error"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onHandleEvent(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, -0x50ea1e94

    .line 11
    .line 12
    .line 13
    if-eq v0, v1, :cond_3

    .line 14
    .line 15
    const v1, -0x2e3b8148

    .line 16
    .line 17
    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const v1, 0x34264a

    .line 21
    .line 22
    .line 23
    if-eq v0, v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v0, "open"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_4

    .line 33
    .line 34
    sget-object p1, Lxc/d$b;->OPEN:Lxc/d$b;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const-string v0, "connecting"

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    sget-object p1, Lxc/d$b;->CONNECTING:Lxc/d$b;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    const-string v0, "closed"

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_5

    .line 56
    .line 57
    :cond_4
    :goto_0
    iget-object p1, p0, Lxc/d;->e:Lxc/d$b;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_5
    sget-object p1, Lxc/d$b;->CLOSED:Lxc/d$b;

    .line 61
    .line 62
    :goto_1
    iput-object p1, p0, Lxc/d;->e:Lxc/d$b;

    .line 63
    .line 64
    sget-object v0, Lxc/d$c;->b:[I

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    aget p1, v0, p1

    .line 71
    .line 72
    const/4 v0, 0x1

    .line 73
    if-eq p1, v0, :cond_7

    .line 74
    .line 75
    const/4 v0, 0x2

    .line 76
    if-eq p1, v0, :cond_8

    .line 77
    .line 78
    const/4 v0, 0x3

    .line 79
    if-ne p1, v0, :cond_6

    .line 80
    .line 81
    invoke-virtual {p0}, Lxc/d;->c()V

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_6
    new-instance p0, Lai/n;

    .line 86
    .line 87
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 88
    .line 89
    .line 90
    throw p0

    .line 91
    :cond_7
    invoke-virtual {p0}, Lxc/d;->h()V

    .line 92
    .line 93
    .line 94
    :cond_8
    :goto_2
    iget-object p0, p0, Lxc/d;->e:Lxc/d$b;

    .line 95
    .line 96
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final onHandleMessage(Ljava/lang/String;Ljava/lang/String;)V
    .locals 12

    .line 1
    const-string v0, "participantId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "message"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {p2, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-static {p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;->parseFrom([B)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;->getMessageType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lxc/d;->m:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    :cond_0
    iput-object p1, p0, Lxc/d;->m:Ljava/lang/String;

    .line 38
    .line 39
    :cond_1
    invoke-virtual {p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;->getMessageType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-nez p1, :cond_2

    .line 44
    .line 45
    const/4 p1, -0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    sget-object v1, Lxc/d$c;->a:[I

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    aget p1, v1, p1

    .line 54
    .line 55
    :goto_0
    const/4 v1, 0x1

    .line 56
    const/4 v2, 0x0

    .line 57
    if-eq p1, v1, :cond_1f

    .line 58
    .line 59
    const/4 v3, 0x3

    .line 60
    if-eq p1, v3, :cond_1d

    .line 61
    .line 62
    const/4 v4, 0x4

    .line 63
    if-eq p1, v4, :cond_6

    .line 64
    .line 65
    const/4 v0, 0x5

    .line 66
    if-eq p1, v0, :cond_4

    .line 67
    .line 68
    const/4 v0, 0x6

    .line 69
    if-eq p1, v0, :cond_3

    .line 70
    .line 71
    goto/16 :goto_12

    .line 72
    .line 73
    :cond_3
    iget-object p1, p0, Lxc/d;->c:Lwc/b$b;

    .line 74
    .line 75
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lxc/d;->c:Lwc/b$b;

    .line 79
    .line 80
    sget-object v0, Lwc/b$b;->CONNECTED:Lwc/b$b;

    .line 81
    .line 82
    if-ne p1, v0, :cond_21

    .line 83
    .line 84
    invoke-virtual {p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;->getPayload()Lcom/google/protobuf/h;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Lcom/google/protobuf/h;->A()[B

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const-string p2, "toByteArray(...)"

    .line 93
    .line 94
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iget-object p2, p0, Lxc/d;->f:Ljava/util/LinkedHashSet;

    .line 98
    .line 99
    monitor-enter p2

    .line 100
    :try_start_0
    iget-object v0, p0, Lxc/d;->b:LUj/d;

    .line 101
    .line 102
    new-instance v1, Lxc/f;

    .line 103
    .line 104
    invoke-direct {v1, p1, p0, v2}, Lxc/f;-><init>([BLxc/d;Lkotlin/coroutines/Continuation;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    .line 109
    .line 110
    monitor-exit p2

    .line 111
    return-void

    .line 112
    :catchall_0
    move-exception p0

    .line 113
    monitor-exit p2

    .line 114
    throw p0

    .line 115
    :cond_4
    iget-object p1, p0, Lxc/d;->c:Lwc/b$b;

    .line 116
    .line 117
    invoke-virtual {p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;->getPayload()Lcom/google/protobuf/h;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {p2}, Lcom/google/protobuf/h;->size()I

    .line 122
    .line 123
    .line 124
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, Lxc/d;->c:Lwc/b$b;

    .line 128
    .line 129
    sget-object p2, Lwc/b$b;->CONNECTING:Lwc/b$b;

    .line 130
    .line 131
    if-eq p1, p2, :cond_5

    .line 132
    .line 133
    sget-object p2, Lwc/b$b;->CONNECTED:Lwc/b$b;

    .line 134
    .line 135
    if-ne p1, p2, :cond_21

    .line 136
    .line 137
    :cond_5
    invoke-virtual {p0}, Lxc/d;->e()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Lxc/d;->c()V

    .line 141
    .line 142
    .line 143
    sget-object p1, Lwc/b$b;->INITIALIZED:Lwc/b$b;

    .line 144
    .line 145
    invoke-virtual {p0, p1}, Lxc/d;->g(Lwc/b$b;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_6
    iget-object p1, p0, Lxc/d;->c:Lwc/b$b;

    .line 150
    .line 151
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;->getPayload()Lcom/google/protobuf/h;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;->parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    const-string p2, "parseFrom(...)"

    .line 163
    .line 164
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1}, Lcom/google/protobuf/a;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    iget-object p2, p0, Lxc/d;->c:Lwc/b$b;

    .line 171
    .line 172
    sget-object v4, Lwc/b$b;->CONNECTING:Lwc/b$b;

    .line 173
    .line 174
    if-ne p2, v4, :cond_7

    .line 175
    .line 176
    sget-object p2, Lwc/b$b;->CONNECTED:Lwc/b$b;

    .line 177
    .line 178
    invoke-virtual {p0, p2}, Lxc/d;->g(Lwc/b$b;)V

    .line 179
    .line 180
    .line 181
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;->getParticipantsList()Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    const-string v4, "getParticipantsList(...)"

    .line 186
    .line 187
    invoke-static {p2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    check-cast p2, Ljava/lang/Iterable;

    .line 191
    .line 192
    new-instance v5, Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    :cond_8
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 202
    .line 203
    .line 204
    move-result v6

    .line 205
    if-eqz v6, :cond_a

    .line 206
    .line 207
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    move-object v7, v6

    .line 212
    check-cast v7, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 213
    .line 214
    invoke-virtual {v7}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    iget-object v8, p0, Lxc/d;->i:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 219
    .line 220
    if-eqz v8, :cond_9

    .line 221
    .line 222
    invoke-virtual {v8}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    goto :goto_2

    .line 227
    :cond_9
    move-object v8, v2

    .line 228
    :goto_2
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v7

    .line 232
    if-eqz v7, :cond_8

    .line 233
    .line 234
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    goto :goto_1

    .line 238
    :cond_a
    new-instance p2, Ljava/util/ArrayList;

    .line 239
    .line 240
    const/16 v6, 0xa

    .line 241
    .line 242
    invoke-static {v5, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 243
    .line 244
    .line 245
    move-result v7

    .line 246
    invoke-direct {p2, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 254
    .line 255
    .line 256
    move-result v7

    .line 257
    if-eqz v7, :cond_d

    .line 258
    .line 259
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v7

    .line 263
    check-cast v7, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 264
    .line 265
    invoke-virtual {v7}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v8

    .line 269
    iget-object v9, p0, Lxc/d;->h:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 270
    .line 271
    if-eqz v9, :cond_b

    .line 272
    .line 273
    invoke-virtual {v9}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v9

    .line 277
    goto :goto_4

    .line 278
    :cond_b
    move-object v9, v2

    .line 279
    :goto_4
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v8

    .line 283
    if-eqz v8, :cond_c

    .line 284
    .line 285
    move v8, v3

    .line 286
    goto :goto_5

    .line 287
    :cond_c
    move v8, v1

    .line 288
    :goto_5
    invoke-static {v7, v8, v0}, Lxc/b;->a(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;IZ)Lwc/a;

    .line 289
    .line 290
    .line 291
    move-result-object v7

    .line 292
    invoke-virtual {p2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    goto :goto_3

    .line 296
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;->getPendingParticipantsList()Ljava/util/List;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 301
    .line 302
    .line 303
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;->getPendingParticipantsList()Ljava/util/List;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    const-string v7, "getPendingParticipantsList(...)"

    .line 308
    .line 309
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    check-cast v5, Ljava/lang/Iterable;

    .line 313
    .line 314
    new-instance v7, Ljava/util/ArrayList;

    .line 315
    .line 316
    invoke-static {v5, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 317
    .line 318
    .line 319
    move-result v8

    .line 320
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 321
    .line 322
    .line 323
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 324
    .line 325
    .line 326
    move-result-object v5

    .line 327
    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 328
    .line 329
    .line 330
    move-result v8

    .line 331
    const/4 v9, 0x2

    .line 332
    if-eqz v8, :cond_10

    .line 333
    .line 334
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v8

    .line 338
    check-cast v8, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 339
    .line 340
    invoke-virtual {v8}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v10

    .line 344
    iget-object v11, p0, Lxc/d;->h:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 345
    .line 346
    if-eqz v11, :cond_e

    .line 347
    .line 348
    invoke-virtual {v11}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v11

    .line 352
    goto :goto_7

    .line 353
    :cond_e
    move-object v11, v2

    .line 354
    :goto_7
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v10

    .line 358
    if-eqz v10, :cond_f

    .line 359
    .line 360
    goto :goto_8

    .line 361
    :cond_f
    move v9, v0

    .line 362
    :goto_8
    invoke-static {v8, v9, v1}, Lxc/b;->a(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;IZ)Lwc/a;

    .line 363
    .line 364
    .line 365
    move-result-object v8

    .line 366
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    goto :goto_6

    .line 370
    :cond_10
    new-instance v1, Lxc/e;

    .line 371
    .line 372
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 373
    .line 374
    .line 375
    invoke-static {v7, v1}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;->getParticipantsList()Ljava/util/List;

    .line 380
    .line 381
    .line 382
    move-result-object v5

    .line 383
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 384
    .line 385
    .line 386
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;->getParticipantsList()Ljava/util/List;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    check-cast p1, Ljava/lang/Iterable;

    .line 394
    .line 395
    new-instance v4, Ljava/util/ArrayList;

    .line 396
    .line 397
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 398
    .line 399
    .line 400
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 401
    .line 402
    .line 403
    move-result-object p1

    .line 404
    :cond_11
    :goto_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 405
    .line 406
    .line 407
    move-result v5

    .line 408
    if-eqz v5, :cond_13

    .line 409
    .line 410
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v5

    .line 414
    move-object v7, v5

    .line 415
    check-cast v7, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 416
    .line 417
    invoke-virtual {v7}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v7

    .line 421
    iget-object v8, p0, Lxc/d;->i:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 422
    .line 423
    if-eqz v8, :cond_12

    .line 424
    .line 425
    invoke-virtual {v8}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v8

    .line 429
    goto :goto_a

    .line 430
    :cond_12
    move-object v8, v2

    .line 431
    :goto_a
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    move-result v7

    .line 435
    if-nez v7, :cond_11

    .line 436
    .line 437
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    goto :goto_9

    .line 441
    :cond_13
    new-instance p1, Ljava/util/ArrayList;

    .line 442
    .line 443
    invoke-static {v4, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 444
    .line 445
    .line 446
    move-result v5

    .line 447
    invoke-direct {p1, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 451
    .line 452
    .line 453
    move-result-object v4

    .line 454
    :goto_b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 455
    .line 456
    .line 457
    move-result v5

    .line 458
    if-eqz v5, :cond_16

    .line 459
    .line 460
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v5

    .line 464
    check-cast v5, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 465
    .line 466
    invoke-virtual {v5}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v6

    .line 470
    iget-object v7, p0, Lxc/d;->h:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 471
    .line 472
    if-eqz v7, :cond_14

    .line 473
    .line 474
    invoke-virtual {v7}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v7

    .line 478
    goto :goto_c

    .line 479
    :cond_14
    move-object v7, v2

    .line 480
    :goto_c
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result v6

    .line 484
    if-eqz v6, :cond_15

    .line 485
    .line 486
    move v6, v9

    .line 487
    goto :goto_d

    .line 488
    :cond_15
    move v6, v0

    .line 489
    :goto_d
    invoke-static {v5, v6, v0}, Lxc/b;->a(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;IZ)Lwc/a;

    .line 490
    .line 491
    .line 492
    move-result-object v5

    .line 493
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 494
    .line 495
    .line 496
    goto :goto_b

    .line 497
    :cond_16
    new-instance v4, LRe/J1;

    .line 498
    .line 499
    const/4 v5, 0x1

    .line 500
    invoke-direct {v4, v5}, LRe/J1;-><init>(I)V

    .line 501
    .line 502
    .line 503
    invoke-static {p1, v4}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 504
    .line 505
    .line 506
    move-result-object p1

    .line 507
    check-cast v1, Ljava/lang/Iterable;

    .line 508
    .line 509
    invoke-static {v1, p2}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 510
    .line 511
    .line 512
    move-result-object p2

    .line 513
    check-cast p1, Ljava/lang/Iterable;

    .line 514
    .line 515
    invoke-static {p1, p2}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 516
    .line 517
    .line 518
    move-result-object p1

    .line 519
    new-array p2, v0, [Lwc/a;

    .line 520
    .line 521
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object p1

    .line 525
    check-cast p1, [Lwc/a;

    .line 526
    .line 527
    iget-object p2, p0, Lxc/d;->j:[Lwc/a;

    .line 528
    .line 529
    invoke-static {p2, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result p2

    .line 533
    if-nez p2, :cond_17

    .line 534
    .line 535
    iput-object p1, p0, Lxc/d;->j:[Lwc/a;

    .line 536
    .line 537
    iget-object p1, p0, Lxc/d;->f:Ljava/util/LinkedHashSet;

    .line 538
    .line 539
    monitor-enter p1

    .line 540
    :try_start_1
    iget-object p2, p0, Lxc/d;->b:LUj/d;

    .line 541
    .line 542
    new-instance v1, Lxc/h;

    .line 543
    .line 544
    invoke-direct {v1, p0, v2}, Lxc/h;-><init>(Lxc/d;Lkotlin/coroutines/Continuation;)V

    .line 545
    .line 546
    .line 547
    invoke-static {p2, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 548
    .line 549
    .line 550
    monitor-exit p1

    .line 551
    goto :goto_e

    .line 552
    :catchall_1
    move-exception p0

    .line 553
    monitor-exit p1

    .line 554
    throw p0

    .line 555
    :cond_17
    :goto_e
    iget-object p1, p0, Lxc/d;->j:[Lwc/a;

    .line 556
    .line 557
    array-length p2, p1

    .line 558
    :goto_f
    if-ge v0, p2, :cond_1a

    .line 559
    .line 560
    aget-object v1, p1, v0

    .line 561
    .line 562
    iget-object v3, v1, Lwc/a;->a:Ljava/lang/String;

    .line 563
    .line 564
    iget-object v4, p0, Lxc/d;->i:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 565
    .line 566
    if-eqz v4, :cond_18

    .line 567
    .line 568
    invoke-virtual {v4}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 569
    .line 570
    .line 571
    move-result-object v4

    .line 572
    if-eqz v4, :cond_18

    .line 573
    .line 574
    invoke-virtual {v4}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getIdentifier()Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v4

    .line 578
    goto :goto_10

    .line 579
    :cond_18
    move-object v4, v2

    .line 580
    :goto_10
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 581
    .line 582
    .line 583
    move-result v3

    .line 584
    if-eqz v3, :cond_19

    .line 585
    .line 586
    goto :goto_11

    .line 587
    :cond_19
    add-int/lit8 v0, v0, 0x1

    .line 588
    .line 589
    goto :goto_f

    .line 590
    :cond_1a
    move-object v1, v2

    .line 591
    :goto_11
    if-eqz v1, :cond_1c

    .line 592
    .line 593
    iget-object p1, p0, Lxc/d;->k:LNj/J0;

    .line 594
    .line 595
    if-eqz p1, :cond_1b

    .line 596
    .line 597
    invoke-virtual {p1, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 598
    .line 599
    .line 600
    :cond_1b
    iput-object v2, p0, Lxc/d;->k:LNj/J0;

    .line 601
    .line 602
    return-void

    .line 603
    :cond_1c
    invoke-virtual {p0}, Lxc/d;->h()V

    .line 604
    .line 605
    .line 606
    return-void

    .line 607
    :cond_1d
    iget-object p1, p0, Lxc/d;->c:Lwc/b$b;

    .line 608
    .line 609
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    invoke-virtual {p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;->getPayload()Lcom/google/protobuf/h;

    .line 613
    .line 614
    .line 615
    move-result-object p1

    .line 616
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    .line 617
    .line 618
    .line 619
    move-result-object p1

    .line 620
    const-string p2, "parseFrom(...)"

    .line 621
    .line 622
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 623
    .line 624
    .line 625
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 626
    .line 627
    .line 628
    move-result-object p2

    .line 629
    iput-object p2, p0, Lxc/d;->i:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 630
    .line 631
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 632
    .line 633
    .line 634
    move-result-object p2

    .line 635
    iput-object p2, p0, Lxc/d;->h:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 636
    .line 637
    invoke-virtual {p1}, Lcom/google/protobuf/a;->toString()Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    iget-object p1, p0, Lxc/d;->c:Lwc/b$b;

    .line 641
    .line 642
    sget-object p2, Lwc/b$b;->CONNECTING:Lwc/b$b;

    .line 643
    .line 644
    if-ne p1, p2, :cond_21

    .line 645
    .line 646
    sget-object p1, Lwc/b$b;->CONNECTED:Lwc/b$b;

    .line 647
    .line 648
    invoke-virtual {p0, p1}, Lxc/d;->g(Lwc/b$b;)V

    .line 649
    .line 650
    .line 651
    iget-object p1, p0, Lxc/d;->i:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 652
    .line 653
    if-eqz p1, :cond_21

    .line 654
    .line 655
    iget-object p1, p0, Lxc/d;->k:LNj/J0;

    .line 656
    .line 657
    if-eqz p1, :cond_1e

    .line 658
    .line 659
    invoke-virtual {p1, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 660
    .line 661
    .line 662
    :cond_1e
    iput-object v2, p0, Lxc/d;->k:LNj/J0;

    .line 663
    .line 664
    return-void

    .line 665
    :cond_1f
    invoke-virtual {p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;->getPayload()Lcom/google/protobuf/h;

    .line 666
    .line 667
    .line 668
    move-result-object p1

    .line 669
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    .line 670
    .line 671
    .line 672
    move-result-object p1

    .line 673
    const-string p2, "parseFrom(...)"

    .line 674
    .line 675
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 676
    .line 677
    .line 678
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    iget-object p1, p0, Lxc/d;->k:LNj/J0;

    .line 682
    .line 683
    if-eqz p1, :cond_20

    .line 684
    .line 685
    invoke-virtual {p1, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 686
    .line 687
    .line 688
    :cond_20
    iput-object v2, p0, Lxc/d;->k:LNj/J0;

    .line 689
    .line 690
    iget-object p1, p0, Lxc/d;->g:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 691
    .line 692
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    iget-object p1, p0, Lxc/d;->g:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 696
    .line 697
    if-eqz p1, :cond_21

    .line 698
    .line 699
    sget-object p2, Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl$Companion;

    .line 700
    .line 701
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;->newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$Builder;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    const-string v1, "newBuilder(...)"

    .line 706
    .line 707
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {p2, v0}, Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$Builder;)Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl;

    .line 711
    .line 712
    .line 713
    move-result-object p2

    .line 714
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType;->IdentityShare:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType;

    .line 715
    .line 716
    invoke-virtual {p2, v0}, Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl;->setMessageType(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf$GroupSessionFastSyncMessageType;)V

    .line 717
    .line 718
    .line 719
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl$Companion;

    .line 720
    .line 721
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    .line 722
    .line 723
    .line 724
    move-result-object v2

    .line 725
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v0, v2}, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;)Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;

    .line 729
    .line 730
    .line 731
    move-result-object v0

    .line 732
    invoke-virtual {v0, p1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;->setIdentity(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V

    .line 733
    .line 734
    .line 735
    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;->_build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    .line 736
    .line 737
    .line 738
    move-result-object p1

    .line 739
    invoke-virtual {p1}, Lcom/google/protobuf/b;->toByteString()Lcom/google/protobuf/h;

    .line 740
    .line 741
    .line 742
    move-result-object p1

    .line 743
    invoke-virtual {p2, p1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl;->setPayload(Lcom/google/protobuf/h;)V

    .line 744
    .line 745
    .line 746
    invoke-virtual {p2}, Lcom/apple/android/svgroupactivities/generated/GroupSessionFastSyncMessageProtobufKt$Dsl;->_build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionFastSyncMessageProtobuf;

    .line 747
    .line 748
    .line 749
    move-result-object p1

    .line 750
    invoke-virtual {p1}, Lcom/google/protobuf/b;->toByteArray()[B

    .line 751
    .line 752
    .line 753
    move-result-object p1

    .line 754
    const-string p2, "toByteArray(...)"

    .line 755
    .line 756
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 757
    .line 758
    .line 759
    invoke-virtual {p0, p1}, Lxc/d;->f([B)V

    .line 760
    .line 761
    .line 762
    :cond_21
    :goto_12
    return-void
.end method

.method public final onHandleParticipantsAdded(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "participants"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/String;

    .line 24
    .line 25
    iget-object v1, p0, Lxc/d;->l:Ljava/util/LinkedHashSet;

    .line 26
    .line 27
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public final onHandleParticipantsRemoved(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "participants"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/String;

    .line 24
    .line 25
    iget-object v1, p0, Lxc/d;->l:Ljava/util/LinkedHashSet;

    .line 26
    .line 27
    invoke-interface {v1, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lxc/d;->m:Ljava/lang/String;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-static {v1, v0, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    iput-object v0, p0, Lxc/d;->m:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p0}, Lxc/d;->h()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void
.end method

.method public final onPageLoadComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Lxc/d;->c:Lwc/b$b;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lxc/d;->c:Lwc/b$b;

    .line 7
    .line 8
    sget-object v1, Lwc/b$b;->IDLE:Lwc/b$b;

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    sget-object v0, Lwc/b$b;->INITIALIZED:Lwc/b$b;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lxc/d;->g(Lwc/b$b;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onPageLoadError()V
    .locals 0

    .line 1
    iget-object p0, p0, Lxc/d;->c:Lwc/b$b;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final state()Lwc/b$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lxc/d;->c:Lwc/b$b;

    .line 2
    .line 3
    return-object p0
.end method
