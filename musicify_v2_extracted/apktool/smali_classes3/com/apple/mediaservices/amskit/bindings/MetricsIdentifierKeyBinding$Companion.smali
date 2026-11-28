.class public final Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J5\u0010\u0004\u001a\u00020\u00052\n\u0008\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000b2\n\u0008\u0001\u0010\u000c\u001a\u0004\u0018\u00010\tH\u0087 J1\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\r\u001a\u00020\t2\u0008\u0008\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\u0008\u0001\u0010\u000c\u001a\u0004\u0018\u00010\tH\u0087 \u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;",
        "",
        "<init>",
        "()V",
        "make",
        "Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bindings/IBag;",
        "bagNamespace",
        "",
        "accountIdentity",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;",
        "clientDomain",
        "bagDomain",
        "resetInterval",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;",
        "dsid",
        "",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final make(Lcom/apple/mediaservices/amskit/bindings/IBag;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .line 1
    invoke-static {p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;->make(Lcom/apple/mediaservices/amskit/bindings/IBag;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;

    move-result-object p0

    return-object p0
.end method

.method public final make(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;JLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .line 2
    invoke-static {p1, p2, p3, p4, p5}, Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;->make(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;JLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;

    move-result-object p0

    return-object p0
.end method
