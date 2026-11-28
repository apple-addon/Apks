.class public final Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
.super Lcom/apple/mediaservices/amskit/bindings/EventUPtr;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/EventUPtr;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LoadUrlMetricsEventUPtr"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr<",
        "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u0000 \u00062\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0002H\u0096 \u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;",
        "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;",
        "<init>",
        "()V",
        "get",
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
        "std::unique_ptr<AMSCore::LoadURLMetricsEvent>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->Companion:Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr;-><init>(Lkotlin/jvm/internal/g;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static final synthetic access$makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .locals 0

    .line 2
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .locals 0

    .line 3
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p0

    return-object p0
.end method

.method private static final native makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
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
.end method

.method private static final native makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;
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
.end method

.method private static final native makeExtern(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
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
.end method


# virtual methods
.method public bridge synthetic get()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->get()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    move-result-object p0

    return-object p0
.end method

.method public native get()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
.end method
