.class public Lorg/bytedeco/javacpp/chrono/SecondsFloat;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::chrono::duration<float>"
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

    invoke-direct {p0}, Lorg/bytedeco/javacpp/chrono/SecondsFloat;->allocate()V

    return-void
.end method

.method public constructor <init>(F)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/SecondsFloat;->allocate(F)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/Nanoseconds;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/SecondsFloat;->allocate(Lorg/bytedeco/javacpp/chrono/Nanoseconds;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/Seconds;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/SecondsFloat;->allocate(Lorg/bytedeco/javacpp/chrono/Seconds;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocate(F)V
.end method

.method private native allocate(Lorg/bytedeco/javacpp/chrono/Nanoseconds;)V
    .param p1    # Lorg/bytedeco/javacpp/chrono/Nanoseconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method private native allocate(Lorg/bytedeco/javacpp/chrono/Seconds;)V
    .param p1    # Lorg/bytedeco/javacpp/chrono/Seconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public static native max()Lorg/bytedeco/javacpp/chrono/SecondsFloat;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native min()Lorg/bytedeco/javacpp/chrono/SecondsFloat;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native zero_()Lorg/bytedeco/javacpp/chrono/SecondsFloat;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "zero"
        }
    .end annotation
.end method


# virtual methods
.method public native addPut(Lorg/bytedeco/javacpp/chrono/SecondsFloat;)Lorg/bytedeco/javacpp/chrono/SecondsFloat;
    .param p1    # Lorg/bytedeco/javacpp/chrono/SecondsFloat;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator+="
        }
    .end annotation
.end method

.method public native count()F
.end method

.method public native decrement()Lorg/bytedeco/javacpp/chrono/SecondsFloat;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator--"
        }
    .end annotation
.end method

.method public native increment()Lorg/bytedeco/javacpp/chrono/SecondsFloat;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator++"
        }
    .end annotation
.end method

.method public native multiplyPut(F)Lorg/bytedeco/javacpp/chrono/SecondsFloat;
    .param p1    # F
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator*="
        }
    .end annotation
.end method

.method public native negate()Lorg/bytedeco/javacpp/chrono/SecondsFloat;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator-"
        }
    .end annotation
.end method

.method public native put(Lorg/bytedeco/javacpp/chrono/SecondsFloat;)Lorg/bytedeco/javacpp/chrono/SecondsFloat;
    .param p1    # Lorg/bytedeco/javacpp/chrono/SecondsFloat;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator="
        }
    .end annotation
.end method

.method public native subtractPut(Lorg/bytedeco/javacpp/chrono/SecondsFloat;)Lorg/bytedeco/javacpp/chrono/SecondsFloat;
    .param p1    # Lorg/bytedeco/javacpp/chrono/SecondsFloat;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator-="
        }
    .end annotation
.end method
