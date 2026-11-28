.class public Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AudioFormatDescription"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AudioFormatDescription"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native format()J
.end method

.method public native format(J)V
.end method

.method public native framesPerPacket()J
.end method

.method public native framesPerPacket(J)V
.end method

.method public native numberOfChannels()J
.end method

.method public native numberOfChannels(J)V
.end method

.method public native sampleRate()J
.end method

.method public native sampleRate(J)V
.end method
