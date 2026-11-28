.class public Lorg/bytedeco/javacpp/chrono/HighResolutionClock;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::chrono::high_resolution_clock"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lorg/bytedeco/javacpp/presets/chrono;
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

.method public static native is_steady()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public static native now()Lorg/bytedeco/javacpp/chrono/HighResolutionTime;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
