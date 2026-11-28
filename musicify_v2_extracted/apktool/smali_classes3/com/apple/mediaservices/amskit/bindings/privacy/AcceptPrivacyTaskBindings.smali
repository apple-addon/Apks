.class public final Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u00c1\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J;\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\r2\u0008\u0008\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J\'\u0010\u0010\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J\'\u0010\u0012\u001a\u00020\u00132\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J\u001d\u0010\u0014\u001a\u00020\u00132\u0008\u0008\u0001\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u0015\u001a\u00020\u0016H\u0087 \u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "accept",
        "Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "session",
        "Lcom/apple/mediaservices/amskit/bindings/Session;",
        "identifier",
        "",
        "account",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;",
        "syncOption",
        "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;",
        "privacyProvider",
        "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;",
        "getNeedsAcceptance",
        "",
        "getStatus",
        "",
        "merge",
        "acknowledgementData",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "SyncOption",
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
        "AcceptPrivacyTask"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Privacy/AcceptPrivacyTask.hpp"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final native accept(Lcom/apple/mediaservices/amskit/bindings/Session;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static final native getNeedsAcceptance(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;)Z
    .param p0    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public static final native getStatus(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;)I
    .param p0    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "jint"
        }
    .end annotation
.end method

.method public static final native merge(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)I
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "jint"
        }
    .end annotation
.end method
