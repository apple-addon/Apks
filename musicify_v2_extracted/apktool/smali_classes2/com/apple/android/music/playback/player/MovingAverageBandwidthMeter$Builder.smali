.class public final Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0002\u0010\u0008\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0007J\u0016\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u00020\u00002\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u000cJ\u0006\u0010\u0015\u001a\u00020\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u000cX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;",
        "",
        "<init>",
        "()V",
        "initialBitrateEstimates",
        "",
        "",
        "",
        "slidingWindowMaxWeight",
        "clock",
        "Lcom/google/android/exoplayer2/util/Clock;",
        "resetOnNetworkTypeChange",
        "",
        "setSlidingWindowMaxWeight",
        "setInitialBitrateEstimate",
        "initialBitrateEstimate",
        "networkType",
        "countryCode",
        "",
        "setClock",
        "setResetOnNetworkTypeChange",
        "build",
        "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;",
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
.field public static final Companion:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;


# instance fields
.field private clock:Lcom/google/android/exoplayer2/util/Clock;

.field private initialBitrateEstimates:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private resetOnNetworkTypeChange:Z

.field private slidingWindowMaxWeight:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->Companion:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->Companion:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;

    .line 5
    .line 6
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Llb/a;->a()LCk/b0;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v1, v1, LCk/b0;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {v1}, Lcom/google/android/exoplayer2/util/Util;->getCountryCode(Landroid/content/Context;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "getCountryCode(...)"

    .line 23
    .line 24
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;->getInitialBitrateEstimatesForCountry(Ljava/lang/String;)Ljava/util/Map;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->initialBitrateEstimates:Ljava/util/Map;

    .line 32
    .line 33
    const/16 v0, 0x1388

    .line 34
    .line 35
    iput v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->slidingWindowMaxWeight:I

    .line 36
    .line 37
    sget-object v0, Lcom/google/android/exoplayer2/util/Clock;->DEFAULT:Lcom/google/android/exoplayer2/util/Clock;

    .line 38
    .line 39
    iput-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->clock:Lcom/google/android/exoplayer2/util/Clock;

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->resetOnNetworkTypeChange:Z

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->initialBitrateEstimates:Ljava/util/Map;

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->slidingWindowMaxWeight:I

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->clock:Lcom/google/android/exoplayer2/util/Clock;

    .line 8
    .line 9
    iget-boolean v4, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->resetOnNetworkTypeChange:Z

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;-><init>(Ljava/util/Map;ILcom/google/android/exoplayer2/util/Clock;ZLkotlin/jvm/internal/g;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final setClock(Lcom/google/android/exoplayer2/util/Clock;)Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;
    .locals 1

    .line 1
    const-string v0, "clock"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->clock:Lcom/google/android/exoplayer2/util/Clock;

    .line 7
    .line 8
    return-object p0
.end method

.method public final setInitialBitrateEstimate(IJ)Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->initialBitrateEstimates:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p0
.end method

.method public final setInitialBitrateEstimate(J)Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->initialBitrateEstimates:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    .line 2
    invoke-virtual {p0, v1, p1, p2}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->setInitialBitrateEstimate(IJ)Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public final setInitialBitrateEstimate(Ljava/lang/String;)Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;
    .locals 2

    .line 4
    sget-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->Companion:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;

    if-eqz p1, :cond_0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "toUpperCase(...)"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const-string p1, ""

    :goto_0
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;->getInitialBitrateEstimatesForCountry(Ljava/lang/String;)Ljava/util/Map;

    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->initialBitrateEstimates:Ljava/util/Map;

    return-object p0
.end method

.method public final setResetOnNetworkTypeChange(Z)Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->resetOnNetworkTypeChange:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final setSlidingWindowMaxWeight(I)Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;->slidingWindowMaxWeight:I

    .line 2
    .line 3
    return-object p0
.end method
