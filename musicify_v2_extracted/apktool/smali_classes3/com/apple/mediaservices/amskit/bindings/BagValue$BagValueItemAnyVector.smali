.class public Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemAnyVector;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/BagValue;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "BagValueItemAnyVector"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "Item<AMSCore::AnyVector>"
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
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native isDefault(Z)Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemAnyVector;
.end method

.method public native isDefault()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native item(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemAnyVector;
.end method

.method public native item()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method
