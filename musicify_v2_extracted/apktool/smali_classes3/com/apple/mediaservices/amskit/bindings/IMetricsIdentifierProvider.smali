.class public Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;
.super Lcom/apple/mediaservices/amskit/bindings/ServiceProviderIMetricsIdentifierProvider;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Loader;->load()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/ServiceProviderIMetricsIdentifierProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native getMetricsIdentifier(Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;)Lcom/apple/mediaservices/amskit/bindings/StringTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation
.end method
