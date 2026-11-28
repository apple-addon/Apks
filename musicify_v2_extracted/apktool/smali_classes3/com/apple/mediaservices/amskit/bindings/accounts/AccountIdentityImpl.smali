.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004B#\u0008\u0016\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0003\u0010\nB\u0019\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0003\u0010\u000bB\u0011\u0008\u0016\u0012\u0006\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0003\u0010\u000cB\u0011\u0008\u0016\u0012\u0006\u0010\r\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0011\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0013\u0010\u000f\u001a\u00020\u00102\u0008\u0008\u0001\u0010\r\u001a\u00020\u0000H\u0082 J\t\u0010\u0011\u001a\u00020\u0006H\u0087 J\t\u0010\u0012\u001a\u00020\u0008H\u0086 J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0087 J\u0013\u0010\u0014\u001a\u00020\u00152\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\u0008\u0010\u0018\u001a\u00020\u0006H\u0016J\u0013\u0010\u0019\u001a\u00020\u00152\u0008\u0008\u0001\u0010\u0016\u001a\u00020\u0000H\u0083 \u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "p",
        "<init>",
        "(Lorg/bytedeco/javacpp/Pointer;)V",
        "altDSID",
        "",
        "dsid",
        "",
        "username",
        "(Ljava/lang/String;JLjava/lang/String;)V",
        "(JLjava/lang/String;)V",
        "(Ljava/lang/String;)V",
        "accountIdentityImpl",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V",
        "allocate",
        "",
        "getUsername",
        "getDSID",
        "getAltDSID",
        "equals",
        "",
        "other",
        "",
        "toString",
        "isEqual",
        "Companion",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AccountIdentity"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "::AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Accounts/AccountIdentity.hpp"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(JLjava/lang/String;)V
    .locals 1

    const-string v0, "username"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 6
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->allocate(JLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V
    .locals 1

    const-string v0, "accountIdentityImpl"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 10
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "username"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->allocate(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;JLjava/lang/String;)V
    .locals 1

    const-string v0, "username"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    if-eqz p1, :cond_0

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->allocate(Ljava/lang/String;JLjava/lang/String;)V

    return-void

    .line 4
    :cond_0
    invoke-direct {p0, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->allocate(JLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 1

    const-string v0, "p"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public static final synthetic access$toString(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->toString(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final native allocate(JLjava/lang/String;)V
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
.end method

.method private final native allocate(Ljava/lang/String;)V
.end method

.method private final native allocate(Ljava/lang/String;JLjava/lang/String;)V
.end method

.method public static final native getEmptyAccountIdentity()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static final native getLocalAccountIdentity()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method private final native isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Z
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator=="
        }
    .end annotation
.end method

.method private static final native toString(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Ljava/lang/String;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "toString"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public final native getAltDSID()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation
.end method

.method public final native getDSID()J
.end method

.method public final native getUsername()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;

    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;->access$toString(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
