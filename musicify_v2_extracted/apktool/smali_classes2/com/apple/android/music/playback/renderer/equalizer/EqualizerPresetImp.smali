.class public Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPresetImp;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPreset;


# instance fields
.field private idx:I

.field private name:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPresetImp;->idx:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPresetImp;->name:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getIdx()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPresetImp;->idx:I

    .line 2
    .line 3
    return p0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPresetImp;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
