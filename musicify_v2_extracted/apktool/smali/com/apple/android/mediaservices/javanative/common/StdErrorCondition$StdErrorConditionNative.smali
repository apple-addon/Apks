.class public Lcom/apple/android/mediaservices/javanative/common/StdErrorCondition$StdErrorConditionNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/StdErrorCondition;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "StdErrorConditionNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "error_condition"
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
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/StdErrorCondition$StdErrorConditionNative;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public native allocate()V
.end method

.method public getMessage()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/StdErrorCondition$StdErrorConditionNative;->getValue()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public native getValue()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "value"
        }
    .end annotation
.end method
