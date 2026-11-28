.class public Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SyncResponse"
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
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;->allocateArray(J)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocateArray(J)V
.end method


# virtual methods
.method public getPointer(J)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;
    .locals 1

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-virtual {v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    return-object p0
.end method

.method public bridge synthetic getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;->getPointer(J)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    move-result-object p0

    return-object p0
.end method

.method public native mid()Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native mid(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;
.end method

.method public position(J)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    return-object p0
.end method

.method public bridge synthetic position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;->position(J)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    move-result-object p0

    return-object p0
.end method

.method public native srm()Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native srm(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;
.end method
