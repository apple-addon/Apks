.class public final Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$Companion;,
        Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$MembersProxy;,
        Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$ParticipantsProxy;,
        Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$PendingParticipantsProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0013\u0008\u0007\u0018\u0000 :2\u00020\u0001:\u0004:;<=B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000c\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000c\u001a\u00020\nH\u0087\n\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0013H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n\u00a2\u0006\u0004\u0008\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000c\u001a\u00020\nH\u0087\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u000c\u001a\u00020!H\u0007\u00a2\u0006\u0004\u0008#\u0010$J(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u000c\u001a\u00020!H\u0087\n\u00a2\u0006\u0004\u0008%\u0010$J-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020!0\u0013H\u0007\u00a2\u0006\u0004\u0008&\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020!0\u0013H\u0087\n\u00a2\u0006\u0004\u0008\'\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000c\u001a\u00020!H\u0087\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\tH\u0007\u00a2\u0006\u0004\u0008*\u0010\u001fJ\'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+0\t2\u0006\u0010\u000c\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008,\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+0\t2\u0006\u0010\u000c\u001a\u00020\nH\u0087\n\u00a2\u0006\u0004\u0008-\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0013H\u0007\u00a2\u0006\u0004\u0008.\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+0\t2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n\u00a2\u0006\u0004\u0008/\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000c\u001a\u00020\nH\u0087\u0002\u00a2\u0006\u0004\u00080\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+0\tH\u0007\u00a2\u0006\u0004\u00081\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u00102R\u001d\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F\u00a2\u0006\u0006\u001a\u0004\u00083\u00104R\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t8F\u00a2\u0006\u0006\u001a\u0004\u00086\u00104R\u001d\u00109\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+0\t8F\u00a2\u0006\u0006\u001a\u0004\u00088\u00104\u00a8\u0006>"
    }
    d2 = {
        "Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;)V",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;",
        "_build",
        "()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;",
        "Ldh/a;",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
        "Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$ParticipantsProxy;",
        "value",
        "",
        "addParticipants",
        "(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V",
        "add",
        "plusAssignParticipants",
        "plusAssign",
        "",
        "values",
        "addAllParticipants",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllParticipants",
        "",
        "index",
        "setParticipants",
        "(Ldh/a;ILcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V",
        "set",
        "clearParticipants",
        "(Ldh/a;)V",
        "clear",
        "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;",
        "Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$MembersProxy;",
        "addMembers",
        "(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V",
        "plusAssignMembers",
        "addAllMembers",
        "plusAssignAllMembers",
        "setMembers",
        "(Ldh/a;ILcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V",
        "clearMembers",
        "Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$PendingParticipantsProxy;",
        "addPendingParticipants",
        "plusAssignPendingParticipants",
        "addAllPendingParticipants",
        "plusAssignAllPendingParticipants",
        "setPendingParticipants",
        "clearPendingParticipants",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;",
        "getParticipants",
        "()Ldh/a;",
        "participants",
        "getMembers",
        "members",
        "getPendingParticipants",
        "pendingParticipants",
        "Companion",
        "ParticipantsProxy",
        "MembersProxy",
        "PendingParticipantsProxy",
        "SV_GroupActivities_release"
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
.field public static final Companion:Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;-><init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf;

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

.method public final synthetic addAllMembers(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->addAllMembers(Ljava/lang/Iterable;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->addAllParticipants(Ljava/lang/Iterable;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllPendingParticipants(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->addAllPendingParticipants(Ljava/lang/Iterable;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addMembers(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->addMembers(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addParticipants(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->addParticipants(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addPendingParticipants(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->addPendingParticipants(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic clearMembers(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->clearMembers()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->clearParticipants()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearPendingParticipants(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->clearPendingParticipants()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic getMembers()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->getMembersList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getMembersList(...)"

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

.method public final synthetic getParticipants()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->getParticipantsList()Ljava/util/List;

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

.method public final synthetic getPendingParticipants()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->getPendingParticipantsList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getPendingParticipantsList(...)"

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

.method public final synthetic plusAssignAllMembers(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;",
            "Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$MembersProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->addAllMembers(Ldh/a;Ljava/lang/Iterable;)V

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
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            "Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$ParticipantsProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->addAllParticipants(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllPendingParticipants(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            "Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$PendingParticipantsProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->addAllPendingParticipants(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignMembers(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;",
            "Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$MembersProxy;",
            ">;",
            "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->addMembers(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignParticipants(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            "Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$ParticipantsProxy;",
            ">;",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->addParticipants(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignPendingParticipants(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            "Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl$PendingParticipantsProxy;",
            ">;",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->addPendingParticipants(Ldh/a;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic setMembers(Ldh/a;ILcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->setMembers(ILcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setParticipants(Ldh/a;ILcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->setParticipants(ILcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setPendingParticipants(Ldh/a;ILcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionMemberSyncMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;->setPendingParticipants(ILcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionMemberSyncMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method
