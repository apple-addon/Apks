.class public final Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\u000c\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\rR$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00158G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;",
        "",
        "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;)V",
        "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;",
        "_build",
        "()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;",
        "",
        "clearPublicKey",
        "()V",
        "clearHandle",
        "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;",
        "Lcom/google/protobuf/h;",
        "value",
        "getPublicKey",
        "()Lcom/google/protobuf/h;",
        "setPublicKey",
        "(Lcom/google/protobuf/h;)V",
        "publicKey",
        "",
        "getHandle",
        "()Ljava/lang/String;",
        "setHandle",
        "(Ljava/lang/String;)V",
        "handle",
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
.field public static final Companion:Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;->Companion:Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;-><init>(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->build()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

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

.method public final clearHandle()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clearHandle()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearPublicKey()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clearPublicKey()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getHandle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->getHandle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getHandle(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getPublicKey()Lcom/google/protobuf/h;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->getPublicKey()Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getPublicKey(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final setHandle(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->setHandle(Ljava/lang/String;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setPublicKey(Lcom/google/protobuf/h;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/HostConnectionInfoKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->setPublicKey(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
