.class public final Lcom/apple/android/music/playback/util/PlaybackUtil;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static isFileUri(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    const-string v0, "file"

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method public static isReadableFile(Landroid/net/Uri;)Z
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_1
    return v1
.end method

.method public static isValidAssetFlavor(Ljava/lang/String;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_4

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    sget-object v1, Lcom/apple/android/music/playback/model/MediaAssetFlavorType;->AUDIO_FLAVORS_SORTED:[Ljava/lang/String;

    .line 12
    .line 13
    array-length v2, v1

    .line 14
    move v3, v0

    .line 15
    :goto_0
    const/4 v4, 0x1

    .line 16
    if-ge v3, v2, :cond_2

    .line 17
    .line 18
    aget-object v5, v1, v3

    .line 19
    .line 20
    invoke-virtual {p0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_1

    .line 25
    .line 26
    return v4

    .line 27
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    sget-object v1, Lcom/apple/android/music/playback/model/MediaAssetFlavorType;->VIDEO_FLAVORS_SORTED:[Ljava/lang/String;

    .line 31
    .line 32
    array-length v2, v1

    .line 33
    move v3, v0

    .line 34
    :goto_1
    if-ge v3, v2, :cond_4

    .line 35
    .line 36
    aget-object v5, v1, v3

    .line 37
    .line 38
    invoke-virtual {p0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_3

    .line 43
    .line 44
    return v4

    .line 45
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_4
    :goto_2
    return v0
.end method

.method public static mediaContainerTypeString(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_4

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p0, v0, :cond_2

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x6

    .line 14
    if-eq p0, v0, :cond_0

    .line 15
    .line 16
    const-string p0, "unknown"

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    const-string p0, "AutoPlay"

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_1
    const-string p0, "artist"

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_2
    const-string p0, "radioStation"

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_3
    const-string p0, "playlist"

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_4
    const-string p0, "album"

    .line 32
    .line 33
    return-object p0
.end method

.method public static mediaItemTypeString(I)Ljava/lang/String;
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const-string p0, "unknown"

    .line 5
    .line 6
    return-object p0

    .line 7
    :pswitch_0
    const-string p0, "trailer"

    .line 8
    .line 9
    return-object p0

    .line 10
    :pswitch_1
    const-string p0, "uploadedVideo"

    .line 11
    .line 12
    return-object p0

    .line 13
    :pswitch_2
    const-string p0, "uploadedAudio"

    .line 14
    .line 15
    return-object p0

    .line 16
    :pswitch_3
    const-string p0, "tvEpisode"

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_4
    const-string p0, "movie"

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_5
    const-string p0, "musicVideo"

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_6
    const-string p0, "song"

    .line 26
    .line 27
    return-object p0

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
