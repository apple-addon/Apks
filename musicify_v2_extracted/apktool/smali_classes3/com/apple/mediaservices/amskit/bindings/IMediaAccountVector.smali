.class public Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector$Iterator;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::vector<std::unique_ptr<AMSCore::IMediaAccount> >"
    }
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

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;->allocate()V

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
.method public back()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;->size()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x1

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;->get(J)Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public native begin()Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public empty()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;->size()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long p0, v0, v2

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public native end()Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public front()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;->get(J)Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public native get(J)Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Index;
        function = "at"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
    .end annotation
.end method

.method public native size()J
.end method

.method public native toShared(J)Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Adapter;
        value = "AMSCore::UniqueToSharedPtrAdapter<AMSCore::IMediaAccount>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "at"
        }
    .end annotation
.end method
