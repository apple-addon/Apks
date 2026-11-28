.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u0000 C2\u00020\u0001:\u0001CB%\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nB\u0019\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\u000bB\t\u0008\u0016\u00a2\u0006\u0004\u0008\t\u0010\u000cJ\u0010\u0010\u000e\u001a\u00020\rH\u0087 \u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0004H\u0086 \u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0015H\u0086 \u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0015H\u0086 \u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0004H\u0086 \u00a2\u0006\u0004\u0008\u001a\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\u001bH\u0087 \u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 H\u0087 \u00a2\u0006\u0004\u0008!\u0010\"J-\u0010&\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010#2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00028\u00000$H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008&\u0010\'J\u001a\u0010+\u001a\u00020*2\u0008\u0008\u0001\u0010)\u001a\u00020(H\u0086 \u00a2\u0006\u0004\u0008+\u0010,J\"\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020\u00152\u0008\u0008\u0001\u0010\u0014\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008/\u00100J\"\u00101\u001a\u00020*2\u0006\u0010-\u001a\u00020\u00152\u0008\u0008\u0001\u0010\u0014\u001a\u00020\u0004H\u0086 \u00a2\u0006\u0004\u00081\u00102J&\u00104\u001a\u00020*2\n\u0008\u0001\u00103\u001a\u0004\u0018\u00010\u00042\u0008\u0008\u0001\u0010\u0014\u001a\u00020\u0004H\u0086 \u00a2\u0006\u0004\u00084\u00105J\u001a\u00108\u001a\u00020\u00152\u0008\u00107\u001a\u0004\u0018\u000106H\u0096\u0002\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008:\u0010\u0011J2\u0010=\u001a\u00020*2\u0008\u0008\u0001\u0010;\u001a\u00020(2\u000c\u0008\u0001\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0008\u0008\u0001\u0010\u0008\u001a\u00020<H\u0083 \u00a2\u0006\u0004\u0008=\u0010>J$\u0010=\u001a\u00020*2\u0008\u0008\u0001\u0010;\u001a\u00020(2\u0008\u0008\u0001\u0010\u0008\u001a\u00020<H\u0083 \u00a2\u0006\u0004\u0008=\u0010?J\u0010\u0010=\u001a\u00020*H\u0083 \u00a2\u0006\u0004\u0008=\u0010\u000cJ\u0010\u0010@\u001a\u00020\u0004H\u0083 \u00a2\u0006\u0004\u0008@\u0010\u0011J\u0010\u0010A\u001a\u00020(H\u0083 \u00a2\u0006\u0004\u0008A\u0010B\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006D"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "accountIdentity",
        "",
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;",
        "accountIdentifier",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "properties",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V",
        "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V",
        "()V",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;",
        "clone",
        "()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;",
        "getIdentifier",
        "()Ljava/lang/String;",
        "getIdentity",
        "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "clientIdentifier",
        "",
        "getIsActive",
        "(Ljava/lang/String;)Z",
        "getIsEmpty",
        "()Z",
        "getIsLocal",
        "Lcom/apple/mediaservices/amskit/bindings/StringVector;",
        "getActiveClients",
        "()Lcom/apple/mediaservices/amskit/bindings/StringVector;",
        "getStorefront",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/IAccountProperties;",
        "getProperties",
        "()Lcom/apple/mediaservices/amskit/bindings/accounts/IAccountProperties;",
        "T",
        "Lkotlin/Function1;",
        "cb",
        "withProperties",
        "(Loi/l;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;",
        "identity",
        "",
        "setIdentity",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V",
        "isActive",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;",
        "setIsActive",
        "(ZLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;",
        "setIsLocal",
        "(ZLjava/lang/String;)V",
        "storefront",
        "setStorefront",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "toString",
        "accountIdentityImpl",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "allocate",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V",
        "getIdentifierImpl",
        "getIdentityImpl",
        "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;",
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
        "IMediaAccount"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "::AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Accounts/MediaAccount.hpp",
        "AMSKit/Android/library/src/main/cpp/AccountsAdaptor.hpp"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 6
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->allocate()V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    const-string v0, "accountIdentity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "properties"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    move-result-object p1

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    const-string v0, "accountIdentity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "accountIdentifier"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "properties"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    move-result-object p1

    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    move-result-object p3

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    return-void
.end method

.method public static final synthetic access$isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic access$isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Z
    .locals 0

    .line 2
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic access$toString(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->toString(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final native addToVector(Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;)V
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private final native allocate()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "AMSCore::makeMediaAccount"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "AMSCore::makeMediaAccount"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "AMSCore::makeMediaAccount"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static final native from(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;)Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
            value = "AMSCore::IMediaAccount"
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "uniqueToShared<AMSCore::IMediaAccount>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        value = "AMSCore::IMediaAccount"
    .end annotation
.end method

.method private final native getIdentifierImpl()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getIdentifier"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method private final native getIdentityImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getIdentity"
        }
    .end annotation
.end method

.method private static final native isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Z
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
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

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method

.method private static final native isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Z
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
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

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method

.method private static final native toString(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Ljava/lang/String;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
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
.method public final native clone()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
    .end annotation
.end method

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
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;

    .line 10
    .line 11
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 12
    .line 13
    invoke-static {v0, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;->access$isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;

    .line 23
    .line 24
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 25
    .line 26
    invoke-static {v0, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;->access$isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0

    .line 31
    :cond_2
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final native getActiveClients()Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final getIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->getIdentifierImpl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->getIdentityImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final native getIsActive(Ljava/lang/String;)Z
.end method

.method public final native getIsEmpty()Z
.end method

.method public final native getIsLocal()Z
.end method

.method public final native getIsLocal(Ljava/lang/String;)Z
.end method

.method public final native getProperties()Lcom/apple/mediaservices/amskit/bindings/accounts/IAccountProperties;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public final native getStorefront(Ljava/lang/String;)Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native setIdentity(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public final native setIsActive(ZLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native setIsLocal(ZLjava/lang/String;)V
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public final native setStorefront(Ljava/lang/String;Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;

    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;->access$toString(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public final withProperties(Loi/l;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/IAccountProperties;",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "cb"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->getProperties()Lcom/apple/mediaservices/amskit/bindings/accounts/IAccountProperties;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :try_start_0
    invoke-interface {p1, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->getIsLocal()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->getActiveClients()Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->empty()Z

    .line 25
    .line 26
    .line 27
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    goto :goto_1

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    move-object p0, v0

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 37
    :goto_1
    if-eqz p0, :cond_2

    .line 38
    .line 39
    const/4 p0, 0x0

    .line 40
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    return-object p1

    .line 44
    :cond_2
    :try_start_1
    new-instance v2, Lcom/apple/mediaservices/amskit/AMSException;

    .line 45
    .line 46
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidAccountState:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 47
    .line 48
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$Category;->Accounts:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 49
    .line 50
    const-string v5, "The local account cannot be active"

    .line 51
    .line 52
    const/16 v9, 0x38

    .line 53
    .line 54
    const/4 v10, 0x0

    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v7, 0x0

    .line 57
    const/4 v8, 0x0

    .line 58
    invoke-direct/range {v2 .. v10}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 59
    .line 60
    .line 61
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    :goto_2
    :try_start_2
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 63
    :catchall_1
    move-exception v0

    .line 64
    move-object p1, v0

    .line 65
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    throw p1
.end method
