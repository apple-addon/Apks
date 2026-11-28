.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDataRPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFDataRPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "mediaplatform::CFRetainedPointer<CFDataRef>"
    }
.end annotation


# direct methods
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
.method public native isInvalid()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator!"
        }
    .end annotation
.end method

.method public native ref()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "refPtr"
        }
    .end annotation
.end method
