.class public Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorConditionPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ErrorConditionPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<mediaplatform::ErrorCondition>"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError;


# direct methods
.method public constructor <init>(Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorConditionPtr;->this$0:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError;

    .line 2
    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public native get()Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorCondition;
.end method
