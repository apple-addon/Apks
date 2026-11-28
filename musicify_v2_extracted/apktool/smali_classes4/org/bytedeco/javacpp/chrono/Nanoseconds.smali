.class public Lorg/bytedeco/javacpp/chrono/Nanoseconds;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::chrono::nanoseconds"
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

    invoke-direct {p0}, Lorg/bytedeco/javacpp/chrono/Nanoseconds;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/chrono/Nanoseconds;->allocate(J)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/HighResolutionDuration;)V
    .locals 1

    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/Nanoseconds;->allocate(Lorg/bytedeco/javacpp/chrono/HighResolutionDuration;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/Hours;)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/Nanoseconds;->allocate(Lorg/bytedeco/javacpp/chrono/Hours;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/Microseconds;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/Nanoseconds;->allocate(Lorg/bytedeco/javacpp/chrono/Microseconds;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/Milliseconds;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/Nanoseconds;->allocate(Lorg/bytedeco/javacpp/chrono/Milliseconds;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/Minutes;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/Nanoseconds;->allocate(Lorg/bytedeco/javacpp/chrono/Minutes;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/Seconds;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/Nanoseconds;->allocate(Lorg/bytedeco/javacpp/chrono/Seconds;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/SteadyDuration;)V
    .locals 1

    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/Nanoseconds;->allocate(Lorg/bytedeco/javacpp/chrono/SteadyDuration;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/chrono/SystemDuration;)V
    .locals 1

    const/4 v0, 0x0

    .line 8
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/chrono/Nanoseconds;->allocate(Lorg/bytedeco/javacpp/chrono/SystemDuration;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocate(J)V
.end method

.method private native allocate(Lorg/bytedeco/javacpp/chrono/HighResolutionDuration;)V
    .param p1    # Lorg/bytedeco/javacpp/chrono/HighResolutionDuration;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method private native allocate(Lorg/bytedeco/javacpp/chrono/Hours;)V
    .param p1    # Lorg/bytedeco/javacpp/chrono/Hours;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method private native allocate(Lorg/bytedeco/javacpp/chrono/Microseconds;)V
    .param p1    # Lorg/bytedeco/javacpp/chrono/Microseconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method private native allocate(Lorg/bytedeco/javacpp/chrono/Milliseconds;)V
    .param p1    # Lorg/bytedeco/javacpp/chrono/Milliseconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method private native allocate(Lorg/bytedeco/javacpp/chrono/Minutes;)V
    .param p1    # Lorg/bytedeco/javacpp/chrono/Minutes;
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

.method private native allocate(Lorg/bytedeco/javacpp/chrono/SteadyDuration;)V
    .param p1    # Lorg/bytedeco/javacpp/chrono/SteadyDuration;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method private native allocate(Lorg/bytedeco/javacpp/chrono/SystemDuration;)V
    .param p1    # Lorg/bytedeco/javacpp/chrono/SystemDuration;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public static native max()Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native min()Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native zero_()Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "zero"
        }
    .end annotation
.end method


# virtual methods
.method public native addPut(Lorg/bytedeco/javacpp/chrono/Nanoseconds;)Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .param p1    # Lorg/bytedeco/javacpp/chrono/Nanoseconds;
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

.method public native count()J
.end method

.method public native decrement()Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator--"
        }
    .end annotation
.end method

.method public native increment()Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator++"
        }
    .end annotation
.end method

.method public native modPut(J)Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator%="
        }
    .end annotation
.end method

.method public native modPut(Lorg/bytedeco/javacpp/chrono/Nanoseconds;)Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .param p1    # Lorg/bytedeco/javacpp/chrono/Nanoseconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator%="
        }
    .end annotation
.end method

.method public native multiplyPut(J)Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .param p1    # J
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

.method public native negate()Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator-"
        }
    .end annotation
.end method

.method public native put(Lorg/bytedeco/javacpp/chrono/Nanoseconds;)Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .param p1    # Lorg/bytedeco/javacpp/chrono/Nanoseconds;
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

.method public native subtractPut(Lorg/bytedeco/javacpp/chrono/Nanoseconds;)Lorg/bytedeco/javacpp/chrono/Nanoseconds;
    .param p1    # Lorg/bytedeco/javacpp/chrono/Nanoseconds;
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
