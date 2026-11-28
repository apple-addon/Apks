.class public Lorg/bytedeco/javacpp/chrono/SystemClock;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::chrono::system_clock"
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

.method public static native from_time_t(J)Lorg/bytedeco/javacpp/chrono/SystemTime;
    .param p0    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "time_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native now()Lorg/bytedeco/javacpp/chrono/SystemTime;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native to_time_t(Lorg/bytedeco/javacpp/chrono/SystemTime;)J
    .param p0    # Lorg/bytedeco/javacpp/chrono/SystemTime;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "time_t"
        }
    .end annotation
.end method
