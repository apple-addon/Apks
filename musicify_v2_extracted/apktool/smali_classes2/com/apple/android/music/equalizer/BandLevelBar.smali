.class public Lcom/apple/android/music/equalizer/BandLevelBar;
.super LM8/a;
.source "MusicApp"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/equalizer/BandLevelBar$a;
    }
.end annotation


# instance fields
.field public b:Lcom/apple/android/music/equalizer/BandLevelBar$a;

.field public c:Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/equalizer/BandLevelBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/equalizer/BandLevelBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, LM8/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    invoke-virtual {p0, p0}, LM8/a;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    return-void
.end method


# virtual methods
.method public final onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/equalizer/BandLevelBar;->b:Lcom/apple/android/music/equalizer/BandLevelBar$a;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/equalizer/BandLevelBar;->c:Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;

    .line 6
    .line 7
    int-to-float p2, p2

    .line 8
    const/high16 v1, 0x42c80000    # 100.0f

    .line 9
    .line 10
    div-float/2addr p2, v1

    .line 11
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->getMaxLevel()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, Lcom/apple/android/music/equalizer/BandLevelBar;->c:Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;

    .line 16
    .line 17
    invoke-interface {v2}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->getMinLevel()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    sub-int/2addr v1, v2

    .line 22
    int-to-float v1, v1

    .line 23
    mul-float/2addr p2, v1

    .line 24
    iget-object p0, p0, Lcom/apple/android/music/equalizer/BandLevelBar;->c:Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;

    .line 25
    .line 26
    invoke-interface {p0}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->getMinLevel()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    int-to-float p0, p0

    .line 31
    add-float/2addr p2, p0

    .line 32
    float-to-int p0, p2

    .line 33
    invoke-interface {p1, v0, p0, p3}, Lcom/apple/android/music/equalizer/BandLevelBar$a;->E0(Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;IZ)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/equalizer/BandLevelBar;->b:Lcom/apple/android/music/equalizer/BandLevelBar$a;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/equalizer/BandLevelBar$a;->y0()V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    throw p0
.end method

.method public final onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/equalizer/BandLevelBar;->b:Lcom/apple/android/music/equalizer/BandLevelBar$a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/equalizer/BandLevelBar$a;->d()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setBand(Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/equalizer/BandLevelBar;->c:Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->getLevel()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->getMinLevel()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sub-int/2addr v0, v1

    .line 14
    int-to-float v0, v0

    .line 15
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->getMaxLevel()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->getMinLevel()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    sub-int/2addr v1, p1

    .line 24
    int-to-float p1, v1

    .line 25
    div-float/2addr v0, p1

    .line 26
    const/high16 p1, 0x42c80000    # 100.0f

    .line 27
    .line 28
    mul-float/2addr v0, p1

    .line 29
    float-to-int p1, v0

    .line 30
    invoke-virtual {p0, p1}, LM8/a;->setProgress(I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public setBandLevelListener(Lcom/apple/android/music/equalizer/BandLevelBar$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/equalizer/BandLevelBar;->b:Lcom/apple/android/music/equalizer/BandLevelBar$a;

    .line 2
    .line 3
    return-void
.end method
