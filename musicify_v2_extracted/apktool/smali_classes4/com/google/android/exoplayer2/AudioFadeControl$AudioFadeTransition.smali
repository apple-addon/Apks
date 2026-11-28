.class public Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/exoplayer2/AudioFadeControl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AudioFadeTransition"
.end annotation


# instance fields
.field private coefficient:D

.field private durationUs:J

.field private effectType:Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

.field private startUs:J


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    sget-object v1, Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;->NONE:Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    const-wide/32 v2, 0xb71b00

    const-wide/16 v4, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;JD)V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;)V
    .locals 3

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->effectType:Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    const-wide/32 v0, 0xb71b00

    .line 8
    iput-wide v0, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->durationUs:J

    .line 9
    sget-object v0, Lcom/google/android/exoplayer2/AudioFadeControl$1;->$SwitchMap$com$google$android$exoplayer2$AudioFadeControl$FadeEffectType:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x1

    const-wide/high16 v1, 0x4024000000000000L    # 10.0

    if-eq p1, v0, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    const-wide/16 v0, 0x0

    .line 10
    iput-wide v0, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->coefficient:D

    return-void

    .line 11
    :cond_0
    iput-wide v1, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->coefficient:D

    return-void

    :cond_1
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 12
    iput-wide v0, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->coefficient:D

    return-void

    .line 13
    :cond_2
    iput-wide v1, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->coefficient:D

    return-void
.end method

.method public constructor <init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;JD)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->effectType:Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 4
    iput-wide p2, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->durationUs:J

    .line 5
    iput-wide p4, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->coefficient:D

    return-void
.end method

.method public constructor <init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;JJ)V
    .locals 0

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    iput-object p1, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->effectType:Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 16
    iput-wide p2, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->startUs:J

    .line 17
    iput-wide p4, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->durationUs:J

    .line 18
    sget-object p2, Lcom/google/android/exoplayer2/AudioFadeControl$1;->$SwitchMap$com$google$android$exoplayer2$AudioFadeControl$FadeEffectType:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    const/4 p2, 0x1

    const-wide/high16 p3, 0x4024000000000000L    # 10.0

    if-eq p1, p2, :cond_2

    const/4 p2, 0x2

    if-eq p1, p2, :cond_1

    const/4 p2, 0x3

    if-eq p1, p2, :cond_0

    const-wide/16 p1, 0x0

    .line 19
    iput-wide p1, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->coefficient:D

    return-void

    .line 20
    :cond_0
    iput-wide p3, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->coefficient:D

    return-void

    :cond_1
    const-wide/high16 p1, 0x4000000000000000L    # 2.0

    .line 21
    iput-wide p1, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->coefficient:D

    return-void

    .line 22
    :cond_2
    iput-wide p3, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->coefficient:D

    return-void
.end method


# virtual methods
.method public getCoefficient()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->coefficient:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDurationUs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->durationUs:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getEffectType()Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->effectType:Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStartUs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->startUs:J

    .line 2
    .line 3
    return-wide v0
.end method
