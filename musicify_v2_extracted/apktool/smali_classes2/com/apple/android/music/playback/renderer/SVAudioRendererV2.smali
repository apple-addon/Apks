.class public Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;
.super Lcom/google/android/exoplayer2/BaseRenderer;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/util/MediaClock;
.implements Landroid/os/Handler$Callback;
.implements Lcom/apple/android/music/playback/renderer/SVAudioConsumptionObserver;
.implements Lcom/google/android/exoplayer2/audio/AudioSink$Listener;
.implements Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/renderer/SVAudioRendererV2$SVAudioRendererException;
    }
.end annotation


# static fields
.field private static final DEBUG:Z = false

.field private static final TAG:Ljava/lang/String; = "SVAudioRendererV2"

.field private static final TARGET_LOUDNESS_LUFS:I

.field private static final defaultEncoderDelay:I = 0x840


# instance fields
.field private allowPositionDiscontinuity:Z

.field private appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

.field private audioCapabilities:Lcom/google/android/exoplayer2/audio/AudioCapabilities;

.field private audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

.field private audioProcessors:[Lcom/google/android/exoplayer2/audio/AudioProcessor;

.field private audioRendererId:I

.field private audioSessionId:I

.field private audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

.field private audioSpecificInfo:Ljava/nio/ByteBuffer;

.field private context:Landroid/content/Context;

.field private contextProvider:Lcom/apple/android/music/playback/foothill/FootHillContextProvider;

.field private currentPosition:J

.field private decoderCounters:Lcom/google/android/exoplayer2/decoder/DecoderCounters;

.field private decoderInputBuffers:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/playback/renderer/SVAudioBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private decoderOutputBitRate:I

.field private decoderOutputBitsPerChannel:I

.field private decoderOutputBuffers:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private decoderOutputCodec:Ljava/lang/String;

.field private decoderOutputFormat:I

.field private decoderOutputFramesPerPacket:I

.field private decoderOutputMimeType:Ljava/lang/String;

.field private decoderOutputNumOfChannels:I

.field private decoderOutputSampleRate:I

.field private final drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

.field private eventDispatcher:Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

.field private filledFirstBuffer:Z

.field private filledFirstBufferStartTimestampMs:J

.field private final flagsOnlyBuffer:Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

.field private final formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

.field private handler:Landroid/os/Handler;

.field private inputBufferIdx:I

.field private inputFormat:Lcom/google/android/exoplayer2/Format;

.field private inputStreamReceivedEOS:Z

.field private internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

.field private internalErrorHandlingInProgress:Z

.field private isSoundCheckEnabled:Z

.field private observer:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

.field private oldInputFormat:Lcom/google/android/exoplayer2/Format;

.field private outputBufferIdx:I

.field private outputBufferTs:J

.field private outputStreamChanged:Z

.field private outputStreamReceivedEOS:Z

.field private pendingVolume:F

.field private reconfigurationInProgress:Z

.field private reconfigureOutputBuffers:Z

.field private renderedFirstFrame:Z

.field private renderedFirstFrameStartTimestampMs:J

.field private resamplingAudioProcessor:Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;

.field private soundCheckGain:F

.field private underrunCounter:I

.field private vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

.field private vocalsAudioProcessor:Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/a;->c()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v2, "toLowerCase(...)"

    .line 16
    .line 17
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v3, "Rivian"

    .line 21
    .line 22
    invoke-virtual {v3, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-static {v0, v1, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    const/16 v0, -0x10

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/16 v0, -0xe

    .line 40
    .line 41
    :goto_0
    sput v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->TARGET_LOUDNESS_LUFS:I

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILcom/apple/android/music/playback/renderer/SVAudioRendererObserver;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/apple/android/music/playback/foothill/FootHillContextProvider;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p8

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    invoke-direct {v0, v5}, Lcom/google/android/exoplayer2/BaseRenderer;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const/high16 v6, 0x3f800000    # 1.0f

    .line 16
    .line 17
    iput v6, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->pendingVolume:F

    .line 18
    .line 19
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    iput-object v7, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->context:Landroid/content/Context;

    .line 24
    .line 25
    iput v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 26
    .line 27
    iput-object v2, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->observer:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 28
    .line 29
    new-instance v7, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 30
    .line 31
    move-object/from16 v8, p5

    .line 32
    .line 33
    move-object/from16 v9, p6

    .line 34
    .line 35
    invoke-direct {v7, v8, v9}, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;-><init>(Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;)V

    .line 36
    .line 37
    .line 38
    iput-object v7, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->eventDispatcher:Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 39
    .line 40
    const-wide/16 v7, 0x0

    .line 41
    .line 42
    iput-wide v7, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->currentPosition:J

    .line 43
    .line 44
    new-instance v9, Lcom/google/android/exoplayer2/FormatHolder;

    .line 45
    .line 46
    invoke-direct {v9}, Lcom/google/android/exoplayer2/FormatHolder;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 50
    .line 51
    move-object/from16 v9, p7

    .line 52
    .line 53
    iput-object v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->contextProvider:Lcom/apple/android/music/playback/foothill/FootHillContextProvider;

    .line 54
    .line 55
    const/16 v9, 0x40

    .line 56
    .line 57
    invoke-static {v9}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    iput-object v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSpecificInfo:Ljava/nio/ByteBuffer;

    .line 62
    .line 63
    new-instance v9, Ljava/util/ArrayList;

    .line 64
    .line 65
    const/4 v10, 0x5

    .line 66
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 67
    .line 68
    .line 69
    iput-object v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderInputBuffers:Ljava/util/ArrayList;

    .line 70
    .line 71
    const/4 v9, 0x0

    .line 72
    move v11, v9

    .line 73
    :goto_0
    if-ge v11, v10, :cond_0

    .line 74
    .line 75
    new-instance v12, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;

    .line 76
    .line 77
    const/16 v13, 0x1680

    .line 78
    .line 79
    invoke-direct {v12, v13}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;-><init>(I)V

    .line 80
    .line 81
    .line 82
    iget-object v13, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderInputBuffers:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-virtual {v13, v11, v12}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    add-int/2addr v11, v5

    .line 88
    goto :goto_0

    .line 89
    :cond_0
    iput v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 90
    .line 91
    new-instance v10, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 92
    .line 93
    invoke-direct {v10, v9}, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;-><init>(I)V

    .line 94
    .line 95
    .line 96
    iput-object v10, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->flagsOnlyBuffer:Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 97
    .line 98
    new-instance v10, Lcom/google/android/exoplayer2/decoder/DecoderCounters;

    .line 99
    .line 100
    invoke-direct {v10}, Lcom/google/android/exoplayer2/decoder/DecoderCounters;-><init>()V

    .line 101
    .line 102
    .line 103
    iput-object v10, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderCounters:Lcom/google/android/exoplayer2/decoder/DecoderCounters;

    .line 104
    .line 105
    iput-boolean v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 106
    .line 107
    iput-boolean v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamReceivedEOS:Z

    .line 108
    .line 109
    iput-boolean v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamChanged:Z

    .line 110
    .line 111
    iput-boolean v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 112
    .line 113
    iput-boolean v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigureOutputBuffers:Z

    .line 114
    .line 115
    new-instance v10, Lta/a;

    .line 116
    .line 117
    invoke-direct {v10, v1}, Lta/a;-><init>(I)V

    .line 118
    .line 119
    .line 120
    iput-object v10, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 121
    .line 122
    invoke-interface {v10, v2}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->setObserver(Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;)V

    .line 123
    .line 124
    .line 125
    const/4 v1, 0x0

    .line 126
    iput-object v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 127
    .line 128
    const/4 v2, -0x1

    .line 129
    iput v2, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSessionId:I

    .line 130
    .line 131
    sget-object v10, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a:Lcom/apple/android/music/util/AudioDeviceCapabilities;

    .line 132
    .line 133
    const-string v13, "SM-G920"

    .line 134
    .line 135
    const-string v14, "SM-G925"

    .line 136
    .line 137
    const-string v11, "SM-A810"

    .line 138
    .line 139
    const-string v12, "SM-G890"

    .line 140
    .line 141
    const-string v15, "SM-G928"

    .line 142
    .line 143
    const-string v16, "SM-N920"

    .line 144
    .line 145
    filled-new-array/range {v11 .. v16}, [Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    move v11, v9

    .line 150
    :goto_1
    const/4 v12, 0x6

    .line 151
    if-ge v11, v12, :cond_2

    .line 152
    .line 153
    aget-object v12, v10, v11

    .line 154
    .line 155
    sget-object v13, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 156
    .line 157
    const-string v14, "MODEL"

    .line 158
    .line 159
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v13, v12, v5}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 163
    .line 164
    .line 165
    move-result v12

    .line 166
    if-eqz v12, :cond_1

    .line 167
    .line 168
    move v5, v9

    .line 169
    goto :goto_2

    .line 170
    :cond_1
    add-int/2addr v11, v5

    .line 171
    goto :goto_1

    .line 172
    :cond_2
    :goto_2
    invoke-direct {v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    invoke-direct {v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->createAudioProcessors()[Lcom/google/android/exoplayer2/audio/AudioProcessor;

    .line 176
    .line 177
    .line 178
    move-result-object v10

    .line 179
    iput-object v10, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioProcessors:[Lcom/google/android/exoplayer2/audio/AudioProcessor;

    .line 180
    .line 181
    new-instance v11, Lcom/google/android/exoplayer2/audio/DefaultAudioSink;

    .line 182
    .line 183
    invoke-direct {v11, v3, v10, v5, v9}, Lcom/google/android/exoplayer2/audio/DefaultAudioSink;-><init>(Lcom/google/android/exoplayer2/audio/AudioCapabilities;[Lcom/google/android/exoplayer2/audio/AudioProcessor;ZZ)V

    .line 184
    .line 185
    .line 186
    iput-object v11, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 187
    .line 188
    invoke-interface {v11, v0}, Lcom/google/android/exoplayer2/audio/AudioSink;->setListener(Lcom/google/android/exoplayer2/audio/AudioSink$Listener;)V

    .line 189
    .line 190
    .line 191
    iput-object v3, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCapabilities:Lcom/google/android/exoplayer2/audio/AudioCapabilities;

    .line 192
    .line 193
    iput-object v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 194
    .line 195
    iput-boolean v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorHandlingInProgress:Z

    .line 196
    .line 197
    new-instance v1, Ljava/util/ArrayList;

    .line 198
    .line 199
    const/16 v3, 0x8

    .line 200
    .line 201
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 202
    .line 203
    .line 204
    iput-object v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBuffers:Ljava/util/ArrayList;

    .line 205
    .line 206
    iput v2, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I

    .line 207
    .line 208
    iput-wide v7, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferTs:J

    .line 209
    .line 210
    iput-boolean v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->allowPositionDiscontinuity:Z

    .line 211
    .line 212
    iput v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputSampleRate:I

    .line 213
    .line 214
    iput v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputNumOfChannels:I

    .line 215
    .line 216
    iput v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFormat:I

    .line 217
    .line 218
    iput v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFramesPerPacket:I

    .line 219
    .line 220
    iput v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBitsPerChannel:I

    .line 221
    .line 222
    const-string v1, ""

    .line 223
    .line 224
    iput-object v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputMimeType:Ljava/lang/String;

    .line 225
    .line 226
    iput-object v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputCodec:Ljava/lang/String;

    .line 227
    .line 228
    iput v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBitRate:I

    .line 229
    .line 230
    iput v6, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->soundCheckGain:F

    .line 231
    .line 232
    iput-boolean v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->isSoundCheckEnabled:Z

    .line 233
    .line 234
    iput-object v4, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 235
    .line 236
    invoke-interface {v4, v0}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;->addLicenseKeyListener(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;)V

    .line 237
    .line 238
    .line 239
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    iput-wide v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrameStartTimestampMs:J

    .line 245
    .line 246
    iput-wide v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBufferStartTimestampMs:J

    .line 247
    .line 248
    iput v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->underrunCounter:I

    .line 249
    .line 250
    invoke-direct {v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    return-void
.end method

.method private LOGD(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method private broadcastAudioSessionId(I)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "android.media.extra.AUDIO_SESSION"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->context:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v1, "android.media.extra.PACKAGE_NAME"

    .line 20
    .line 21
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->context:Landroid/content/Context;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private changesDecoderOutput(Lcom/google/android/exoplayer2/Format;)Z
    .locals 5

    .line 1
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object v0, v1

    .line 9
    :goto_0
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    move-object v1, v2

    .line 14
    :cond_1
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 15
    .line 16
    const/4 v3, -0x1

    .line 17
    if-eq v2, v3, :cond_2

    .line 18
    .line 19
    iget v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputSampleRate:I

    .line 20
    .line 21
    if-ne v2, v4, :cond_5

    .line 22
    .line 23
    :cond_2
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 24
    .line 25
    if-eq v2, v3, :cond_3

    .line 26
    .line 27
    iget v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputNumOfChannels:I

    .line 28
    .line 29
    if-ne v2, v3, :cond_5

    .line 30
    .line 31
    :cond_3
    iget p1, p1, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 32
    .line 33
    iget v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBitsPerChannel:I

    .line 34
    .line 35
    if-ne p1, v2, :cond_5

    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputMimeType:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_5

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputCodec:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-nez p0, :cond_4

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_4
    const/4 p0, 0x0

    .line 55
    return p0

    .line 56
    :cond_5
    :goto_1
    const/4 p0, 0x1

    .line 57
    return p0
.end method

.method private composeAudioStreamInformationMessage()Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 2
    .line 3
    const-string v1, "inputFormat: "

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/Format;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, " outputFormat: sampleRate[ "

    .line 28
    .line 29
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputSampleRate:I

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v2, " ] numOfChannels[ "

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputNumOfChannels:I

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v2, " ] framesPerPacket[ "

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFramesPerPacket:I

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v2, " ] outputFormat[ "

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFormat:I

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 72
    .line 73
    if-eqz v2, :cond_12

    .line 74
    .line 75
    iget v3, v2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 76
    .line 77
    const/4 v4, 0x3

    .line 78
    const-string v5, " hash: "

    .line 79
    .line 80
    const/4 v6, 0x0

    .line 81
    if-ne v3, v4, :cond_5

    .line 82
    .line 83
    iget-object v2, v2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 84
    .line 85
    if-eqz v2, :cond_1

    .line 86
    .line 87
    array-length v3, v2

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    move v3, v6

    .line 90
    :goto_0
    if-eqz v2, :cond_2

    .line 91
    .line 92
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    move v2, v6

    .line 98
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 99
    .line 100
    iget-object p0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 101
    .line 102
    if-eqz p0, :cond_3

    .line 103
    .line 104
    array-length v4, p0

    .line 105
    goto :goto_2

    .line 106
    :cond_3
    move v4, v6

    .line 107
    :goto_2
    if-eqz p0, :cond_4

    .line 108
    .line 109
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    :cond_4
    const-string p0, " encryption: PROTECTION_TYPE_SUBSCRIPTION sinf1 len: "

    .line 114
    .line 115
    const-string v7, " sinf2 len: "

    .line 116
    .line 117
    invoke-static {p0, v3, v5, v2, v7}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    goto/16 :goto_7

    .line 135
    .line 136
    :cond_5
    const/4 p0, 0x2

    .line 137
    if-ne v3, p0, :cond_8

    .line 138
    .line 139
    iget-object p0, v2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 140
    .line 141
    if-eqz p0, :cond_6

    .line 142
    .line 143
    array-length v2, p0

    .line 144
    goto :goto_3

    .line 145
    :cond_6
    move v2, v6

    .line 146
    :goto_3
    if-eqz p0, :cond_7

    .line 147
    .line 148
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    :cond_7
    const-string p0, " encryption: PROTECTION_TYPE_PURCHASE_DP_INFO dpInfo len: "

    .line 153
    .line 154
    invoke-static {v2, v6, p0, v5}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    goto :goto_7

    .line 159
    :cond_8
    const/4 p0, 0x6

    .line 160
    if-ne v3, p0, :cond_b

    .line 161
    .line 162
    iget-object p0, v2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 163
    .line 164
    if-eqz p0, :cond_9

    .line 165
    .line 166
    array-length v2, p0

    .line 167
    goto :goto_4

    .line 168
    :cond_9
    move v2, v6

    .line 169
    :goto_4
    if-eqz p0, :cond_a

    .line 170
    .line 171
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    :cond_a
    const-string p0, " encryption: PROTECTION_TYPE_PURCHASE_SINF dpInfo len: "

    .line 176
    .line 177
    invoke-static {v2, v6, p0, v5}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    goto :goto_7

    .line 182
    :cond_b
    const/4 p0, 0x5

    .line 183
    const-string v4, " keyHash: "

    .line 184
    .line 185
    if-ne v3, p0, :cond_e

    .line 186
    .line 187
    iget-object p0, v2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 188
    .line 189
    if-eqz p0, :cond_c

    .line 190
    .line 191
    array-length v2, p0

    .line 192
    goto :goto_5

    .line 193
    :cond_c
    move v2, v6

    .line 194
    :goto_5
    if-eqz p0, :cond_d

    .line 195
    .line 196
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    :cond_d
    const-string p0, " encryption: PROTECTION_TYPE_PASTIS_TS keyLen: "

    .line 201
    .line 202
    invoke-static {v2, v6, p0, v4}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    goto :goto_7

    .line 207
    :cond_e
    const/4 p0, 0x7

    .line 208
    if-ne v3, p0, :cond_11

    .line 209
    .line 210
    iget-object p0, v2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 211
    .line 212
    if-eqz p0, :cond_f

    .line 213
    .line 214
    array-length v2, p0

    .line 215
    goto :goto_6

    .line 216
    :cond_f
    move v2, v6

    .line 217
    :goto_6
    if-eqz p0, :cond_10

    .line 218
    .line 219
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    :cond_10
    const-string p0, " encryption: PROTECTION_TYPE_PASTIS_FMP4 keyLen: "

    .line 224
    .line 225
    invoke-static {v2, v6, p0, v4}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    goto :goto_7

    .line 230
    :cond_11
    const-string p0, " encryption: "

    .line 231
    .line 232
    goto :goto_7

    .line 233
    :cond_12
    const-string p0, " encryption: NONE"

    .line 234
    .line 235
    :goto_7
    invoke-static {v1, v0, p0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    return-object p0
.end method

.method private consumeDecoderOutputBuffers()Z
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigureOutputBuffers:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    iget v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I

    .line 15
    .line 16
    const/4 v2, -0x1

    .line 17
    if-eq v0, v2, :cond_2

    .line 18
    .line 19
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBuffers:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBuffers:Ljava/util/ArrayList;

    .line 35
    .line 36
    iget v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 43
    .line 44
    :goto_0
    move v3, v1

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 47
    .line 48
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->bufferToBeRendered()Lcom/apple/android/music/renderer/javanative/SVBuffer;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVBuffer;->id()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    iput v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVBuffer;->ts()J

    .line 61
    .line 62
    .line 63
    move-result-wide v3

    .line 64
    iput-wide v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferTs:J

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVBuffer;->outputStreamChanged()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    iput-boolean v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamChanged:Z

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVBuffer;->isEOS()Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    iget-object v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBuffers:Ljava/util/ArrayList;

    .line 77
    .line 78
    iget v5, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I

    .line 79
    .line 80
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    check-cast v4, Ljava/nio/ByteBuffer;

    .line 85
    .line 86
    if-eqz v4, :cond_3

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVBuffer;->occupancy()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-virtual {v4, v0}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 93
    .line 94
    .line 95
    :cond_3
    move-object v0, v4

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    const/4 v0, 0x0

    .line 98
    goto :goto_0

    .line 99
    :goto_2
    const-string v4, "consumeDecoderOutputBuffers() id: "

    .line 100
    .line 101
    if-nez v0, :cond_5

    .line 102
    .line 103
    new-instance v0, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 109
    .line 110
    const-string v3, " no buffers to be consumed"

    .line 111
    .line 112
    invoke-static {v2, v3, v0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    return v1

    .line 120
    :cond_5
    const/4 v5, 0x1

    .line 121
    :try_start_0
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-lez v6, :cond_7

    .line 126
    .line 127
    iget-object v6, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 128
    .line 129
    iget-wide v7, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferTs:J

    .line 130
    .line 131
    invoke-interface {v6, v0, v7, v8}, Lcom/google/android/exoplayer2/audio/AudioSink;->handleBuffer(Ljava/nio/ByteBuffer;J)Z

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    if-eqz v6, :cond_6

    .line 136
    .line 137
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 141
    .line 142
    .line 143
    iget-object v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 144
    .line 145
    iget v6, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I

    .line 146
    .line 147
    invoke-interface {v4, v6}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->bufferConsumed(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 151
    .line 152
    .line 153
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->maybeNotifyFirstDecodedBuffer()V

    .line 154
    .line 155
    .line 156
    :goto_3
    move v0, v5

    .line 157
    goto :goto_5

    .line 158
    :cond_6
    new-instance v6, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v6, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    iget v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 164
    .line 165
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    const-string v4, " NOT FULLY CONSUMED bufferId: "

    .line 169
    .line 170
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    iget v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I

    .line 174
    .line 175
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string v4, " ts: "

    .line 179
    .line 180
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    iget-wide v7, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferTs:J

    .line 184
    .line 185
    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string v4, " position: "

    .line 189
    .line 190
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_7
    if-eqz v3, :cond_8

    .line 209
    .line 210
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 214
    .line 215
    .line 216
    iget-object v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 217
    .line 218
    iget v6, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I

    .line 219
    .line 220
    invoke-interface {v4, v6}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->bufferConsumed(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 224
    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_8
    :goto_4
    move v0, v1

    .line 228
    :goto_5
    iget-boolean v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 229
    .line 230
    if-eqz v4, :cond_9

    .line 231
    .line 232
    iget-boolean v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamChanged:Z

    .line 233
    .line 234
    if-eqz v4, :cond_9

    .line 235
    .line 236
    move v4, v5

    .line 237
    goto :goto_6

    .line 238
    :cond_9
    move v4, v1

    .line 239
    :goto_6
    iget-boolean v6, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 240
    .line 241
    if-eqz v6, :cond_a

    .line 242
    .line 243
    iget-boolean v6, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamChanged:Z
    :try_end_0
    .catch Lcom/google/android/exoplayer2/audio/AudioSink$InitializationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/google/android/exoplayer2/audio/AudioSink$WriteException; {:try_start_0 .. :try_end_0} :catch_1

    .line 244
    .line 245
    if-eqz v6, :cond_a

    .line 246
    .line 247
    move v1, v5

    .line 248
    :cond_a
    if-eqz v3, :cond_b

    .line 249
    .line 250
    :try_start_1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 254
    .line 255
    iget-object v3, v3, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 256
    .line 257
    invoke-static {v3}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 261
    .line 262
    iget-object v3, v3, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 263
    .line 264
    invoke-direct {p0, v3}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->initializeAudioSink(Lcom/google/android/exoplayer2/Format;)V

    .line 265
    .line 266
    .line 267
    iget-boolean v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 268
    .line 269
    if-eqz v3, :cond_b

    .line 270
    .line 271
    iput-boolean v5, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamReceivedEOS:Z
    :try_end_1
    .catch Lcom/google/android/exoplayer2/ExoPlaybackException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lcom/google/android/exoplayer2/audio/AudioSink$InitializationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lcom/google/android/exoplayer2/audio/AudioSink$WriteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 272
    .line 273
    :catch_0
    :cond_b
    :try_start_2
    iget-boolean v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 274
    .line 275
    if-eqz v3, :cond_c

    .line 276
    .line 277
    iget-boolean v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamReceivedEOS:Z

    .line 278
    .line 279
    if-eqz v3, :cond_c

    .line 280
    .line 281
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move v1, v5

    .line 285
    :cond_c
    if-eqz v0, :cond_e

    .line 286
    .line 287
    if-nez v4, :cond_d

    .line 288
    .line 289
    if-eqz v1, :cond_e

    .line 290
    .line 291
    :cond_d
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 295
    .line 296
    invoke-interface {v0}, Lcom/google/android/exoplayer2/audio/AudioSink;->playToEndOfStream()V

    .line 297
    .line 298
    .line 299
    if-eqz v1, :cond_e

    .line 300
    .line 301
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    iput-boolean v5, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigureOutputBuffers:Z

    .line 305
    .line 306
    :cond_e
    iput v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I
    :try_end_2
    .catch Lcom/google/android/exoplayer2/audio/AudioSink$InitializationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lcom/google/android/exoplayer2/audio/AudioSink$WriteException; {:try_start_2 .. :try_end_2} :catch_1

    .line 307
    .line 308
    :catch_1
    return v5
.end method

.method private consumeFromInputStream()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalPendingInternalError()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderInputBuffers:Ljava/util/ArrayList;

    .line 21
    .line 22
    iget v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->isWaitingToBeProcessed()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const-string v2, "consumeFromInputStream() nextBufferIdx: "

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    new-instance v0, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 44
    .line 45
    const-string v2, " IS WAITING TO BE PROCESSED"

    .line 46
    .line 47
    invoke-static {v1, v2, v0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 61
    .line 62
    const-string v3, " IS AVAILABLE"

    .line 63
    .line 64
    invoke-static {v2, v3, v1}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    const/4 v3, 0x0

    .line 78
    invoke-virtual {p0, v1, v2, v3}, Lcom/google/android/exoplayer2/BaseRenderer;->readSource(Lcom/google/android/exoplayer2/FormatHolder;Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;Z)I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    const/4 v2, -0x5

    .line 83
    if-eq v1, v2, :cond_7

    .line 84
    .line 85
    const/4 v2, -0x4

    .line 86
    if-eq v1, v2, :cond_6

    .line 87
    .line 88
    const/4 v0, -0x3

    .line 89
    if-eq v1, v0, :cond_5

    .line 90
    .line 91
    const/4 v0, -0x1

    .line 92
    if-eq v1, v0, :cond_4

    .line 93
    .line 94
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_5
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_6
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->maybeNotifyRenderedFirstFrame(Lcom/apple/android/music/playback/renderer/SVAudioBuffer;)V

    .line 107
    .line 108
    .line 109
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decodeAudioBuffer(Lcom/apple/android/music/playback/renderer/SVAudioBuffer;)V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_7
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 117
    .line 118
    iget-object v0, v0, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 119
    .line 120
    invoke-static {v0}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 124
    .line 125
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 126
    .line 127
    iget-object v1, v1, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 128
    .line 129
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/util/AudioRendererUtil;->equalsFormatForReconfiguration(Lcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/Format;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_0

    .line 134
    .line 135
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 139
    .line 140
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 144
    .line 145
    iget-object v0, v0, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 146
    .line 147
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 151
    .line 152
    iget-object v0, v0, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 153
    .line 154
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->updateAudioSpecificInfo(Lcom/google/android/exoplayer2/Format;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 158
    .line 159
    iget-object v0, v0, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 160
    .line 161
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->setAudioFormat(Lcom/google/android/exoplayer2/Format;)V

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 165
    .line 166
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 167
    .line 168
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSpecificInfo:Ljava/nio/ByteBuffer;

    .line 169
    .line 170
    const/4 v3, 0x1

    .line 171
    invoke-interface {v0, v1, v3, v2}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueAudioConfigurationChange(Lcom/google/android/exoplayer2/Format;ILjava/nio/ByteBuffer;)I

    .line 172
    .line 173
    .line 174
    iput-boolean v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 175
    .line 176
    goto/16 :goto_0
.end method

.method private createAudioProcessors()[Lcom/google/android/exoplayer2/audio/AudioProcessor;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->Companion:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;

    .line 3
    .line 4
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;->isDeviceSupported()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;

    .line 11
    .line 12
    invoke-direct {v1}, Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->resamplingAudioProcessor:Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;

    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;

    .line 18
    .line 19
    invoke-direct {v1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->vocalsAudioProcessor:Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->resamplingAudioProcessor:Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    new-array v2, v2, [Lcom/google/android/exoplayer2/audio/AudioProcessor;

    .line 28
    .line 29
    aput-object p0, v2, v0

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    aput-object v1, v2, p0

    .line 33
    .line 34
    return-object v2

    .line 35
    :cond_0
    new-array p0, v0, [Lcom/google/android/exoplayer2/audio/AudioProcessor;

    .line 36
    .line 37
    return-object p0
.end method

.method private createOutputBuffers(Lcom/google/android/exoplayer2/Format;)[Ljava/nio/ByteBuffer;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->framesPerPacket()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFramesPerPacket:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->samplingRate()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputSampleRate:I

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->numberOfChannels()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputNumOfChannels:I

    .line 24
    .line 25
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 29
    .line 30
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->outputFormat()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFormat:I

    .line 35
    .line 36
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->bitsPerChannel()I

    .line 42
    .line 43
    .line 44
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 45
    .line 46
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 47
    .line 48
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->bitsPerChannel()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBitsPerChannel:I

    .line 53
    .line 54
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 55
    .line 56
    const-string v1, ""

    .line 57
    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    move-object v0, v1

    .line 62
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputMimeType:Ljava/lang/String;

    .line 63
    .line 64
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 65
    .line 66
    if-eqz v0, :cond_1

    .line 67
    .line 68
    move-object v1, v0

    .line 69
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputCodec:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 72
    .line 73
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->samplingRate()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    mul-int/lit8 v0, v0, 0x10

    .line 78
    .line 79
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 80
    .line 81
    invoke-interface {v1}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->numberOfChannels()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    mul-int/2addr v1, v0

    .line 86
    iput v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBitRate:I

    .line 87
    .line 88
    iget v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFramesPerPacket:I

    .line 89
    .line 90
    mul-int/lit16 v0, v0, 0x3e8

    .line 91
    .line 92
    iget v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputSampleRate:I

    .line 93
    .line 94
    div-int/2addr v0, v1

    .line 95
    const-string v1, "audio/mp4a-latm"

    .line 96
    .line 97
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    const-string v1, "audio/alac"

    .line 103
    .line 104
    iget-object p1, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    const/16 v1, 0x8

    .line 111
    .line 112
    if-eqz p1, :cond_2

    .line 113
    .line 114
    const-wide/high16 v2, 0x4049000000000000L    # 50.0

    .line 115
    .line 116
    int-to-double v4, v0

    .line 117
    div-double/2addr v2, v4

    .line 118
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 119
    .line 120
    .line 121
    move-result-wide v2

    .line 122
    double-to-int p1, v2

    .line 123
    iget v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFramesPerPacket:I

    .line 124
    .line 125
    mul-int/2addr p1, v0

    .line 126
    iget v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputNumOfChannels:I

    .line 127
    .line 128
    iget v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBitsPerChannel:I

    .line 129
    .line 130
    mul-int/2addr v0, v2

    .line 131
    div-int/2addr v0, v1

    .line 132
    mul-int/2addr v0, p1

    .line 133
    goto :goto_1

    .line 134
    :cond_2
    iget p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputNumOfChannels:I

    .line 135
    .line 136
    mul-int/lit8 p1, p1, 0x4

    .line 137
    .line 138
    iget v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFramesPerPacket:I

    .line 139
    .line 140
    mul-int/2addr p1, v0

    .line 141
    mul-int/lit8 v0, p1, 0x2

    .line 142
    .line 143
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    new-array p0, v1, [Ljava/nio/ByteBuffer;

    .line 147
    .line 148
    const/4 p1, 0x0

    .line 149
    :goto_2
    if-ge p1, v1, :cond_3

    .line 150
    .line 151
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    aput-object v2, p0, p1

    .line 156
    .line 157
    add-int/lit8 p1, p1, 0x1

    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_3
    return-object p0
.end method

.method private createRendererException(Ljava/lang/String;II)Lcom/google/android/exoplayer2/ExoPlaybackException;
    .locals 1

    .line 1
    const/16 v0, -0x29

    .line 2
    .line 3
    if-eq p2, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, -0x28

    .line 6
    .line 7
    if-eq p2, v0, :cond_0

    .line 8
    .line 9
    packed-switch p2, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/playback/model/AudioRendererException;

    .line 13
    .line 14
    invoke-direct {v0, p1, p2, p3}, Lcom/apple/android/music/playback/model/AudioRendererException;-><init>(Ljava/lang/String;II)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :pswitch_0
    new-instance v0, Lcom/apple/android/music/playback/model/DrmException;

    .line 19
    .line 20
    invoke-direct {v0, p2, p3, p1}, Lcom/apple/android/music/playback/model/DrmException;-><init>(IILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->composeAudioStreamInformationMessage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {p1, p2}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/apple/android/music/playback/model/AudioRendererDecoderException;

    .line 33
    .line 34
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/model/AudioRendererDecoderException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/BaseRenderer;->getIndex()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    const/4 p1, 0x0

    .line 42
    const/4 p2, 0x4

    .line 43
    invoke-static {v0, p0, p1, p2}, Lcom/google/android/exoplayer2/ExoPlaybackException;->createForRenderer(Ljava/lang/Exception;ILcom/google/android/exoplayer2/Format;I)Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch -0x1c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private decodeAudioBuffer(Lcom/apple/android/music/playback/renderer/SVAudioBuffer;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/decoder/Buffer;->isEndOfStream()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x1

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v2, v2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->data:Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/nio/Buffer;->position()I

    .line 27
    .line 28
    .line 29
    iput-boolean v4, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/decoder/Buffer;->isDecodeOnly()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    invoke-direct {v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget-wide v4, v2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->timeUs:J

    .line 50
    .line 51
    iget-object v0, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderCounters:Lcom/google/android/exoplayer2/decoder/DecoderCounters;

    .line 52
    .line 53
    iget v0, v0, Lcom/google/android/exoplayer2/decoder/DecoderCounters;->inputBufferCount:I

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v0, v0, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->data:Ljava/nio/ByteBuffer;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v3}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->setWaitingToBeProcessed(Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->clear()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_1
    :goto_0
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    iget-object v2, v2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 80
    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iget-object v2, v2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 88
    .line 89
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->hasValidKeys()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-nez v2, :cond_2

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    iget-object v2, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 97
    .line 98
    new-instance v5, Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    iget-object v6, v6, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 105
    .line 106
    iget-object v6, v6, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 107
    .line 108
    invoke-direct {v5, v6}, Ljava/lang/String;-><init>([B)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v2, v5}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;->obtainNewLicense(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    goto :goto_2

    .line 116
    :cond_3
    :goto_1
    const/4 v2, 0x0

    .line 117
    :goto_2
    if-eqz v2, :cond_4

    .line 118
    .line 119
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    iget-object v5, v5, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 124
    .line 125
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    sget-object v7, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 130
    .line 131
    invoke-virtual {v6, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    iput-object v6, v5, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 136
    .line 137
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    iget-object v5, v5, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 142
    .line 143
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline()Z

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    iput-boolean v6, v5, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    .line 148
    .line 149
    :cond_4
    iget-object v5, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 150
    .line 151
    if-eqz v5, :cond_5

    .line 152
    .line 153
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    iget-object v6, v6, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 158
    .line 159
    invoke-virtual {v5, v6}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-nez v5, :cond_6

    .line 164
    .line 165
    :cond_5
    new-instance v5, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 166
    .line 167
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    iget-object v6, v6, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 172
    .line 173
    invoke-direct {v5, v6}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;-><init>(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V

    .line 174
    .line 175
    .line 176
    iput-object v5, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 177
    .line 178
    invoke-virtual {v5}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->hasValidKeys()Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_6

    .line 183
    .line 184
    invoke-direct {v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    iget-object v5, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 188
    .line 189
    iget v6, v5, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 190
    .line 191
    invoke-direct {v0, v5}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->enqueueDecryptData(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V

    .line 192
    .line 193
    .line 194
    :cond_6
    iget-object v5, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderCounters:Lcom/google/android/exoplayer2/decoder/DecoderCounters;

    .line 195
    .line 196
    iget v6, v5, Lcom/google/android/exoplayer2/decoder/DecoderCounters;->inputBufferCount:I

    .line 197
    .line 198
    add-int/2addr v6, v4

    .line 199
    iput v6, v5, Lcom/google/android/exoplayer2/decoder/DecoderCounters;->inputBufferCount:I

    .line 200
    .line 201
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    iget-wide v5, v5, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->timeUs:J

    .line 206
    .line 207
    const-wide/16 v7, 0x3e8

    .line 208
    .line 209
    div-long/2addr v5, v7

    .line 210
    iget-object v7, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderCounters:Lcom/google/android/exoplayer2/decoder/DecoderCounters;

    .line 211
    .line 212
    iget v7, v7, Lcom/google/android/exoplayer2/decoder/DecoderCounters;->inputBufferCount:I

    .line 213
    .line 214
    int-to-long v12, v7

    .line 215
    invoke-virtual {v1, v4}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->setWaitingToBeProcessed(Z)V

    .line 216
    .line 217
    .line 218
    new-instance v7, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    const-string v8, "decodeAudioBuffer() id: "

    .line 221
    .line 222
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    iget v8, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 226
    .line 227
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string v8, " bufferIdx: "

    .line 231
    .line 232
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    iget v8, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 236
    .line 237
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    const-string v8, " bufferTs: "

    .line 241
    .line 242
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v7, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const-string v5, " seqNum: "

    .line 249
    .line 250
    const-string v6, " size: "

    .line 251
    .line 252
    invoke-static {v7, v5, v12, v13, v6}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    iget-object v8, v8, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->data:Ljava/nio/ByteBuffer;

    .line 260
    .line 261
    invoke-virtual {v8}, Ljava/nio/Buffer;->position()I

    .line 262
    .line 263
    .line 264
    move-result v8

    .line 265
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    const-string v8, " isEOS: "

    .line 269
    .line 270
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    iget-boolean v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 274
    .line 275
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    const-string v9, " replacedBufferKey: "

    .line 279
    .line 280
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    if-eqz v2, :cond_7

    .line 284
    .line 285
    move v3, v4

    .line 286
    :cond_7
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    invoke-direct {v0, v2}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    move-object v2, v8

    .line 297
    iget-object v8, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 298
    .line 299
    iget v9, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 300
    .line 301
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 302
    .line 303
    .line 304
    move-result-object v3

    .line 305
    iget-wide v10, v3, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->timeUs:J

    .line 306
    .line 307
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    iget-object v14, v3, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->data:Ljava/nio/ByteBuffer;

    .line 312
    .line 313
    iget-boolean v15, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 314
    .line 315
    invoke-interface/range {v8 .. v15}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueSample(IJJLjava/nio/ByteBuffer;Z)I

    .line 316
    .line 317
    .line 318
    move-result v3

    .line 319
    if-eqz v3, :cond_8

    .line 320
    .line 321
    invoke-direct {v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    iget-object v1, v1, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->data:Ljava/nio/ByteBuffer;

    .line 329
    .line 330
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 331
    .line 332
    .line 333
    iget v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 334
    .line 335
    add-int/2addr v1, v4

    .line 336
    rem-int/lit8 v1, v1, 0x5

    .line 337
    .line 338
    iput v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 339
    .line 340
    return-void

    .line 341
    :cond_8
    new-instance v3, Ljava/lang/StringBuilder;

    .line 342
    .line 343
    const-string v7, "decodeAudioBuffer() SUCCESS pushing buffer bufferIdx: "

    .line 344
    .line 345
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    iget v7, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 349
    .line 350
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    const-string v7, " ts: "

    .line 354
    .line 355
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 359
    .line 360
    .line 361
    move-result-object v7

    .line 362
    iget-wide v7, v7, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->timeUs:J

    .line 363
    .line 364
    invoke-virtual {v3, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-static {v3, v5, v12, v13, v6}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    iget-object v1, v1, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->data:Ljava/nio/ByteBuffer;

    .line 375
    .line 376
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    iget-boolean v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 387
    .line 388
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    iget v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 399
    .line 400
    add-int/2addr v1, v4

    .line 401
    rem-int/lit8 v1, v1, 0x5

    .line 402
    .line 403
    iput v1, v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 404
    .line 405
    return-void
.end method

.method private enqueueDecryptData(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->contextProvider:Lcom/apple/android/music/playback/foothill/FootHillContextProvider;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/foothill/FootHillContextProvider;->contextIdentitifer()I

    .line 4
    .line 5
    .line 6
    move-result v6

    .line 7
    iget v2, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-ne v2, v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 13
    .line 14
    iget-object v3, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 15
    .line 16
    iget-object v4, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    invoke-interface/range {v1 .. v6}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueDecryptData(I[B[BZI)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    const/4 v0, 0x2

    .line 24
    if-eq v2, v0, :cond_5

    .line 25
    .line 26
    const/4 v0, 0x6

    .line 27
    if-ne v2, v0, :cond_1

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    const/4 v0, 0x5

    .line 31
    if-eq v2, v0, :cond_3

    .line 32
    .line 33
    const/4 v0, 0x7

    .line 34
    if-ne v2, v0, :cond_2

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-interface/range {v1 .. v6}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueDecryptData(I[B[BZI)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_3
    :goto_0
    iget-object v0, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 47
    .line 48
    if-nez v0, :cond_4

    .line 49
    .line 50
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    iget-object v0, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 58
    .line 59
    array-length v0, v0

    .line 60
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 61
    .line 62
    iget v2, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 63
    .line 64
    iget-object v3, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    iget-boolean v5, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    .line 68
    .line 69
    invoke-interface/range {v1 .. v6}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueDecryptData(I[B[BZI)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_5
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 74
    .line 75
    iget-object v3, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 76
    .line 77
    const/4 p0, 0x0

    .line 78
    new-array v4, p0, [B

    .line 79
    .line 80
    const/4 v5, 0x0

    .line 81
    invoke-interface/range {v1 .. v6}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueDecryptData(I[B[BZI)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method private enqueueDecryptDataReplacement(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->state()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "enqueueDecryptDataReplacement() for RendererId: %d, audioCodecState: %d"

    .line 22
    .line 23
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 27
    .line 28
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->state()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_7

    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 35
    .line 36
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->state()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v1, 0x1

    .line 41
    if-ne v0, v1, :cond_0

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->contextProvider:Lcom/apple/android/music/playback/foothill/FootHillContextProvider;

    .line 45
    .line 46
    invoke-interface {v0}, Lcom/apple/android/music/playback/foothill/FootHillContextProvider;->contextIdentitifer()I

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    iget v2, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 51
    .line 52
    const/4 v0, 0x3

    .line 53
    if-ne v2, v0, :cond_1

    .line 54
    .line 55
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 56
    .line 57
    iget-object v3, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 58
    .line 59
    iget-object v4, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 60
    .line 61
    iget-object v5, p2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 62
    .line 63
    iget-object v6, p2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    invoke-interface/range {v1 .. v8}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueDecryptDataReplacement(I[B[B[B[BZI)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_1
    const/4 v0, 0x2

    .line 71
    if-eq v2, v0, :cond_6

    .line 72
    .line 73
    const/4 v0, 0x6

    .line 74
    if-ne v2, v0, :cond_2

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    const/4 v0, 0x5

    .line 78
    if-eq v2, v0, :cond_4

    .line 79
    .line 80
    const/4 v0, 0x7

    .line 81
    if-ne v2, v0, :cond_3

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 85
    .line 86
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 87
    .line 88
    iget v2, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 89
    .line 90
    const/4 v6, 0x0

    .line 91
    const/4 v7, 0x0

    .line 92
    const/4 v3, 0x0

    .line 93
    const/4 v4, 0x0

    .line 94
    const/4 v5, 0x0

    .line 95
    invoke-interface/range {v1 .. v8}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueDecryptDataReplacement(I[B[B[B[BZI)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_4
    :goto_0
    iget-object v0, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 100
    .line 101
    if-nez v0, :cond_5

    .line 102
    .line 103
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_5
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 111
    .line 112
    iget-object v0, v0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 113
    .line 114
    array-length v0, v0

    .line 115
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 116
    .line 117
    iget v2, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 118
    .line 119
    iget-object v3, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 120
    .line 121
    iget-object v5, p2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 122
    .line 123
    const/4 v6, 0x0

    .line 124
    iget-boolean v7, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    .line 125
    .line 126
    const/4 v4, 0x0

    .line 127
    invoke-interface/range {v1 .. v8}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueDecryptDataReplacement(I[B[B[B[BZI)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :cond_6
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 132
    .line 133
    iget-object v3, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 134
    .line 135
    const/4 p0, 0x0

    .line 136
    new-array v4, p0, [B

    .line 137
    .line 138
    iget-object v5, p2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 139
    .line 140
    new-array v6, p0, [B

    .line 141
    .line 142
    const/4 v7, 0x0

    .line 143
    invoke-interface/range {v1 .. v8}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueDecryptDataReplacement(I[B[B[B[BZI)V

    .line 144
    .line 145
    .line 146
    :cond_7
    :goto_3
    return-void
.end method

.method private initializeAudioCodec(Lcom/google/android/exoplayer2/Format;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 4
    .line 5
    const/16 v1, 0x1680

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "Format max input size is over 5k "

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget v1, p1, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Ldc/c;->b(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 29
    .line 30
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->state()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_4

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSpecificInfo:Ljava/nio/ByteBuffer;

    .line 39
    .line 40
    invoke-interface {v0, p1, v1}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->init(Lcom/google/android/exoplayer2/Format;Ljava/nio/ByteBuffer;)Lcom/apple/android/music/renderer/javanative/SVError;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVError;->errorCode()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    :cond_1
    new-instance v1, Lcom/apple/android/music/playback/model/AudioRendererException;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVError;->errorDescription()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVError;->errorCode()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVError;->componentErrorCode()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-direct {v1, v2, v3, v0}, Lcom/apple/android/music/playback/model/AudioRendererException;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/BaseRenderer;->getIndex()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->supportsFormat(Lcom/google/android/exoplayer2/Format;)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-static {v1, v0, p1, v2}, Lcom/google/android/exoplayer2/ExoPlaybackException;->createForRenderer(Ljava/lang/Exception;ILcom/google/android/exoplayer2/Format;I)Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 82
    .line 83
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalPendingInternalError()V

    .line 84
    .line 85
    .line 86
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->requiresOutputBuffers()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_3

    .line 91
    .line 92
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->createOutputBuffers(Lcom/google/android/exoplayer2/Format;)[Ljava/nio/ByteBuffer;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->registerOutputBuffers([Ljava/nio/ByteBuffer;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBuffers:Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBuffers:Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 111
    .line 112
    .line 113
    :cond_3
    return-void

    .line 114
    :cond_4
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->changesDecoderOutput(Lcom/google/android/exoplayer2/Format;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    const/4 v1, 0x1

    .line 119
    if-eqz v0, :cond_5

    .line 120
    .line 121
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/Format;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    iput-boolean v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_5
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 139
    .line 140
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSpecificInfo:Ljava/nio/ByteBuffer;

    .line 141
    .line 142
    invoke-interface {v0, p1, v1, p0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->enqueueAudioConfigurationChange(Lcom/google/android/exoplayer2/Format;ILjava/nio/ByteBuffer;)I

    .line 143
    .line 144
    .line 145
    return-void
.end method

.method private initializeAudioSink(Lcom/google/android/exoplayer2/Format;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    :try_start_0
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget v3, p1, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 16
    .line 17
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 18
    .line 19
    .line 20
    move-result v11

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    const-string v2, "audio/mp4a-latm"

    .line 24
    .line 25
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    const/16 v0, 0x840

    .line 34
    .line 35
    :cond_0
    move v10, v0

    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception v0

    .line 38
    goto :goto_3

    .line 39
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->bitsPerChannel()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const/16 v2, 0x10

    .line 46
    .line 47
    if-eq v0, v2, :cond_1

    .line 48
    .line 49
    const/16 v2, 0x18

    .line 50
    .line 51
    if-eq v0, v2, :cond_3

    .line 52
    .line 53
    const/16 v2, 0x20

    .line 54
    .line 55
    if-eq v0, v2, :cond_2

    .line 56
    .line 57
    :cond_1
    move v5, v1

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/high16 v0, 0x30000000

    .line 60
    .line 61
    :goto_1
    move v5, v0

    .line 62
    goto :goto_2

    .line 63
    :cond_3
    const/high16 v0, 0x20000000

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :goto_2
    iget-object v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 67
    .line 68
    iget v6, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputNumOfChannels:I

    .line 69
    .line 70
    iget v7, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputSampleRate:I

    .line 71
    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v9, 0x0

    .line 74
    invoke-interface/range {v4 .. v11}, Lcom/google/android/exoplayer2/audio/AudioSink;->configure(IIII[III)V

    .line 75
    .line 76
    .line 77
    iget v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSessionId:I

    .line 78
    .line 79
    if-lez v0, :cond_4

    .line 80
    .line 81
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 82
    .line 83
    invoke-interface {v2, v0}, Lcom/google/android/exoplayer2/audio/AudioSink;->setAudioSessionId(I)V
    :try_end_0
    .catch Lcom/google/android/exoplayer2/audio/AudioSink$ConfigurationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    goto :goto_4

    .line 87
    :goto_3
    invoke-static {p1}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    new-instance v2, Lcom/apple/android/music/playback/model/AudioRendererDecoderException;

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-direct {v2, v0}, Lcom/apple/android/music/playback/model/AudioRendererDecoderException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/BaseRenderer;->getIndex()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->supportsFormat(Lcom/google/android/exoplayer2/Format;)I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    invoke-static {v2, v0, p1, v3}, Lcom/google/android/exoplayer2/ExoPlaybackException;->createForRenderer(Ljava/lang/Exception;ILcom/google/android/exoplayer2/Format;I)Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 112
    .line 113
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalPendingInternalError()V

    .line 114
    .line 115
    .line 116
    :cond_4
    :goto_4
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->isSoundCheckEnabled:Z

    .line 117
    .line 118
    if-eqz v0, :cond_5

    .line 119
    .line 120
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->loudness:F

    .line 121
    .line 122
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->setVolumeNormalizationFactor(Ljava/lang/Float;)V

    .line 127
    .line 128
    .line 129
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    invoke-static {p1}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    iget p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->pendingVolume:F

    .line 136
    .line 137
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->handleMessage(ILjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_5
    return-void
.end method

.method private maybeNotifyFirstDecodedBuffer()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBuffer:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->eventDispatcher:Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;->filledFirstDecodedBuffer()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBuffer:Z

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private maybeNotifyRenderedFirstFrame(Lcom/apple/android/music/playback/renderer/SVAudioBuffer;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrame:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-wide v0, p1, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->timeUs:J

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->eventDispatcher:Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;->renderedFirstFrame()V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrame:Z

    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method private static printBytes([BII)V
    .locals 2

    .line 1
    array-length v0, p0

    .line 2
    if-le v0, p2, :cond_0

    .line 3
    .line 4
    :goto_0
    if-ge p1, p2, :cond_0

    .line 5
    .line 6
    aget-byte v0, p0, p1

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "%02x"

    .line 17
    .line 18
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    add-int/lit8 p1, p1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method private varargs registerOutputBuffers([Ljava/nio/ByteBuffer;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->registerOutputBuffers([Ljava/nio/ByteBuffer;)Z

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private reportToCrashlytics(Ljava/lang/String;)V
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2$SVAudioRendererException;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2$SVAudioRendererException;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private requiresOutputBuffers()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->samplingRate()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->numberOfChannels()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 14
    .line 15
    invoke-interface {v2}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->outputFormat()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 20
    .line 21
    invoke-interface {v3}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->requiresOutputBuffers()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    iget v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputSampleRate:I

    .line 28
    .line 29
    if-ne v0, v4, :cond_1

    .line 30
    .line 31
    iget v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputNumOfChannels:I

    .line 32
    .line 33
    if-ne v1, v0, :cond_1

    .line 34
    .line 35
    iget v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFormat:I

    .line 36
    .line 37
    if-eq v2, v0, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return v3

    .line 41
    :cond_1
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    const/4 p0, 0x1

    .line 45
    return p0
.end method

.method private setAudioFormat(Lcom/google/android/exoplayer2/Format;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->oldInputFormat:Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 11
    .line 12
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 19
    .line 20
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->maxInputSize:I

    .line 21
    .line 22
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->encoderDelay:I

    .line 23
    .line 24
    iget p1, p1, Lcom/google/android/exoplayer2/Format;->encoderPadding:I

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/BaseRenderer;->getStream()Lcom/google/android/exoplayer2/source/SampleStream;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    instance-of v0, p1, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->getAssetInfo()Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getPeriodId()J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const-wide/16 v0, 0x0

    .line 46
    .line 47
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->eventDispatcher:Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 48
    .line 49
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 54
    .line 55
    invoke-virtual {p1, v0, p0}, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;->inputFormatChanged(Ljava/lang/Object;Lcom/google/android/exoplayer2/Format;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method private setVolumeNormalizationFactor(Ljava/lang/Float;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    sget v0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->TARGET_LOUDNESS_LUFS:I

    .line 16
    .line 17
    int-to-float v0, v0

    .line 18
    invoke-static {p1, v0}, Lcom/apple/android/music/playback/util/AudioRendererUtil;->calculateVolumeFromLoudness(FF)F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 24
    .line 25
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    iput p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->soundCheckGain:F

    .line 29
    .line 30
    return-void
.end method

.method private signalInternalErrorIfNeeded(Lcom/apple/android/music/renderer/javanative/SVError;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/renderer/javanative/SVError;->errorCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/renderer/javanative/SVError;->errorCode()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, -0x2

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorHandlingInProgress:Z

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorHandlingInProgress:Z

    .line 28
    .line 29
    new-instance v0, Lcom/apple/android/music/playback/model/AudioRendererException;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/renderer/javanative/SVError;->errorDescription()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/renderer/javanative/SVError;->errorCode()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/renderer/javanative/SVError;->componentErrorCode()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-direct {v0, v1, v2, p1}, Lcom/apple/android/music/playback/model/AudioRendererException;-><init>(Ljava/lang/String;II)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/BaseRenderer;->getIndex()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    const/4 v1, 0x0

    .line 51
    const/4 v2, 0x4

    .line 52
    invoke-static {v0, p1, v1, v2}, Lcom/google/android/exoplayer2/ExoPlaybackException;->createForRenderer(Ljava/lang/Exception;ILcom/google/android/exoplayer2/Format;I)Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 57
    .line 58
    invoke-static {p1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    :goto_0
    return-void
.end method

.method private signalPendingInternalError()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorHandlingInProgress:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorHandlingInProgress:Z

    .line 12
    .line 13
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 17
    .line 18
    throw p0

    .line 19
    :cond_1
    :goto_0
    return-void
.end method

.method private tag()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 2
    .line 3
    const-string v1, " "

    .line 4
    .line 5
    const-string v2, ":"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 15
    .line 16
    iget v3, v3, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 17
    .line 18
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 25
    .line 26
    iget v3, v3, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 27
    .line 28
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 35
    .line 36
    iget v3, v3, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSpecificInfo:Ljava/nio/ByteBuffer;

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/nio/Buffer;->position()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const-string v0, ""

    .line 59
    .line 60
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    sget-object v4, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->TAG:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->name()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/BaseRenderer;->getIndex()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 94
    .line 95
    invoke-static {p0, v0, v3}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0
.end method

.method private updateAudioSpecificInfo(Lcom/google/android/exoplayer2/Format;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSpecificInfo:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, [B

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSpecificInfo:Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSpecificInfo:Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const/4 v0, 0x0

    .line 37
    :goto_1
    if-ge v0, p1, :cond_1

    .line 38
    .line 39
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSpecificInfo:Ljava/nio/ByteBuffer;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-static {v1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v2, "%02x"

    .line 57
    .line 58
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    add-int/lit8 v0, v0, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    return-void
.end method


# virtual methods
.method public bufferToBeFilled(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {v0, v1, p1, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->handler:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public destroy()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->stop()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->destroy()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public endOfStream()V
    .locals 0

    .line 1
    return-void
.end method

.method public getAudioProcessors()[Lcom/google/android/exoplayer2/audio/AudioProcessor;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioProcessors:[Lcom/google/android/exoplayer2/audio/AudioProcessor;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAudioRendererId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 2
    .line 3
    return p0
.end method

.method public getAudioSessionId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSessionId:I

    .line 2
    .line 3
    return p0
.end method

.method public getBitDepth()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBitsPerChannel:I

    .line 2
    .line 3
    return p0
.end method

.method public getBitRate()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBitRate:I

    .line 2
    .line 3
    return p0
.end method

.method public getCodec()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputCodec:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCodecMimeType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputMimeType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getInputFormat()Lcom/google/android/exoplayer2/Format;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMediaClock()Lcom/google/android/exoplayer2/util/MediaClock;
    .locals 0

    .line 1
    return-object p0
.end method

.method public getPlaybackParameters()Lcom/google/android/exoplayer2/PlaybackParameters;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/audio/AudioSink;->getPlaybackParameters()Lcom/google/android/exoplayer2/PlaybackParameters;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getPositionUs()J
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->isEnded()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, v1}, Lcom/google/android/exoplayer2/audio/AudioSink;->getCurrentPositionUs(Z)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-string v2, "getPositionUs() audioSinkPosition: "

    .line 12
    .line 13
    const-string v3, " currentPosition: "

    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-wide v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->currentPosition:J

    .line 20
    .line 21
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-wide/high16 v2, -0x8000000000000000L

    .line 32
    .line 33
    cmp-long v2, v0, v2

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    iget-boolean v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->allowPositionDiscontinuity:Z

    .line 38
    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-wide v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->currentPosition:J

    .line 43
    .line 44
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    :goto_0
    iput-wide v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->currentPosition:J

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->allowPositionDiscontinuity:Z

    .line 52
    .line 53
    :cond_1
    iget-wide v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->currentPosition:J

    .line 54
    .line 55
    return-wide v0
.end method

.method public getSampleRate()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputSampleRate:I

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsAudioProcessor()Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->vocalsAudioProcessor:Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;

    .line 2
    .line 3
    return-object p0
.end method

.method public handleErrorNotification(ILjava/lang/String;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1, p1, p3, p2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->handler:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public handleMessage(ILjava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    const/4 v0, 0x2

    if-eq p1, v0, :cond_2

    const/16 v0, 0x2711

    if-eq p1, v0, :cond_0

    goto :goto_1

    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->isSoundCheckEnabled:Z

    .line 12
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    if-eqz p1, :cond_1

    iget p1, p1, Lcom/google/android/exoplayer2/Format;->loudness:F

    goto :goto_0

    :cond_1
    const/high16 p1, 0x7fc00000    # Float.NaN

    :goto_0
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->setVolumeNormalizationFactor(Ljava/lang/Float;)V

    goto :goto_1

    .line 13
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iput p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->pendingVolume:F

    .line 15
    iget-boolean p2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->isSoundCheckEnabled:Z

    if-eqz p2, :cond_3

    iget p2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->soundCheckGain:F

    mul-float/2addr p1, p2

    .line 16
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    invoke-interface {p2, p1}, Lcom/google/android/exoplayer2/audio/AudioSink;->setVolume(F)V

    .line 17
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalPendingInternalError()V

    return-void
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 4

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    const/4 v3, 0x3

    if-eq v0, v3, :cond_0

    return v1

    .line 2
    :cond_0
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget v1, p1, Landroid/os/Message;->arg1:I

    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-direct {p0, v0, v1, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->createRendererException(Ljava/lang/String;II)Lcom/google/android/exoplayer2/ExoPlaybackException;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

    return v2

    .line 3
    :cond_1
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderInputBuffers:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;

    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/exoplayer2/decoder/Buffer;->isEndOfStream()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 7
    :cond_2
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->setWaitingToBeProcessed(Z)V

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    move-result-object p0

    invoke-virtual {p0}, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->clear()V

    return v2
.end method

.method public invalidatePeriodId(Lcom/google/android/exoplayer2/source/SampleStream;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    instance-of p0, p1, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->getAssetInfo()Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setPeriodId(J)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public isEnded()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamReceivedEOS:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 10
    .line 11
    invoke-interface {p0}, Lcom/google/android/exoplayer2/audio/AudioSink;->hasPendingData()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public isReady()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->hasPendingData()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 12
    .line 13
    invoke-interface {v2}, Lcom/google/android/exoplayer2/audio/AudioSink;->hasPendingData()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    move v3, v4

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move v3, v1

    .line 25
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/BaseRenderer;->isSourceReady()Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    if-eqz v3, :cond_3

    .line 34
    .line 35
    if-eqz v5, :cond_3

    .line 36
    .line 37
    :cond_2
    move v1, v4

    .line 38
    :cond_3
    if-nez v1, :cond_4

    .line 39
    .line 40
    new-instance v4, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v6, "isReady() id: "

    .line 43
    .line 44
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget v6, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 48
    .line 49
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v6, " audioCodecHasData: "

    .line 53
    .line 54
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v0, " audioSinkHasData: "

    .line 61
    .line 62
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v0, " hasValidInputFormat: "

    .line 69
    .line 70
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v0, " sourceIsReady: "

    .line 77
    .line 78
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v0, " isReady: "

    .line 85
    .line 86
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    return v1
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 2
    .line 3
    const-string v0, "null"

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    :try_start_0
    invoke-interface {p0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-object p0

    .line 13
    :catch_0
    return-object v0
.end method

.method public notifyStreamChanged()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->eventDispatcher:Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    const-wide/16 v4, -0x1

    .line 8
    .line 9
    const-string v1, "SVAudioCodec"

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;->decoderInitialized(Ljava/lang/String;JJ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onAudioSessionId(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-lez p1, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSessionId:I

    .line 7
    .line 8
    if-eq v0, p1, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->broadcastAudioSessionId(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iput p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSessionId:I

    .line 17
    .line 18
    return-void
.end method

.method public onDeviceWithLowerSampleRate(II)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->eventDispatcher:Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;->onDeviceWithLowerSampleRate(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onDisabled()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrame:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBuffer:Z

    .line 8
    .line 9
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    iput-wide v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrameStartTimestampMs:J

    .line 15
    .line 16
    iput-wide v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBufferStartTimestampMs:J

    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderCounters:Lcom/google/android/exoplayer2/decoder/DecoderCounters;

    .line 19
    .line 20
    iput v0, v1, Lcom/google/android/exoplayer2/decoder/DecoderCounters;->inputBufferCount:I

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 24
    .line 25
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorException:Lcom/google/android/exoplayer2/ExoPlaybackException;

    .line 26
    .line 27
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->internalErrorHandlingInProgress:Z

    .line 28
    .line 29
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 30
    .line 31
    invoke-interface {v2}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->reset()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 35
    .line 36
    invoke-interface {v2}, Lcom/google/android/exoplayer2/audio/AudioSink;->reset()V

    .line 37
    .line 38
    .line 39
    move v2, v0

    .line 40
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderInputBuffers:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-ge v2, v3, :cond_0

    .line 47
    .line 48
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderInputBuffers:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;

    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->reset()V

    .line 57
    .line 58
    .line 59
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    move v2, v0

    .line 63
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBuffers:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-ge v2, v3, :cond_1

    .line 70
    .line 71
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBuffers:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Ljava/nio/ByteBuffer;

    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 80
    .line 81
    .line 82
    add-int/lit8 v2, v2, 0x1

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_1
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 86
    .line 87
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 88
    .line 89
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamReceivedEOS:Z

    .line 90
    .line 91
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamChanged:Z

    .line 92
    .line 93
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputBufferIdx:I

    .line 94
    .line 95
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->handler:Landroid/os/Handler;

    .line 96
    .line 97
    if-eqz v2, :cond_2

    .line 98
    .line 99
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->handler:Landroid/os/Handler;

    .line 103
    .line 104
    const-wide/16 v2, 0x0

    .line 105
    .line 106
    iput-wide v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->currentPosition:J

    .line 107
    .line 108
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->allowPositionDiscontinuity:Z

    .line 109
    .line 110
    const/4 v4, -0x1

    .line 111
    iput v4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I

    .line 112
    .line 113
    iput-wide v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferTs:J

    .line 114
    .line 115
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 116
    .line 117
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputSampleRate:I

    .line 118
    .line 119
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputNumOfChannels:I

    .line 120
    .line 121
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFormat:I

    .line 122
    .line 123
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputFramesPerPacket:I

    .line 124
    .line 125
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBitRate:I

    .line 126
    .line 127
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 128
    .line 129
    iput-object v1, v0, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 130
    .line 131
    const/high16 v0, 0x3f800000    # 1.0f

    .line 132
    .line 133
    iput v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->pendingVolume:F

    .line 134
    .line 135
    return-void
.end method

.method public onEnabled(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalPendingInternalError()V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->handler:Landroid/os/Handler;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    new-instance p1, Landroid/os/Handler;

    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {p1, v0, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->handler:Landroid/os/Handler;

    .line 21
    .line 22
    :cond_0
    iget p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSessionId:I

    .line 23
    .line 24
    if-gtz p1, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->context:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/google/android/exoplayer2/C;->generateAudioSessionIdV21(Landroid/content/Context;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/4 v0, -0x1

    .line 33
    if-ne p1, v0, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 37
    .line 38
    invoke-interface {v0, p1}, Lcom/google/android/exoplayer2/audio/AudioSink;->setAudioSessionId(I)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->broadcastAudioSessionId(I)V

    .line 42
    .line 43
    .line 44
    iput p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSessionId:I

    .line 45
    .line 46
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 47
    .line 48
    if-nez p1, :cond_3

    .line 49
    .line 50
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    iget p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 54
    .line 55
    new-instance v0, Lta/a;

    .line 56
    .line 57
    invoke-direct {v0, p1}, Lta/a;-><init>(I)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->observer:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 63
    .line 64
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->setObserver(Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    return-void
.end method

.method public onKeyRefreshed(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getPreviousLicenseKeyData()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, v1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v1, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 29
    .line 30
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    iget-object v5, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 39
    .line 40
    iget-object v5, v5, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 41
    .line 42
    invoke-static {v5}, Ljava/util/Arrays;->hashCode([B)I

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([B)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    filled-new-array {v2, v4, v5, v0, p1}, [Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const-string v2, "onKeyRefreshed() for RendererId: %d, isKeyEqual: %b, with matchingHashCodes: oldKey=%d currentRendererKeyToBeReplaced=%d, keyData: %s"

    .line 71
    .line 72
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    new-instance v0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 80
    .line 81
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;-><init>(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V

    .line 82
    .line 83
    .line 84
    new-instance v1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 85
    .line 86
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 87
    .line 88
    invoke-direct {v1, v2}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;-><init>(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    iput-object v2, v1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 100
    .line 101
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iput-object p1, v2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 112
    .line 113
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->enqueueDecryptDataReplacement(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V

    .line 114
    .line 115
    .line 116
    :cond_1
    :goto_0
    return-void
.end method

.method public onPositionDiscontinuity()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onPositionReset(JZ)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalPendingInternalError()V

    .line 5
    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrame:Z

    .line 9
    .line 10
    iput-boolean p3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBuffer:Z

    .line 11
    .line 12
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    iput-wide v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrameStartTimestampMs:J

    .line 18
    .line 19
    iput-wide v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBufferStartTimestampMs:J

    .line 20
    .line 21
    iput-wide p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->currentPosition:J

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->allowPositionDiscontinuity:Z

    .line 25
    .line 26
    const/4 p1, -0x1

    .line 27
    iput p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferIdx:I

    .line 28
    .line 29
    const-wide/16 p1, 0x0

    .line 30
    .line 31
    iput-wide p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputBufferTs:J

    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 34
    .line 35
    invoke-interface {p1}, Lcom/google/android/exoplayer2/audio/AudioSink;->flush()V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 39
    .line 40
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->discardData()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/4 p2, 0x0

    .line 45
    iput-object p2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 46
    .line 47
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalInternalErrorIfNeeded(Lcom/apple/android/music/renderer/javanative/SVError;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public onReset()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    :try_start_0
    invoke-super {p0}, Lcom/google/android/exoplayer2/BaseRenderer;->onReset()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/google/android/exoplayer2/audio/AudioSink;->reset()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 15
    .line 16
    invoke-interface {p0}, Lcom/google/android/exoplayer2/audio/AudioSink;->reset()V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public onStarted()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalPendingInternalError()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamReceivedEOS:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamChanged:Z

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->start()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 29
    .line 30
    invoke-interface {v1}, Lcom/google/android/exoplayer2/audio/AudioSink;->play()V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalInternalErrorIfNeeded(Lcom/apple/android/music/renderer/javanative/SVError;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onStopped()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalPendingInternalError()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->pause()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 14
    .line 15
    invoke-interface {v1}, Lcom/google/android/exoplayer2/audio/AudioSink;->pause()V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalInternalErrorIfNeeded(Lcom/apple/android/music/renderer/javanative/SVError;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onStreamChanged([Lcom/google/android/exoplayer2/Format;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    array-length p1, p1

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->notifyStreamChanged()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrame:Z

    .line 10
    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBuffer:Z

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalPendingInternalError()V

    .line 14
    .line 15
    .line 16
    iget p2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->underrunCounter:I

    .line 17
    .line 18
    if-lez p2, :cond_1

    .line 19
    .line 20
    new-instance p2, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string p3, "Underrun count: "

    .line 23
    .line 24
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget p3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->underrunCounter:I

    .line 28
    .line 29
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p3, " format: "

    .line 33
    .line 34
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget-object p3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 38
    .line 39
    if-nez p3, :cond_0

    .line 40
    .line 41
    const-string p3, "null"

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {p3}, Lcom/google/android/exoplayer2/Format;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    :goto_0
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    new-instance p3, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2$SVAudioRendererException;

    .line 56
    .line 57
    invoke-direct {p3, p2}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2$SVAudioRendererException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p3}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    iput p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->underrunCounter:I

    .line 64
    .line 65
    :cond_1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 66
    .line 67
    iput-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamReceivedEOS:Z

    .line 68
    .line 69
    iput-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->outputStreamChanged:Z

    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    iput-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 73
    .line 74
    iput-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 75
    .line 76
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 77
    .line 78
    iput-object p1, p0, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 79
    .line 80
    return-void
.end method

.method public onUnderrun(IJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 5
    .line 6
    const/4 p2, 0x1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iput-boolean p2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigureOutputBuffers:Z

    .line 13
    .line 14
    :cond_0
    iget p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->underrunCounter:I

    .line 15
    .line 16
    add-int/2addr p1, p2

    .line 17
    iput p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->underrunCounter:I

    .line 18
    .line 19
    return-void
.end method

.method public render(JJ)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "render() id: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, " positionMs: "

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-wide/16 v2, 0x3e8

    .line 19
    .line 20
    div-long/2addr p1, v2

    .line 21
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p1, " elapsedRealtimeMs: "

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    div-long/2addr p3, v2

    .line 30
    invoke-virtual {v0, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-wide p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrameStartTimestampMs:J

    .line 41
    .line 42
    const-wide p3, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    cmp-long p1, p1, p3

    .line 48
    .line 49
    if-nez p1, :cond_0

    .line 50
    .line 51
    iget-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrame:Z

    .line 52
    .line 53
    if-nez p1, :cond_0

    .line 54
    .line 55
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 56
    .line 57
    .line 58
    move-result-wide p1

    .line 59
    iput-wide p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrameStartTimestampMs:J

    .line 60
    .line 61
    :cond_0
    iget-wide p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBufferStartTimestampMs:J

    .line 62
    .line 63
    cmp-long p1, p1, p3

    .line 64
    .line 65
    if-nez p1, :cond_1

    .line 66
    .line 67
    iget-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBuffer:Z

    .line 68
    .line 69
    if-nez p1, :cond_1

    .line 70
    .line 71
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 72
    .line 73
    .line 74
    move-result-wide p1

    .line 75
    iput-wide p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBufferStartTimestampMs:J

    .line 76
    .line 77
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 78
    .line 79
    const/4 p2, 0x2

    .line 80
    const/4 p3, 0x1

    .line 81
    if-nez p1, :cond_6

    .line 82
    .line 83
    new-instance p1, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget p4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioRendererId:I

    .line 89
    .line 90
    const-string v0, " read from sample source until we get a audioStream format"

    .line 91
    .line 92
    invoke-static {p4, v0, p1}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->flagsOnlyBuffer:Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->clear()V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 105
    .line 106
    iget-object p4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->flagsOnlyBuffer:Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 107
    .line 108
    invoke-virtual {p0, p1, p4, p3}, Lcom/google/android/exoplayer2/BaseRenderer;->readSource(Lcom/google/android/exoplayer2/FormatHolder;Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;Z)I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    const/4 p4, -0x5

    .line 113
    if-ne p1, p4, :cond_4

    .line 114
    .line 115
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->formatHolder:Lcom/google/android/exoplayer2/FormatHolder;

    .line 116
    .line 117
    iget-object p1, p1, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 118
    .line 119
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    invoke-static {p1}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->updateAudioSpecificInfo(Lcom/google/android/exoplayer2/Format;)V

    .line 126
    .line 127
    .line 128
    iget-object p4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 129
    .line 130
    if-eqz p4, :cond_2

    .line 131
    .line 132
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->initializeAudioCodec(Lcom/google/android/exoplayer2/Format;)V

    .line 133
    .line 134
    .line 135
    :cond_2
    iget-object p4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 136
    .line 137
    if-eqz p4, :cond_3

    .line 138
    .line 139
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->initializeAudioSink(Lcom/google/android/exoplayer2/Format;)V

    .line 140
    .line 141
    .line 142
    iget-object p4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getAudioSessionId()I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    invoke-interface {p4, v0}, Lcom/google/android/exoplayer2/audio/AudioSink;->setAudioSessionId(I)V

    .line 149
    .line 150
    .line 151
    :cond_3
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->setAudioFormat(Lcom/google/android/exoplayer2/Format;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/BaseRenderer;->getState()I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-ne p1, p2, :cond_6

    .line 159
    .line 160
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 161
    .line 162
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->start()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    iget-object p4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 167
    .line 168
    invoke-interface {p4}, Lcom/google/android/exoplayer2/audio/AudioSink;->play()V

    .line 169
    .line 170
    .line 171
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalInternalErrorIfNeeded(Lcom/apple/android/music/renderer/javanative/SVError;)V

    .line 172
    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_4
    const/4 p2, -0x4

    .line 176
    if-ne p1, p2, :cond_5

    .line 177
    .line 178
    const-string p1, "render() RESULT_BUFFER_READ"

    .line 179
    .line 180
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->LOGD(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->flagsOnlyBuffer:Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 184
    .line 185
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/decoder/Buffer;->isEndOfStream()Z

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    invoke-static {p1}, Lcom/google/android/exoplayer2/util/Assertions;->checkState(Z)V

    .line 190
    .line 191
    .line 192
    iput-boolean p3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputStreamReceivedEOS:Z

    .line 193
    .line 194
    return-void

    .line 195
    :cond_5
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :cond_6
    :goto_0
    iget-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 200
    .line 201
    const/4 p4, 0x0

    .line 202
    if-eqz p1, :cond_a

    .line 203
    .line 204
    iget-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigureOutputBuffers:Z

    .line 205
    .line 206
    if-eqz p1, :cond_a

    .line 207
    .line 208
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 209
    .line 210
    invoke-interface {p1}, Lcom/google/android/exoplayer2/audio/AudioSink;->hasPendingData()Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-nez p1, :cond_a

    .line 215
    .line 216
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 220
    .line 221
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->state()I

    .line 222
    .line 223
    .line 224
    move-result p1

    .line 225
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 226
    .line 227
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->stop()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 228
    .line 229
    .line 230
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 231
    .line 232
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->clearOutputBuffers()V

    .line 233
    .line 234
    .line 235
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 236
    .line 237
    invoke-interface {v0}, Lcom/google/android/exoplayer2/audio/AudioSink;->reset()V

    .line 238
    .line 239
    .line 240
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 241
    .line 242
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->initializeAudioCodec(Lcom/google/android/exoplayer2/Format;)V

    .line 243
    .line 244
    .line 245
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->requiresOutputBuffers()Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-eqz v0, :cond_7

    .line 250
    .line 251
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 252
    .line 253
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->createOutputBuffers(Lcom/google/android/exoplayer2/Format;)[Ljava/nio/ByteBuffer;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->registerOutputBuffers([Ljava/nio/ByteBuffer;)V

    .line 258
    .line 259
    .line 260
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBuffers:Ljava/util/ArrayList;

    .line 261
    .line 262
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 263
    .line 264
    .line 265
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->decoderOutputBuffers:Ljava/util/ArrayList;

    .line 266
    .line 267
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 272
    .line 273
    .line 274
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 275
    .line 276
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->initializeAudioSink(Lcom/google/android/exoplayer2/Format;)V

    .line 277
    .line 278
    .line 279
    if-ne p1, p2, :cond_8

    .line 280
    .line 281
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioCodec:Lcom/apple/android/music/playback/renderer/SVAudioCodec;

    .line 282
    .line 283
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/SVAudioCodec;->start()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalInternalErrorIfNeeded(Lcom/apple/android/music/renderer/javanative/SVError;)V

    .line 288
    .line 289
    .line 290
    iget-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 291
    .line 292
    invoke-interface {p1}, Lcom/google/android/exoplayer2/audio/AudioSink;->play()V

    .line 293
    .line 294
    .line 295
    :cond_8
    iput-boolean p4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigurationInProgress:Z

    .line 296
    .line 297
    iput-boolean p4, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->reconfigureOutputBuffers:Z

    .line 298
    .line 299
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getPositionUs()J

    .line 303
    .line 304
    .line 305
    iget-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->renderedFirstFrame:Z

    .line 306
    .line 307
    if-eqz p1, :cond_9

    .line 308
    .line 309
    iget-boolean p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->filledFirstBuffer:Z

    .line 310
    .line 311
    if-eqz p1, :cond_9

    .line 312
    .line 313
    goto :goto_1

    .line 314
    :cond_9
    move p3, p4

    .line 315
    :goto_1
    move p4, p3

    .line 316
    :cond_a
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->consumeDecoderOutputBuffers()Z

    .line 317
    .line 318
    .line 319
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->consumeFromInputStream()V

    .line 320
    .line 321
    .line 322
    if-eqz p4, :cond_b

    .line 323
    .line 324
    new-instance p1, Ljava/lang/Exception;

    .line 325
    .line 326
    new-instance p2, Ljava/lang/StringBuilder;

    .line 327
    .line 328
    const-string p3, "Reconfigure from format: "

    .line 329
    .line 330
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    iget-object p3, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->oldInputFormat:Lcom/google/android/exoplayer2/Format;

    .line 334
    .line 335
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    const-string p3, " to format: "

    .line 339
    .line 340
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->inputFormat:Lcom/google/android/exoplayer2/Format;

    .line 344
    .line 345
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object p0

    .line 352
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    invoke-static {p1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 356
    .line 357
    .line 358
    :cond_b
    return-void
.end method

.method public resetEventDispatcher(Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;-><init>(Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->eventDispatcher:Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 7
    .line 8
    return-void
.end method

.method public setPlaybackParameters(Lcom/google/android/exoplayer2/PlaybackParameters;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->audioSink:Lcom/google/android/exoplayer2/audio/AudioSink;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/android/exoplayer2/audio/AudioSink;->setPlaybackParameters(Lcom/google/android/exoplayer2/PlaybackParameters;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setVocalAttenuationStateProvider(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->Companion:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;->isDeviceSupported()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->resamplingAudioProcessor:Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;->setVocalAttenuationStateProvider(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->vocalsAudioProcessor:Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->setVocalAttenuationStateProvider(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public supportsFormat(Lcom/google/android/exoplayer2/Format;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->signalPendingInternalError()V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/android/exoplayer2/util/MimeTypes;->isAudio(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-string v1, "audio/mp4a-latm"

    .line 14
    .line 15
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const-string v2, "audio/alac"

    .line 22
    .line 23
    iget-object p1, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 v2, 0x0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    :cond_0
    const/4 p1, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move p1, v2

    .line 39
    :goto_0
    invoke-static {p1, v2, v2}, Lcom/google/android/exoplayer2/RendererCapabilities;->create(III)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->tag()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Ljava/lang/Integer;->toBinaryString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    return v0
.end method

.method public updatePlaybackPosition(J)V
    .locals 0

    .line 1
    return-void
.end method
