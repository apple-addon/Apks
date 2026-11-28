.class public final Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000fR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;)V",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;",
        "_build",
        "()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;",
        "",
        "clearSignature",
        "()V",
        "",
        "hasSignature",
        "()Z",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;",
        "Lcom/google/protobuf/h;",
        "value",
        "getSignature",
        "()Lcom/google/protobuf/h;",
        "setSignature",
        "(Lcom/google/protobuf/h;)V",
        "signature",
        "Companion",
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
.field public static final Companion:Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl;-><init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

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

.method public final clearSignature()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clearSignature()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getSignature()Lcom/google/protobuf/h;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->getSignature()Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSignature(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final hasSignature()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->hasSignature()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setSignature(Lcom/google/protobuf/h;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionLeaderDiscoveryMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->setSignature(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
