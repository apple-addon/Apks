.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryRPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFDictionaryRPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "CFRetainedPointer<CFDictionaryRef>"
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
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryRPtr;->allocate()V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryRPtr;->allocate(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)V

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

.method private native allocate(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)V
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
.end method


# virtual methods
.method public native isValid()Z
.end method

.method public native ref()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "refPtr"
        }
    .end annotation
.end method
