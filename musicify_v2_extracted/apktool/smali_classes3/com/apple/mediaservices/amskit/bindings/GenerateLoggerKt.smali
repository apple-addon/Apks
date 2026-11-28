.class public final Lcom/apple/mediaservices/amskit/bindings/GenerateLoggerKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "generateLogger",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final generateLogger(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 9

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "AMSCore::Log::Categories::All"

    .line 7
    .line 8
    filled-new-array {v0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 17
    .line 18
    .line 19
    const-string v0, "AMSCore::Log::Level"

    .line 20
    .line 21
    filled-new-array {v0}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "@Cast(\"AMSCore::Log::Level\")"

    .line 34
    .line 35
    filled-new-array {v1}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "byte"

    .line 44
    .line 45
    filled-new-array {v1}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 50
    .line 51
    .line 52
    const-string v0, "AMSCore::Log::Logger"

    .line 53
    .line 54
    filled-new-array {v0}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v1, "AMSCoreLogger"

    .line 63
    .line 64
    filled-new-array {v1}, [Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 69
    .line 70
    .line 71
    const-string v7, "error"

    .line 72
    .line 73
    const-string v8, "fatal"

    .line 74
    .line 75
    const-string v2, "observe"

    .line 76
    .line 77
    const-string v3, "verbose"

    .line 78
    .line 79
    const-string v4, "debug"

    .line 80
    .line 81
    const-string v5, "info"

    .line 82
    .line 83
    const-string v6, "warn"

    .line 84
    .line 85
    filled-new-array/range {v2 .. v8}, [Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_0

    .line 102
    .line 103
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Ljava/lang/String;

    .line 108
    .line 109
    const-string v2, "AMSCore::Log::Logger::"

    .line 110
    .line 111
    invoke-static {v2, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    filled-new-array {v1}, [Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_0
    return-void
.end method
