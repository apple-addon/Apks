.class public Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::optional<AMSCore::ExternalAgeSignals>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/NoOffset;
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

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;->allocate()V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignals;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;-><init>()V

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;->put(Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignals;)Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native get()Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignals;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "value"
        }
    .end annotation
.end method

.method public native has_value()Z
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignals;)Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignals;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;)Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator ="
        }
    .end annotation
.end method

.method public native reset()V
.end method
