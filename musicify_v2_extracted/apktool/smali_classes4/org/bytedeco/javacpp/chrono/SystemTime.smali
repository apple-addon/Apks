.class public Lorg/bytedeco/javacpp/chrono/SystemTime;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::chrono::time_point<std::chrono::system_clock>"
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

    invoke-direct {p0}, Lorg/bytedeco/javacpp/chrono/SystemTime;->allocate()V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/SystemDuration;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/SystemTime;->allocate(Lorg/bytedeco/javacpp/chrono/SystemDuration;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocate(Lorg/bytedeco/javacpp/chrono/SystemDuration;)V
    .param p1    # Lorg/bytedeco/javacpp/chrono/SystemDuration;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public static native max()Lorg/bytedeco/javacpp/chrono/SystemTime;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native min()Lorg/bytedeco/javacpp/chrono/SystemTime;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public native addPut(Lorg/bytedeco/javacpp/chrono/SystemDuration;)Lorg/bytedeco/javacpp/chrono/SystemTime;
    .param p1    # Lorg/bytedeco/javacpp/chrono/SystemDuration;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator +="
        }
    .end annotation
.end method

.method public native subtractPut(Lorg/bytedeco/javacpp/chrono/SystemDuration;)Lorg/bytedeco/javacpp/chrono/SystemTime;
    .param p1    # Lorg/bytedeco/javacpp/chrono/SystemDuration;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator -="
        }
    .end annotation
.end method

.method public native time_since_epoch()Lorg/bytedeco/javacpp/chrono/SystemDuration;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
