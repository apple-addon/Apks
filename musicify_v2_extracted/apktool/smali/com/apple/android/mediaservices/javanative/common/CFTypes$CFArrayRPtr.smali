.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayRPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFArrayRPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "mediaplatform::CFRetainedPointer<CFArrayRef>"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayRPtr;->allocate(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;)V
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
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

.method public native ref()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "refPtr"
        }
    .end annotation
.end method
