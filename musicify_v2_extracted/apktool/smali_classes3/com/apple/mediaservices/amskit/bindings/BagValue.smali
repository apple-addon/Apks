.class public Lcom/apple/mediaservices/amskit/bindings/BagValue;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemAnyImpl;,
        Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemString;,
        Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemAnyVector;,
        Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemAMSURL;,
        Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemAnyMap;,
        Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemInt;,
        Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemDouble;,
        Lcom/apple/mediaservices/amskit/bindings/BagValue$BagValueItemBool;
    }
.end annotation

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
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native getBoolValue()Lcom/apple/mediaservices/amskit/bindings/BagValueItemBoolTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getDoubleValue()Lcom/apple/mediaservices/amskit/bindings/BagValueItemDoubleTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getIntValue()Lcom/apple/mediaservices/amskit/bindings/BagValueItemIntTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getMapValue()Lcom/apple/mediaservices/amskit/bindings/BagValueItemAnyMapTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getStringValue()Lcom/apple/mediaservices/amskit/bindings/BagValueItemStringTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getURLValue()Lcom/apple/mediaservices/amskit/bindings/BagValueItemAMSURLTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getValue()Lcom/apple/mediaservices/amskit/bindings/BagValueItemAnyImplTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getValueAndUnwrap()Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getVectorValue()Lcom/apple/mediaservices/amskit/bindings/BagValueItemAnyVectorTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
