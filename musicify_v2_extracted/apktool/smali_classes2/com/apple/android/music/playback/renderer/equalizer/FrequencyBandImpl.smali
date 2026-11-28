.class public Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;
.implements Ljava/io/Externalizable;


# static fields
.field public static final VERSION_CODE:I = 0x1


# instance fields
.field private freq:I

.field private idx:I

.field private level:I

.field private maxLevel:I

.field private minLevel:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(IIIII)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->idx:I

    .line 4
    iput p2, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->freq:I

    .line 5
    iput p3, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->level:I

    .line 6
    iput p4, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->minLevel:I

    .line 7
    iput p5, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->maxLevel:I

    return-void
.end method


# virtual methods
.method public getFrequency()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->freq:I

    .line 2
    .line 3
    return p0
.end method

.method public getIdx()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->idx:I

    .line 2
    .line 3
    return p0
.end method

.method public getLevel()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->level:I

    .line 2
    .line 3
    return p0
.end method

.method public getMaxLevel()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->maxLevel:I

    .line 2
    .line 3
    return p0
.end method

.method public getMinLevel()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->minLevel:I

    .line 2
    .line 3
    return p0
.end method

.method public readExternal(Ljava/io/ObjectInput;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->idx:I

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->freq:I

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->level:I

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->minLevel:I

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->maxLevel:I

    .line 30
    .line 31
    return-void
.end method

.method public setLevel(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->level:I

    .line 2
    .line 3
    return-void
.end method

.method public writeExternal(Ljava/io/ObjectOutput;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->idx:I

    .line 2
    .line 3
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->freq:I

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->level:I

    .line 12
    .line 13
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->minLevel:I

    .line 17
    .line 18
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBandImpl;->maxLevel:I

    .line 22
    .line 23
    invoke-interface {p1, p0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
