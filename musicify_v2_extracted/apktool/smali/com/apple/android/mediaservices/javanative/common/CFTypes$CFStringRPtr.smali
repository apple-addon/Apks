.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFStringRPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFStringRPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "CFRetainedPointer<CFStringRef>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "mediaplatform"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFStringRPtr;->allocate()V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;)V
    .locals 0

    .line 8
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFStringRPtr;->allocate(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->valueOf(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFStringRPtr;->allocate(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;)V

    .line 6
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 7
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocate(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;)V
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method


# virtual methods
.method public native isInvalid()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator!"
        }
    .end annotation
.end method

.method public native ref()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
