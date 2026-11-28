.class public Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Hasher"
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

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;->allocateArray(J)V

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
.method public native apply(Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;)J
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "size_t"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator ()"
        }
    .end annotation
.end method

.method public getPointer(J)Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;
    .locals 1

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;

    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-virtual {v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;

    return-object p0
.end method

.method public bridge synthetic getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;->getPointer(J)Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;

    move-result-object p0

    return-object p0
.end method

.method public position(J)Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;

    return-object p0
.end method

.method public bridge synthetic position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;->position(J)Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;

    move-result-object p0

    return-object p0
.end method
