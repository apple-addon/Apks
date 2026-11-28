.class public Lcom/apple/android/music/playback/renderer/equalizer/CustomEqualizerPreset;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPreset;


# instance fields
.field private frequencyBands:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;",
            ">;"
        }
    .end annotation
.end field

.field private final name:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/renderer/equalizer/CustomEqualizerPreset;->name:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/renderer/equalizer/CustomEqualizerPreset;->frequencyBands:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getFrequencyBands()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/CustomEqualizerPreset;->frequencyBands:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIdx()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/CustomEqualizerPreset;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
