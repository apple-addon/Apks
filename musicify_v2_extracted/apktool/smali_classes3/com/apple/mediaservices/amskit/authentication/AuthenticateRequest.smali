.class public final Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Companion;,
        Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0008\u001a\u0004\u0018\u00010\tJ\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bJ\u0008\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;",
        "getAccount",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "getActions",
        "",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
        "getMessage",
        "",
        "getTitle",
        "getType",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
        "getAuthContext",
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
        "Companion",
        "Type",
        "AMSKit_fullRelease"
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;->Companion:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;->getAccount()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public final getActions()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;->getActions()Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getActions(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    const/16 v1, 0xa

    .line 15
    .line 16
    invoke-static {p0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 38
    .line 39
    new-instance v2, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 40
    .line 41
    invoke-direct {v2, v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-object v0
.end method

.method public final getAuthContext()Lcom/apple/mediaservices/amskit/authentication/AuthContext;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;->getAuthContext()Lcom/apple/mediaservices/amskit/bindings/AuthContextOptional;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthContextOptional;->has_value()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthContextOptional;->get()Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "get(...)"

    .line 22
    .line 23
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getType()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;->getType()B

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->getEntries()Lhi/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->getValue$AMSKit_fullRelease()B

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-ne v2, p0, :cond_0

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 35
    .line 36
    const-string v0, "Collection contains no element matching the predicate."

    .line 37
    .line 38
    invoke-direct {p0, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0
.end method
