.class public Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/renderer/equalizer/EqualizerConfig;


# static fields
.field private static final TAG:Ljava/lang/String; = "DefaultEqualizerConfig"

.field private static final configFileName:Ljava/lang/String; = "eq_config"

.field private static instance:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;


# instance fields
.field private currentPresetIdx:I

.field private customConfig:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;",
            ">;"
        }
    .end annotation
.end field

.field private sharePreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->sharePreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCurrentEQPresetIdx()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->currentPresetIdx:I

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->initCustomConfig()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static getInstance()Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;
    .locals 2

    .line 1
    const-class v0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->instance:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->instance:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget-object v1, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->instance:Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v1
.end method

.method private initCustomConfig()V
    .locals 5

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Llb/a;->a()LCk/b0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v1, v1, LCk/b0;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "eq_config"

    .line 20
    .line 21
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    :try_start_0
    new-instance v2, Ljava/io/ObjectInputStream;

    .line 32
    .line 33
    new-instance v3, Ljava/io/FileInputStream;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 36
    .line 37
    .line 38
    invoke-direct {v2, v3}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 39
    .line 40
    .line 41
    :try_start_1
    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->readInt()I

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->readInt()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-lez v0, :cond_0

    .line 49
    .line 50
    new-instance v1, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->customConfig:Ljava/util/List;

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    :goto_0
    if-ge v1, v0, :cond_0

    .line 59
    .line 60
    iget-object v3, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->customConfig:Ljava/util/List;

    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;

    .line 67
    .line 68
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    .line 70
    .line 71
    add-int/lit8 v1, v1, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catchall_0
    move-exception p0

    .line 75
    move-object v1, v2

    .line 76
    goto :goto_1

    .line 77
    :catch_0
    move-object v1, v2

    .line 78
    goto :goto_2

    .line 79
    :catch_1
    move-object v1, v2

    .line 80
    goto :goto_4

    .line 81
    :cond_0
    :try_start_2
    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_5

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :catchall_1
    move-exception p0

    .line 86
    :goto_1
    if-eqz v1, :cond_1

    .line 87
    .line 88
    :try_start_3
    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 89
    .line 90
    .line 91
    :catch_2
    :cond_1
    throw p0

    .line 92
    :catch_3
    :goto_2
    if-eqz v1, :cond_2

    .line 93
    .line 94
    :goto_3
    :try_start_4
    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_5

    .line 95
    .line 96
    .line 97
    goto :goto_5

    .line 98
    :catch_4
    :goto_4
    if-eqz v1, :cond_2

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :catch_5
    :cond_2
    :goto_5
    return-void
.end method


# virtual methods
.method public getBassBoost()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->sharePreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getEQBassBoost()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCurrentPresetIdx()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->currentPresetIdx:I

    .line 2
    .line 3
    return p0
.end method

.method public getCustomConfig()Ljava/util/List;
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
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->customConfig:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSelectedFrequencyConfigsIdx()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->customConfig:Ljava/util/List;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->currentPresetIdx:I

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    add-int/lit8 p0, p0, 0x1

    .line 8
    .line 9
    :cond_0
    return p0
.end method

.method public getSurroundSound()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->sharePreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getEQSurroundSound()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isCustomConfig()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->currentPresetIdx:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public isEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->sharePreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isEQEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public saveCustomConfig()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/ObjectOutputStream;

    .line 3
    .line 4
    new-instance v2, Ljava/io/FileOutputStream;

    .line 5
    .line 6
    new-instance v3, Ljava/io/File;

    .line 7
    .line 8
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    invoke-virtual {v4}, Llb/a;->a()LCk/b0;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    iget-object v4, v4, LCk/b0;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v4, Landroid/content/Context;

    .line 19
    .line 20
    invoke-virtual {v4}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const-string v5, "eq_config"

    .line 25
    .line 26
    invoke-direct {v3, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {v2, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {v1, v2}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    :try_start_1
    invoke-virtual {v1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->customConfig:Ljava/util/List;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    move-object v0, v1

    .line 50
    goto :goto_2

    .line 51
    :catch_0
    move-object v0, v1

    .line 52
    goto :goto_3

    .line 53
    :cond_0
    const/4 v0, 0x0

    .line 54
    :goto_0
    invoke-virtual {v1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 55
    .line 56
    .line 57
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->customConfig:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    :try_start_2
    invoke-virtual {v1}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :catchall_1
    move-exception p0

    .line 84
    :goto_2
    if-eqz v0, :cond_2

    .line 85
    .line 86
    :try_start_3
    invoke-virtual {v0}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 87
    .line 88
    .line 89
    :catch_1
    :cond_2
    throw p0

    .line 90
    :catch_2
    :goto_3
    if-eqz v0, :cond_3

    .line 91
    .line 92
    :try_start_4
    invoke-virtual {v0}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 93
    .line 94
    .line 95
    :catch_3
    :cond_3
    return-void
.end method

.method public setBassBoost(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->sharePreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setEQBassBoost(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCurrentPresetIdx(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->currentPresetIdx:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->sharePreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setEQCurrentPresetIdx(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setCustomConfig(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->customConfig:Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->saveCustomConfig()V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->setCurrentPresetIdx(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setEQEnabled(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->sharePreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setEQEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setFrequencyBandLevel(Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;I)V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->customConfig:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;

    .line 20
    .line 21
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->getIdx()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->getIdx()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-ne v1, v2, :cond_0

    .line 30
    .line 31
    invoke-interface {v0, p2}, Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;->setLevel(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public setPreset(Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPreset;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/playback/renderer/equalizer/CustomEqualizerPreset;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/playback/renderer/equalizer/CustomEqualizerPreset;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/renderer/equalizer/CustomEqualizerPreset;->getFrequencyBands()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->setCustomConfig(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPreset;->getIdx()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->setCurrentPresetIdx(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public setSurroundSound(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/DefaultEqualizerConfig;->sharePreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setEQSurroundSound(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
