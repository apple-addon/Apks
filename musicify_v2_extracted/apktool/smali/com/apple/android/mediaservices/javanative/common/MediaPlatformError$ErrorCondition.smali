.class public Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorCondition;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ErrorCondition"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "mediaplatform::ErrorCondition"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError;


# direct methods
.method public constructor <init>(Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorCondition;->this$0:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError;

    .line 2
    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public native errorCode()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "mediaplatform::ErrorCode"
        }
    .end annotation
.end method

.method public getMediaErrorCode()Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->values()[Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorCondition;->errorCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    aget-object p0, v0, p0

    .line 10
    .line 11
    return-object p0
.end method
