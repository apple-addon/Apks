.class public Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/NoOffset;
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# static fields
.field public static final defaultRefreshPercentage:D


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Loader;->load()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;->defaultRefreshPercentage()D

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    sput-wide v0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;->defaultRefreshPercentage:D

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;->allocate()V

    return-void
.end method

.method public constructor <init>(DLcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)V
    .locals 1
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;->allocate(DLcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocate(DLcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)V
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static native defaultRefreshPercentage()D
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public static native defaultRefreshTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public static native make(Lcom/apple/mediaservices/amskit/bindings/BagService;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public native refreshPercentage()D
.end method

.method public native refreshPercentage(D)Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;
.end method

.method public native refreshTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native refreshTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;
.end method
