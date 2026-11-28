.class public final Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0008\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;",
        "",
        "_builder",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;",
        "<init>",
        "(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;)V",
        "_build",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;",
        "value",
        "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;",
        "identity",
        "getIdentity",
        "()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;",
        "setIdentity",
        "(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V",
        "clearIdentity",
        "",
        "hasIdentity",
        "",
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
.field public static final Companion:Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;-><init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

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

.method public final clearIdentity()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;->clearIdentity()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getIdentity(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final hasIdentity()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;->hasIdentity()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setIdentity(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/GroupSessionIdentityShareMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;->setIdentity(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
