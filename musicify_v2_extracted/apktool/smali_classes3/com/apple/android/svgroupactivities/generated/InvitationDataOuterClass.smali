.class public final Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$InvitationData;,
        Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$InvitationDataOrBuilder;,
        Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;,
        Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfoOrBuilder;
    }
.end annotation


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field private static final internal_static_HostConnectionInfo_descriptor:Lcom/google/protobuf/q$b;

.field private static final internal_static_HostConnectionInfo_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field private static final internal_static_InvitationData_descriptor:Lcom/google/protobuf/q$b;

.field private static final internal_static_InvitationData_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const-string v0, "\n\u0014InvitationData.proto\"7\n\u0012HostConnectionInfo\u0012\u0011\n\tpublicKey\u0018\u0001 \u0001(\u000c\u0012\u000e\n\u0006handle\u0018\u0002 \u0001(\t\"\u0090\u0001\n\u000eInvitationData\u0012\u0014\n\u000cinvitationID\u0018\u0001 \u0001(\u000c\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u0012\u0015\n\u0008userInfo\u0018\u0003 \u0001(\u000cH\u0000\u0088\u0001\u0001\u0012/\n\u0012hostConnectionInfo\u0018\u0004 \u0001(\u000b2\u0013.HostConnectionInfoB\u000b\n\t_userInfoB/\n-com.apple.android.svgroupactivities.generatedb\u0006proto3"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    new-array v2, v1, [Lcom/google/protobuf/q$h;

    .line 9
    .line 10
    invoke-static {v0, v2}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->descriptor:Lcom/google/protobuf/q$h;

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 29
    .line 30
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->internal_static_HostConnectionInfo_descriptor:Lcom/google/protobuf/q$b;

    .line 31
    .line 32
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 33
    .line 34
    const-string v2, "PublicKey"

    .line 35
    .line 36
    const-string v3, "Handle"

    .line 37
    .line 38
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sput-object v1, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->internal_static_HostConnectionInfo_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/4 v1, 0x1

    .line 56
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 61
    .line 62
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->internal_static_InvitationData_descriptor:Lcom/google/protobuf/q$b;

    .line 63
    .line 64
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 65
    .line 66
    const-string v2, "UserInfo"

    .line 67
    .line 68
    const-string v3, "HostConnectionInfo"

    .line 69
    .line 70
    const-string v4, "InvitationID"

    .line 71
    .line 72
    const-string v5, "DisplayName"

    .line 73
    .line 74
    filled-new-array {v4, v5, v2, v3, v2}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    sput-object v1, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->internal_static_InvitationData_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 82
    .line 83
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic a()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->internal_static_HostConnectionInfo_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic b()Lcom/google/protobuf/I$f;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->internal_static_HostConnectionInfo_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic c()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->internal_static_InvitationData_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic d()Lcom/google/protobuf/I$f;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->internal_static_InvitationData_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getDescriptor()Lcom/google/protobuf/q$h;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
