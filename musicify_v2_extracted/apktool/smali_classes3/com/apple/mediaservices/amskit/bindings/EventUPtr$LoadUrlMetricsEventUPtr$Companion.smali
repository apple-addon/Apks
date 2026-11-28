.class public final Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\rJ\'\u0010\u000e\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u00102\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u00122\u0008\u0008\u0001\u0010\n\u001a\u00020\u000bH\u0083 J\u001d\u0010\u000e\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u00102\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u0012H\u0083 J\'\u0010\u000e\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u00102\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u000c\u001a\u00020\u0013H\u0083 \u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;",
        "",
        "<init>",
        "()V",
        "make",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "bundleInfo",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "topic",
        "",
        "config",
        "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;",
        "makeExtern",
        "session",
        "Lcom/apple/mediaservices/amskit/bindings/Session;",
        "bundleInfoWrapper",
        "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;",
        "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;-><init>()V

    return-void
.end method

.method public static synthetic make$default(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;->make(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->access$makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p0

    return-object p0
.end method

.method private final makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation

    .line 2
    invoke-static {p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->access$makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p0

    return-object p0
.end method

.method private final makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation

    .line 3
    invoke-static {p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->access$makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final make(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .locals 1

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {v0, p2}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object p2

    .line 6
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object p1

    .line 7
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;->getConfig$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;

    move-result-object p3

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;->makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p0

    return-object p0
.end method

.method public final make(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .locals 1

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {v0, p2}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object p2

    .line 2
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object p1

    if-eqz p3, :cond_1

    .line 3
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->Companion:Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;

    invoke-direct {v0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;->makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p3

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    return-object p3

    .line 4
    :cond_1
    :goto_0
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;->makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p0

    return-object p0
.end method
