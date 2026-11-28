.class public final Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;
.super Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/processors/VocalsAudioProcessor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0015\n\u0002\u0010\n\n\u0002\u0008\u0007\u0018\u0000 P2\u00020\u0001:\u0001PB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000201H\u0014J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0016J\u0008\u00106\u001a\u00020\u0007H\u0016J\u0008\u00107\u001a\u000204H\u0014J\u0008\u00108\u001a\u000204H\u0014J\u0008\u00109\u001a\u00020\u0007H\u0016J\u0010\u0010:\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0002J\u0010\u0010;\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0002J\u0010\u0010<\u001a\u00020\r2\u0006\u00105\u001a\u00020-H\u0002J\u0010\u0010=\u001a\u00020\r2\u0006\u00105\u001a\u00020-H\u0002J\u0018\u0010>\u001a\u0002042\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\rH\u0002J\u0018\u0010A\u001a\u0002042\u0006\u00105\u001a\u00020-2\u0006\u0010B\u001a\u00020-H\u0002J\u0010\u0010C\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0002J\u0018\u0010D\u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u00132\u0006\u0010F\u001a\u00020\u0013H\u0002J\u0010\u0010G\u001a\u0002042\u0006\u0010B\u001a\u00020-H\u0002J\u0018\u0010H\u001a\u0002042\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020-H\u0002J\u0008\u0010L\u001a\u000204H\u0002J\u0012\u0010M\u001a\u0004\u0018\u00010\u00052\u0006\u0010N\u001a\u00020\u0005H\u0002J\n\u0010O\u001a\u00020\r*\u00020-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0002X\u0083\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001e\u0010\u001a\"\u0004\u0008\u001f\u0010\u001cR\u001a\u0010 \u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*R\u0018\u0010+\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010.R\u0010\u0010/\u001a\u0004\u0018\u00010-X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006Q"
    }
    d2 = {
        "Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;",
        "Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;",
        "<init>",
        "()V",
        "TAG",
        "",
        "FORCE_DISABLE",
        "",
        "LOG_METRICS",
        "USE_VA_LEVEL",
        "powerManager",
        "Landroid/os/PowerManager;",
        "MIN_TIME_BETWEEN_METRIC_LOG_MS",
        "",
        "lastMetricLogMS",
        "",
        "sumInferenceTime",
        "numInference",
        "level",
        "",
        "getLevel",
        "()F",
        "setLevel",
        "(F)V",
        "playerVocalAttenuationState",
        "getPlayerVocalAttenuationState",
        "()I",
        "setPlayerVocalAttenuationState",
        "(I)V",
        "mode",
        "getMode",
        "setMode",
        "modelName",
        "getModelName",
        "()Ljava/lang/String;",
        "setModelName",
        "(Ljava/lang/String;)V",
        "vocalAttenuationStateProvider",
        "Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;",
        "getVocalAttenuationStateProvider",
        "()Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;",
        "setVocalAttenuationStateProvider",
        "(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V",
        "resampledChannels",
        "",
        "Ljava/nio/ByteBuffer;",
        "[Ljava/nio/ByteBuffer;",
        "stereoFrameBuffer",
        "onConfigure",
        "Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;",
        "inputAudioFormat",
        "queueInput",
        "",
        "inputBuffer",
        "isActive",
        "onQueueEndOfStream",
        "onFlush",
        "isEnded",
        "processInputBuffer",
        "passThroughInputAsFloat",
        "resampledOutputBufferSize",
        "resampledChannelBufferSize",
        "allocateChannelBuffersIfNeeded",
        "bufferSizePerChannel",
        "numOfChannels",
        "resampleToFloat",
        "outputBuffer",
        "separateAndResampleChannels",
        "balanceVocalSamples",
        "originalSample",
        "attenuatedSample",
        "mixResampledChannels",
        "writePcm16BitFloat",
        "pcm16BitInt",
        "",
        "buffer",
        "logMetrics",
        "assetFilePath",
        "assetName",
        "size",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/processors/VocalsAudioProcessor$Companion;

.field private static final FLOAT_NAN_AS_INT:I

.field private static final PCM_16_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR:F = 3.0517578E-5f


# instance fields
.field private final FORCE_DISABLE:Z

.field private final LOG_METRICS:Z

.field private final MIN_TIME_BETWEEN_METRIC_LOG_MS:I

.field private final TAG:Ljava/lang/String;

.field private final USE_VA_LEVEL:Z

.field private lastMetricLogMS:J

.field private level:F

.field private mode:I

.field private modelName:Ljava/lang/String;

.field private numInference:I

.field private playerVocalAttenuationState:I

.field private final powerManager:Landroid/os/PowerManager;

.field private resampledChannels:[Ljava/nio/ByteBuffer;

.field private stereoFrameBuffer:Ljava/nio/ByteBuffer;

.field private sumInferenceTime:J

.field public vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->Companion:Lcom/apple/android/music/playback/processors/VocalsAudioProcessor$Companion;

    .line 8
    .line 9
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sput v0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->FLOAT_NAN_AS_INT:I

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "VocalsAudioProcessor"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->FORCE_DISABLE:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->LOG_METRICS:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->USE_VA_LEVEL:Z

    .line 14
    .line 15
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Landroid/content/Context;

    .line 26
    .line 27
    const-string v1, "power"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "null cannot be cast to non-null type android.os.PowerManager"

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    check-cast v0, Landroid/os/PowerManager;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->powerManager:Landroid/os/PowerManager;

    .line 41
    .line 42
    const/16 v0, 0x1388

    .line 43
    .line 44
    iput v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->MIN_TIME_BETWEEN_METRIC_LOG_MS:I

    .line 45
    .line 46
    const/high16 v0, 0x3f800000    # 1.0f

    .line 47
    .line 48
    iput v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->level:F

    .line 49
    .line 50
    const/4 v0, 0x2

    .line 51
    iput v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->playerVocalAttenuationState:I

    .line 52
    .line 53
    const-string v0, ""

    .line 54
    .line 55
    iput-object v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->modelName:Ljava/lang/String;

    .line 56
    .line 57
    return-void
.end method

.method private final allocateChannelBuffersIfNeeded(II)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    aget-object v0, v0, v1

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    array-length v3, v2

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v3, v1

    .line 23
    :goto_1
    if-lt v0, p1, :cond_4

    .line 24
    .line 25
    if-eq v3, p2, :cond_2

    .line 26
    .line 27
    goto :goto_3

    .line 28
    :cond_2
    if-eqz v2, :cond_3

    .line 29
    .line 30
    array-length p0, v2

    .line 31
    :goto_2
    if-ge v1, p0, :cond_3

    .line 32
    .line 33
    aget-object p1, v2, v1

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 36
    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_3
    return-void

    .line 42
    :cond_4
    :goto_3
    new-array v0, p2, [Ljava/nio/ByteBuffer;

    .line 43
    .line 44
    :goto_4
    if-ge v1, p2, :cond_5

    .line 45
    .line 46
    invoke-static {p1}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    const-string v3, "order(...)"

    .line 59
    .line 60
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    aput-object v2, v0, v1

    .line 64
    .line 65
    add-int/lit8 v1, v1, 0x1

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_5
    iput-object v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 69
    .line 70
    return-void
.end method

.method private final assetFilePath(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->a()LCk/b0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-object p0, p0, LCk/b0;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Landroid/content/Context;

    .line 12
    .line 13
    new-instance v0, Ljava/io/File;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    const-wide/16 v3, 0x0

    .line 33
    .line 34
    cmp-long v1, v1, v3

    .line 35
    .line 36
    if-lez v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0, p1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 48
    .line 49
    .line 50
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    :try_start_1
    new-instance p1, Ljava/io/FileOutputStream;

    .line 52
    .line 53
    invoke-direct {p1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 54
    .line 55
    .line 56
    const/16 v1, 0x1000

    .line 57
    .line 58
    :try_start_2
    new-array v1, v1, [B

    .line 59
    .line 60
    :goto_0
    invoke-virtual {p0, v1}, Ljava/io/InputStream;->read([B)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    const/4 v3, -0x1

    .line 65
    if-eq v2, v3, :cond_1

    .line 66
    .line 67
    const/4 v3, 0x0

    .line 68
    invoke-virtual {p1, v1, v3, v2}, Ljava/io/FileOutputStream;->write([BII)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 75
    .line 76
    .line 77
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    .line 79
    :try_start_3
    invoke-virtual {p1}, Ljava/io/FileOutputStream;->close()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 86
    :try_start_4
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 87
    .line 88
    .line 89
    return-object p1

    .line 90
    :catchall_1
    move-exception p1

    .line 91
    goto :goto_2

    .line 92
    :goto_1
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 93
    :catchall_2
    move-exception v1

    .line 94
    :try_start_6
    invoke-static {p1, v0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 98
    :goto_2
    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 99
    :catchall_3
    move-exception v0

    .line 100
    :try_start_8
    invoke-static {p0, p1}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    throw v0
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0

    .line 104
    :catch_0
    move-exception p0

    .line 105
    invoke-virtual {p0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    const/4 p0, 0x0

    .line 109
    return-object p0
.end method

.method private final balanceVocalSamples(FF)F
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->level:F

    .line 2
    .line 3
    mul-float/2addr p1, p0

    .line 4
    const/4 v0, 0x1

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-static {v0, p0, p2, p1}, LI6/P;->a(FFFF)F

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private final logMetrics()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->LOG_METRICS:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iget-wide v2, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->lastMetricLogMS:J

    .line 11
    .line 12
    sub-long v2, v0, v2

    .line 13
    .line 14
    iget v4, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->MIN_TIME_BETWEEN_METRIC_LOG_MS:I

    .line 15
    .line 16
    int-to-long v4, v4

    .line 17
    cmp-long v2, v2, v4

    .line 18
    .line 19
    if-gez v2, :cond_1

    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :cond_1
    iput-wide v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->lastMetricLogMS:J

    .line 23
    .line 24
    iget v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->numInference:I

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-wide v1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->sumInferenceTime:J

    .line 29
    .line 30
    int-to-long v3, v0

    .line 31
    div-long/2addr v1, v3

    .line 32
    const-wide/16 v0, 0x0

    .line 33
    .line 34
    iput-wide v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->sumInferenceTime:J

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->numInference:I

    .line 38
    .line 39
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->powerManager:Landroid/os/PowerManager;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/os/PowerManager;->getCurrentThermalStatus()I

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method private final mixResampledChannels(Ljava/nio/ByteBuffer;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    aget-object v0, v0, v1

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    aget-object v2, v2, v1

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v1

    .line 30
    :goto_1
    invoke-static {v0, v2}, Lui/j;->n(II)Lui/f;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/4 v2, 0x4

    .line 35
    invoke-static {v2, v0}, Lui/j;->m(ILui/f;)Lui/d;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget v2, v0, Lui/d;->a:I

    .line 40
    .line 41
    iget v3, v0, Lui/d;->b:I

    .line 42
    .line 43
    iget v0, v0, Lui/d;->c:I

    .line 44
    .line 45
    if-lez v0, :cond_2

    .line 46
    .line 47
    if-le v2, v3, :cond_3

    .line 48
    .line 49
    :cond_2
    if-gez v0, :cond_6

    .line 50
    .line 51
    if-gt v3, v2, :cond_6

    .line 52
    .line 53
    :cond_3
    :goto_2
    iget-object v4, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 54
    .line 55
    if-eqz v4, :cond_4

    .line 56
    .line 57
    aget-object v4, v4, v1

    .line 58
    .line 59
    if-eqz v4, :cond_4

    .line 60
    .line 61
    invoke-virtual {v4, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    move v4, v1

    .line 67
    :goto_3
    invoke-virtual {p1, v4}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 68
    .line 69
    .line 70
    iget-object v4, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 71
    .line 72
    if-eqz v4, :cond_5

    .line 73
    .line 74
    const/4 v5, 0x1

    .line 75
    aget-object v4, v4, v5

    .line 76
    .line 77
    if-eqz v4, :cond_5

    .line 78
    .line 79
    invoke-virtual {v4, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    goto :goto_4

    .line 84
    :cond_5
    move v4, v1

    .line 85
    :goto_4
    invoke-virtual {p1, v4}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 86
    .line 87
    .line 88
    if-eq v2, v3, :cond_6

    .line 89
    .line 90
    add-int/2addr v2, v0

    .line 91
    goto :goto_2

    .line 92
    :cond_6
    return-void
.end method

.method private final passThroughInputAsFloat(Ljava/nio/ByteBuffer;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->size(Ljava/nio/ByteBuffer;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_1

    .line 13
    .line 14
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledOutputBufferSize(Ljava/nio/ByteBuffer;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;->replaceOutputBuffer(I)Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampleToFloat(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method private final processInputBuffer(Ljava/nio/ByteBuffer;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v1, v0

    .line 10
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledOutputBufferSize(Ljava/nio/ByteBuffer;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;->replaceOutputBuffer(I)Ljava/nio/ByteBuffer;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-lez v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 30
    .line 31
    .line 32
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannelBufferSize(Ljava/nio/ByteBuffer;)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iget-object v2, p0, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;->inputAudioFormat:Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;

    .line 37
    .line 38
    iget v2, v2, Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;->channelCount:I

    .line 39
    .line 40
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->allocateChannelBuffersIfNeeded(II)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->separateAndResampleChannels(Ljava/nio/ByteBuffer;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method private final resampleToFloat(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;->inputAudioFormat:Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;

    .line 2
    .line 3
    iget v0, v0, Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;->encoding:I

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-static {v0, v2}, Lui/j;->n(II)Lui/f;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v1, v0}, Lui/j;->m(ILui/f;)Lui/d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget v1, v0, Lui/d;->a:I

    .line 25
    .line 26
    iget v2, v0, Lui/d;->b:I

    .line 27
    .line 28
    iget v0, v0, Lui/d;->c:I

    .line 29
    .line 30
    if-lez v0, :cond_0

    .line 31
    .line 32
    if-le v1, v2, :cond_1

    .line 33
    .line 34
    :cond_0
    if-gez v0, :cond_2

    .line 35
    .line 36
    if-gt v2, v1, :cond_2

    .line 37
    .line 38
    :cond_1
    :goto_0
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->get(I)B

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    and-int/lit16 v3, v3, 0xff

    .line 43
    .line 44
    add-int/lit8 v4, v1, 0x1

    .line 45
    .line 46
    invoke-virtual {p1, v4}, Ljava/nio/ByteBuffer;->get(I)B

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    and-int/lit16 v4, v4, 0xff

    .line 51
    .line 52
    shl-int/lit8 v4, v4, 0x8

    .line 53
    .line 54
    or-int/2addr v3, v4

    .line 55
    int-to-short v3, v3

    .line 56
    invoke-direct {p0, v3, p2}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->writePcm16BitFloat(SLjava/nio/ByteBuffer;)V

    .line 57
    .line 58
    .line 59
    if-eq v1, v2, :cond_2

    .line 60
    .line 61
    add-int/2addr v1, v0

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    return-void
.end method

.method private final resampledChannelBufferSize(Ljava/nio/ByteBuffer;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledOutputBufferSize(Ljava/nio/ByteBuffer;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p0, p0, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;->inputAudioFormat:Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;

    .line 6
    .line 7
    iget p0, p0, Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;->channelCount:I

    .line 8
    .line 9
    div-int/2addr p1, p0

    .line 10
    return p1
.end method

.method private final resampledOutputBufferSize(Ljava/nio/ByteBuffer;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    div-int/lit8 p0, p0, 0x2

    .line 6
    .line 7
    mul-int/lit8 p0, p0, 0x4

    .line 8
    .line 9
    return p0
.end method

.method private final separateAndResampleChannels(Ljava/nio/ByteBuffer;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;->inputAudioFormat:Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;->encoding:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-ne v1, v2, :cond_12

    .line 7
    .line 8
    iget v0, v0, Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;->channelCount:I

    .line 9
    .line 10
    mul-int/2addr v0, v2

    .line 11
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-static {v1, v2}, Lui/j;->n(II)Lui/f;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Lui/j;->m(ILui/f;)Lui/d;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x0

    .line 28
    const/4 v2, 0x1

    .line 29
    const/4 v3, 0x0

    .line 30
    iget v4, v0, Lui/d;->a:I

    .line 31
    .line 32
    iget v5, v0, Lui/d;->b:I

    .line 33
    .line 34
    iget v0, v0, Lui/d;->c:I

    .line 35
    .line 36
    if-lez v0, :cond_0

    .line 37
    .line 38
    if-le v4, v5, :cond_1

    .line 39
    .line 40
    :cond_0
    if-gez v0, :cond_4

    .line 41
    .line 42
    if-gt v5, v4, :cond_4

    .line 43
    .line 44
    :cond_1
    :goto_0
    invoke-virtual {p1, v4}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    iget-object v7, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    if-eqz v7, :cond_2

    .line 51
    .line 52
    aget-object v7, v7, v3

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move-object v7, v1

    .line 56
    :goto_1
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-direct {p0, v6, v7}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->writePcm16BitFloat(SLjava/nio/ByteBuffer;)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v6, v4, 0x2

    .line 63
    .line 64
    invoke-virtual {p1, v6}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    iget-object v7, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 69
    .line 70
    if-eqz v7, :cond_3

    .line 71
    .line 72
    aget-object v7, v7, v2

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    move-object v7, v1

    .line 76
    :goto_2
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-direct {p0, v6, v7}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->writePcm16BitFloat(SLjava/nio/ByteBuffer;)V

    .line 80
    .line 81
    .line 82
    if-eq v4, v5, :cond_4

    .line 83
    .line 84
    add-int/2addr v4, v0

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 87
    .line 88
    if-eqz p1, :cond_5

    .line 89
    .line 90
    aget-object p1, p1, v3

    .line 91
    .line 92
    if-eqz p1, :cond_5

    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 95
    .line 96
    .line 97
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 98
    .line 99
    if-eqz p1, :cond_6

    .line 100
    .line 101
    aget-object p1, p1, v2

    .line 102
    .line 103
    if-eqz p1, :cond_6

    .line 104
    .line 105
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 106
    .line 107
    .line 108
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 109
    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    aget-object p1, p1, v3

    .line 113
    .line 114
    if-eqz p1, :cond_7

    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    goto :goto_3

    .line 121
    :cond_7
    move p1, v3

    .line 122
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 123
    .line 124
    if-eqz v0, :cond_8

    .line 125
    .line 126
    aget-object v0, v0, v2

    .line 127
    .line 128
    if-eqz v0, :cond_8

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    goto :goto_4

    .line 135
    :cond_8
    move v0, v3

    .line 136
    :goto_4
    add-int/2addr p1, v0

    .line 137
    if-gtz p1, :cond_9

    .line 138
    .line 139
    iget-object v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->stereoFrameBuffer:Ljava/nio/ByteBuffer;

    .line 140
    .line 141
    if-eqz v0, :cond_a

    .line 142
    .line 143
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-ge v0, p1, :cond_a

    .line 148
    .line 149
    :cond_9
    invoke-static {p1}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    iput-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->stereoFrameBuffer:Ljava/nio/ByteBuffer;

    .line 162
    .line 163
    :cond_a
    iget-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->stereoFrameBuffer:Ljava/nio/ByteBuffer;

    .line 164
    .line 165
    if-eqz p1, :cond_c

    .line 166
    .line 167
    iget-object v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 168
    .line 169
    if-eqz v0, :cond_b

    .line 170
    .line 171
    aget-object v0, v0, v3

    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_b
    move-object v0, v1

    .line 175
    :goto_5
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 176
    .line 177
    .line 178
    :cond_c
    iget-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->stereoFrameBuffer:Ljava/nio/ByteBuffer;

    .line 179
    .line 180
    if-eqz p1, :cond_e

    .line 181
    .line 182
    iget-object v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 183
    .line 184
    if-eqz v0, :cond_d

    .line 185
    .line 186
    aget-object v1, v0, v2

    .line 187
    .line 188
    :cond_d
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 189
    .line 190
    .line 191
    :cond_e
    iget-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 192
    .line 193
    if-eqz p1, :cond_f

    .line 194
    .line 195
    aget-object p1, p1, v3

    .line 196
    .line 197
    if-eqz p1, :cond_f

    .line 198
    .line 199
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 200
    .line 201
    .line 202
    :cond_f
    iget-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->resampledChannels:[Ljava/nio/ByteBuffer;

    .line 203
    .line 204
    if-eqz p1, :cond_10

    .line 205
    .line 206
    aget-object p1, p1, v2

    .line 207
    .line 208
    if-eqz p1, :cond_10

    .line 209
    .line 210
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 211
    .line 212
    .line 213
    :cond_10
    iget-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->stereoFrameBuffer:Ljava/nio/ByteBuffer;

    .line 214
    .line 215
    if-eqz p1, :cond_11

    .line 216
    .line 217
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 218
    .line 219
    .line 220
    :cond_11
    iget-object p0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->stereoFrameBuffer:Ljava/nio/ByteBuffer;

    .line 221
    .line 222
    if-eqz p0, :cond_12

    .line 223
    .line 224
    invoke-virtual {p0}, Ljava/nio/Buffer;->limit()I

    .line 225
    .line 226
    .line 227
    :cond_12
    return-void
.end method

.method private final writePcm16BitFloat(SLjava/nio/ByteBuffer;)V
    .locals 4

    .line 1
    const/high16 p0, 0x38000000

    .line 2
    .line 3
    int-to-float p1, p1

    .line 4
    mul-float/2addr p1, p0

    .line 5
    float-to-double v0, p1

    .line 6
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 7
    .line 8
    cmpl-double p0, v0, v2

    .line 9
    .line 10
    if-lez p0, :cond_0

    .line 11
    .line 12
    const/high16 p1, 0x3f800000    # 1.0f

    .line 13
    .line 14
    :cond_0
    float-to-double v0, p1

    .line 15
    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    .line 16
    .line 17
    cmpg-double p0, v0, v2

    .line 18
    .line 19
    if-gez p0, :cond_1

    .line 20
    .line 21
    const/high16 p1, -0x40800000    # -1.0f

    .line 22
    .line 23
    :cond_1
    invoke-static {p1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    sget p1, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->FLOAT_NAN_AS_INT:I

    .line 28
    .line 29
    if-ne p0, p1, :cond_2

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    invoke-static {p0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    :cond_2
    invoke-virtual {p2, p0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final getLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->level:F

    .line 2
    .line 3
    return p0
.end method

.method public final getMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->mode:I

    .line 2
    .line 3
    return p0
.end method

.method public final getModelName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->modelName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlayerVocalAttenuationState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->playerVocalAttenuationState:I

    .line 2
    .line 3
    return p0
.end method

.method public final getVocalAttenuationStateProvider()Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "vocalAttenuationStateProvider"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public isActive()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;->isActive()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public isEnded()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;->isEnded()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public onConfigure(Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;)Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;
    .locals 2

    .line 1
    const-string v0, "inputAudioFormat"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->getVocalAttenuationStateProvider()Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->getState()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->playerVocalAttenuationState:I

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    iput v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->mode:I

    .line 22
    .line 23
    new-instance p0, Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;

    .line 24
    .line 25
    iget v0, p1, Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;->sampleRate:I

    .line 26
    .line 27
    iget p1, p1, Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;->channelCount:I

    .line 28
    .line 29
    const/4 v1, 0x4

    .line 30
    invoke-direct {p0, v0, p1, v1}, Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;-><init>(III)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public onFlush()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;->onFlush()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onQueueEndOfStream()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;->onQueueEndOfStream()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public queueInput(Ljava/nio/ByteBuffer;)V
    .locals 4

    .line 1
    const-string v0, "inputBuffer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->logMetrics()V

    .line 7
    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->mode:I

    .line 10
    .line 11
    iget v1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->level:F

    .line 12
    .line 13
    iget-boolean v2, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->FORCE_DISABLE:Z

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    if-ne v0, v3, :cond_0

    .line 17
    .line 18
    const v0, 0x3f7d70a4    # 0.99f

    .line 19
    .line 20
    .line 21
    cmpg-float v0, v1, v0

    .line 22
    .line 23
    if-gtz v0, :cond_0

    .line 24
    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->processInputBuffer(Ljava/nio/ByteBuffer;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->passThroughInputAsFloat(Ljava/nio/ByteBuffer;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final setLevel(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->level:F

    .line 2
    .line 3
    return-void
.end method

.method public final setMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->mode:I

    .line 2
    .line 3
    return-void
.end method

.method public final setModelName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->modelName:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setPlayerVocalAttenuationState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->playerVocalAttenuationState:I

    .line 2
    .line 3
    return-void
.end method

.method public final setVocalAttenuationStateProvider(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 7
    .line 8
    return-void
.end method

.method public final size(Ljava/nio/ByteBuffer;)I
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    sub-int/2addr p1, p0

    .line 15
    return p1
.end method
