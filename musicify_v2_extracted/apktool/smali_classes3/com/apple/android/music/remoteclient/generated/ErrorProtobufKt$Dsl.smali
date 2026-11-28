.class public final Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$Companion;,
        Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$UnderlyingErrorsProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0016\u0008\u0007\u0018\u0000 @2\u00020\u0001:\u0002@AB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ\'\u0010\u001a\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J(\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0087\n\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J-\u0010!\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u001dH\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 J.\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u001dH\u0087\n\u00a2\u0006\u0004\u0008\"\u0010 J0\u0010\'\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0006H\u0087\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u001f\u0010*\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015H\u0007\u00a2\u0006\u0004\u0008(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010+R$\u00101\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020,8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008-\u0010.\"\u0004\u0008/\u00100R$\u00106\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020#8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00082\u00103\"\u0004\u00084\u00105R$\u00109\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020,8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00087\u0010.\"\u0004\u00088\u00100R$\u0010<\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020,8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008:\u0010.\"\u0004\u0008;\u00100R\u001d\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010>\u00a8\u0006B"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
        "",
        "clearDomain",
        "()V",
        "",
        "hasDomain",
        "()Z",
        "clearCode",
        "hasCode",
        "clearLocalizedDescription",
        "hasLocalizedDescription",
        "clearLocalizedFailureReason",
        "hasLocalizedFailureReason",
        "Ldh/a;",
        "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$UnderlyingErrorsProxy;",
        "value",
        "addUnderlyingErrors",
        "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V",
        "add",
        "plusAssignUnderlyingErrors",
        "plusAssign",
        "",
        "values",
        "addAllUnderlyingErrors",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllUnderlyingErrors",
        "",
        "index",
        "setUnderlyingErrors",
        "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V",
        "set",
        "clearUnderlyingErrors",
        "(Ldh/a;)V",
        "clear",
        "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;",
        "",
        "getDomain",
        "()Ljava/lang/String;",
        "setDomain",
        "(Ljava/lang/String;)V",
        "domain",
        "getCode",
        "()I",
        "setCode",
        "(I)V",
        "code",
        "getLocalizedDescription",
        "setLocalizedDescription",
        "localizedDescription",
        "getLocalizedFailureReason",
        "setLocalizedFailureReason",
        "localizedFailureReason",
        "getUnderlyingErrors",
        "()Ldh/a;",
        "underlyingErrors",
        "Companion",
        "UnderlyingErrorsProxy",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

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

.method public final synthetic addAllUnderlyingErrors(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->addAllUnderlyingErrors(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addUnderlyingErrors(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->addUnderlyingErrors(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final clearCode()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clearCode()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearDomain()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clearDomain()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLocalizedDescription()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clearLocalizedDescription()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLocalizedFailureReason()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clearLocalizedFailureReason()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearUnderlyingErrors(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clearUnderlyingErrors()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final getCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getDomain()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getDomain()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getDomain(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getLocalizedDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getLocalizedDescription()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getLocalizedDescription(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getLocalizedFailureReason()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getLocalizedFailureReason()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getLocalizedFailureReason(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final synthetic getUnderlyingErrors()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getUnderlyingErrorsList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getUnderlyingErrorsList(...)"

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

.method public final hasCode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->hasCode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasDomain()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->hasDomain()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLocalizedDescription()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->hasLocalizedDescription()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLocalizedFailureReason()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->hasLocalizedFailureReason()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic plusAssignAllUnderlyingErrors(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$UnderlyingErrorsProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->addAllUnderlyingErrors(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignUnderlyingErrors(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$UnderlyingErrorsProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->addUnderlyingErrors(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setCode(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setCode(I)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setDomain(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setDomain(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setLocalizedDescription(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setLocalizedDescription(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setLocalizedFailureReason(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setLocalizedFailureReason(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setUnderlyingErrors(Ldh/a;ILcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setUnderlyingErrors(ILcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method
