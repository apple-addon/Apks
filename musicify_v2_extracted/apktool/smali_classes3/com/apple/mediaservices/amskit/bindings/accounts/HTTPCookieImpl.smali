.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000f\u0008\u0001\u0018\u0000  2\u00020\u0001:\u0001 B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0086 J\u0013\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0086 J\t\u0010\n\u001a\u00020\u0007H\u0086 J\t\u0010\u000b\u001a\u00020\u0007H\u0086 J\t\u0010\u000c\u001a\u00020\u0005H\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 J\t\u0010\u000e\u001a\u00020\u0005H\u0087 J\t\u0010\u000f\u001a\u00020\u0010H\u0087 J\u0013\u0010\u0011\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u0013\u001a\u00020\u0010H\u0086 J\u0013\u0010\u0014\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u0015\u001a\u00020\u0005H\u0086 J\u0011\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0007H\u0086 J\u0011\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007H\u0086 J\u0013\u0010\u001a\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u001b\u001a\u00020\u0005H\u0086 J\u0013\u0010\u001c\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u001d\u001a\u00020\u0005H\u0086 J\u0013\u0010\u001e\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u001f\u001a\u00020\u0005H\u0086 \u00a8\u0006!"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "getDomain",
        "",
        "getIsExpired",
        "",
        "now",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "getIsSecureOnly",
        "getIsSessionOnly",
        "getName",
        "getPath",
        "getValue",
        "getExpirationTimePoint",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;",
        "setExpirationTimePoint",
        "",
        "expiration",
        "setDomain",
        "domain",
        "setIsSecureOnly",
        "isSecureOnly",
        "setIsSessionOnly",
        "isSessionOnly",
        "setName",
        "name",
        "setPath",
        "path",
        "setValue",
        "value",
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
        "HTTPCookie"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "::AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Accounts/PersistentHTTPCookieProvider.hpp"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final native make(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;
    .param p0    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
    .end annotation
.end method

.method public static final native make(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;
    .param p0    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
    .end annotation
.end method


# virtual methods
.method public final native getDomain()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public final native getExpirationTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getIsExpired()Z
.end method

.method public final native getIsExpired(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Z
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public final native getIsSecureOnly()Z
.end method

.method public final native getIsSessionOnly()Z
.end method

.method public final native getName()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public final native getPath()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public final native getValue()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public final native setDomain(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
.end method

.method public final native setExpirationTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public final native setIsSecureOnly(Z)V
.end method

.method public final native setIsSessionOnly(Z)V
.end method

.method public final native setName(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public final native setPath(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public final native setValue(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method
