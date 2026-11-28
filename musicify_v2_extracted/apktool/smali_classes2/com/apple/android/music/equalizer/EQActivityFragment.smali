.class public Lcom/apple/android/music/equalizer/EQActivityFragment;
.super Lcom/apple/android/music/common/fragment/a;
.source "MusicApp"

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;
.implements Lcom/apple/android/music/equalizer/BandLevelBar$a;
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# instance fields
.field public a:Landroid/widget/SeekBar;

.field public b:Landroid/widget/SeekBar;

.field public c:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final E0(Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;IZ)V
    .locals 0

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->c:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->setFrequencyBandLevel(Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->getIdx()I

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    throw p0
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->c:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->getCurrentPresetIdx()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, -0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->c:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->getCustomConfig()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->setCustomConfig(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    throw p0
.end method

.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    throw p0

    .line 5
    :cond_0
    throw p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/apple/android/music/equalizer/EQActivity;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    .line 10
    .line 11
    .line 12
    const v0, 0x7f0f0002

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, v0, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 16
    .line 17
    .line 18
    const p2, 0x7f0a036a

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const p2, 0x7f0a0369

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Landroid/widget/Switch;

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->c:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->isEnabled()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    invoke-virtual {p1, p0}, Landroid/widget/Switch;->setChecked(Z)V

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d0240

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->getInstance()Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iput-object p2, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->c:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 14
    .line 15
    const p2, 0x7f0a036b

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Lcom/apple/android/music/equalizer/EQView;

    .line 23
    .line 24
    const p2, 0x7f0a014c

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Landroid/widget/SeekBar;

    .line 32
    .line 33
    iput-object p2, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->a:Landroid/widget/SeekBar;

    .line 34
    .line 35
    const p2, 0x7f0a0a7e

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Landroid/widget/SeekBar;

    .line 43
    .line 44
    iput-object p2, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->b:Landroid/widget/SeekBar;

    .line 45
    .line 46
    iget-object p2, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->a:Landroid/widget/SeekBar;

    .line 47
    .line 48
    invoke-virtual {p2, p0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->b:Landroid/widget/SeekBar;

    .line 52
    .line 53
    invoke-virtual {p2, p0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 54
    .line 55
    .line 56
    const p0, 0x7f0a08de

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Landroid/widget/Spinner;

    .line 64
    .line 65
    const/4 p0, 0x0

    .line 66
    throw p0
.end method

.method public final onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
.end method

.method public final onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->a:Landroid/widget/SeekBar;

    .line 2
    .line 3
    if-eq p1, p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    throw p0
.end method

.method public final onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->a:Landroid/widget/SeekBar;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->c:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    mul-int/lit8 p1, p1, 0xa

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->setBassBoost(I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->b:Landroid/widget/SeekBar;

    .line 18
    .line 19
    if-ne p1, v0, :cond_1

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->c:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    mul-int/lit8 p1, p1, 0xa

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->setSurroundSound(I)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public final y0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->c:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->getCurrentPresetIdx()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, -0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/equalizer/EQActivityFragment;->c:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->getCustomConfig()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->setCustomConfig(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    throw v3

    .line 24
    :cond_0
    throw v3
.end method
