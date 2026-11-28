.class public Lcom/apple/android/mediaservices/javanative/http/HTTPErrorCondition$HTTPErrorConditionPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/http/HTTPErrorCondition;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HTTPErrorConditionPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<mediaplatform::HTTPErrorCondition>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/http/HTTPErrorCondition$HTTPErrorConditionPtr;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public native allocate()V
.end method

.method public native get()Lcom/apple/android/mediaservices/javanative/http/HTTPErrorCondition$HTTPErrorConditionNative;
.end method
