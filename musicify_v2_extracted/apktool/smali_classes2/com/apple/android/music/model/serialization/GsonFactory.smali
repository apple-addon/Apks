.class public Lcom/apple/android/music/model/serialization/GsonFactory;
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

.method public static createGson()Lcom/google/gson/Gson;
    .locals 4

    .line 1
    const-class v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    const-string v1, "kind"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->of(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/apple/android/music/model/RadioStation;

    .line 10
    .line 11
    const-string v2, "radioStation"

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-class v2, Lcom/apple/android/music/model/Album;

    .line 18
    .line 19
    const-string v3, "album"

    .line 20
    .line 21
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-class v2, Lcom/apple/android/music/model/Playlist;

    .line 26
    .line 27
    const-string v3, "playlist"

    .line 28
    .line 29
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-class v2, Lcom/apple/android/music/model/MusicVideo;

    .line 34
    .line 35
    const-string v3, "musicVideo"

    .line 36
    .line 37
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const-class v2, Lcom/apple/android/music/model/Song;

    .line 42
    .line 43
    const-string v3, "song"

    .line 44
    .line 45
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-class v2, Lcom/apple/android/music/model/Curator;

    .line 50
    .line 51
    const-string v3, "brand"

    .line 52
    .line 53
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-class v2, Lcom/apple/android/music/model/Editor;

    .line 58
    .line 59
    const-string v3, "iTunesBrand"

    .line 60
    .line 61
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const-class v2, Lcom/apple/android/music/model/Artist;

    .line 66
    .line 67
    const-string v3, "artist"

    .line 68
    .line 69
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    const-class v2, Lcom/apple/android/music/model/Activity;

    .line 74
    .line 75
    const-string v3, "activity"

    .line 76
    .line 77
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-class v2, Lcom/apple/android/music/model/UploadedSong;

    .line 82
    .line 83
    const-string v3, "uploadedAudio"

    .line 84
    .line 85
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    const-class v2, Lcom/apple/android/music/model/UploadedVideo;

    .line 90
    .line 91
    const-string v3, "uploadedVideo"

    .line 92
    .line 93
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const-class v2, Lcom/apple/android/music/model/Movie;

    .line 98
    .line 99
    const-string v3, "movie"

    .line 100
    .line 101
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-class v2, Lcom/apple/android/music/model/TvSeason;

    .line 106
    .line 107
    const-string v3, "tvSeason"

    .line 108
    .line 109
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    const-class v2, Lcom/apple/android/music/model/TvEpisode;

    .line 114
    .line 115
    const-string v3, "tvEpisode"

    .line 116
    .line 117
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const-class v2, Lcom/apple/android/music/model/Show;

    .line 122
    .line 123
    const-string v3, "showBrand"

    .line 124
    .line 125
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    const-class v2, Lcom/apple/android/music/model/Work;

    .line 130
    .line 131
    const-string v3, "work"

    .line 132
    .line 133
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const-class v2, Lcom/apple/android/music/model/SocialProfile;

    .line 138
    .line 139
    const-string v3, "socialProfile"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 142
    .line 143
    .line 144
    new-instance v1, Lcom/google/gson/GsonBuilder;

    .line 145
    .line 146
    invoke-direct {v1}, Lcom/google/gson/GsonBuilder;-><init>()V

    .line 147
    .line 148
    .line 149
    const/16 v2, 0x8

    .line 150
    .line 151
    filled-new-array {v2}, [I

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v1, v2}, Lcom/google/gson/GsonBuilder;->excludeFieldsWithModifiers([I)Lcom/google/gson/GsonBuilder;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v1, v0}, Lcom/google/gson/GsonBuilder;->registerTypeAdapterFactory(Lcom/google/gson/TypeAdapterFactory;)Lcom/google/gson/GsonBuilder;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    return-object v0
.end method

.method public static createLockupGson()Lcom/google/gson/Gson;
    .locals 4

    .line 1
    const-class v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    const-string v1, "kind"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->of(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/apple/android/music/model/RadioStation;

    .line 10
    .line 11
    const-string v2, "radioStation"

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-class v2, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 18
    .line 19
    const-string v3, "album"

    .line 20
    .line 21
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-class v2, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 26
    .line 27
    const-string v3, "playlist"

    .line 28
    .line 29
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-class v2, Lcom/apple/android/music/model/MusicVideo;

    .line 34
    .line 35
    const-string v3, "musicVideo"

    .line 36
    .line 37
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const-class v2, Lcom/apple/android/music/model/Song;

    .line 42
    .line 43
    const-string v3, "song"

    .line 44
    .line 45
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-class v2, Lcom/apple/android/music/model/CuratorCollectionItem;

    .line 50
    .line 51
    const-string v3, "brand"

    .line 52
    .line 53
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-class v2, Lcom/apple/android/music/model/Editor;

    .line 58
    .line 59
    const-string v3, "iTunesBrand"

    .line 60
    .line 61
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const-class v2, Lcom/apple/android/music/model/Artist;

    .line 66
    .line 67
    const-string v3, "artist"

    .line 68
    .line 69
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    const-class v2, Lcom/apple/android/music/model/Activity;

    .line 74
    .line 75
    const-string v3, "activity"

    .line 76
    .line 77
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-class v2, Lcom/apple/android/music/model/UploadedSong;

    .line 82
    .line 83
    const-string v3, "uploadedAudio"

    .line 84
    .line 85
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    const-class v2, Lcom/apple/android/music/model/UploadedVideo;

    .line 90
    .line 91
    const-string v3, "uploadedVideo"

    .line 92
    .line 93
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const-class v2, Lcom/apple/android/music/model/Movie;

    .line 98
    .line 99
    const-string v3, "movie"

    .line 100
    .line 101
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-class v2, Lcom/apple/android/music/model/TvSeason;

    .line 106
    .line 107
    const-string v3, "tvSeason"

    .line 108
    .line 109
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    const-class v2, Lcom/apple/android/music/model/TvEpisode;

    .line 114
    .line 115
    const-string v3, "tvEpisode"

    .line 116
    .line 117
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const-class v2, Lcom/apple/android/music/model/Show;

    .line 122
    .line 123
    const-string v3, "showBrand"

    .line 124
    .line 125
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    const-class v2, Lcom/apple/android/music/model/Work;

    .line 130
    .line 131
    const-string v3, "work"

    .line 132
    .line 133
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const-class v2, Lcom/apple/android/music/model/SocialProfile;

    .line 138
    .line 139
    const-string v3, "socialProfile"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 142
    .line 143
    .line 144
    new-instance v1, Lcom/google/gson/GsonBuilder;

    .line 145
    .line 146
    invoke-direct {v1}, Lcom/google/gson/GsonBuilder;-><init>()V

    .line 147
    .line 148
    .line 149
    const/16 v2, 0x8

    .line 150
    .line 151
    filled-new-array {v2}, [I

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v1, v2}, Lcom/google/gson/GsonBuilder;->excludeFieldsWithModifiers([I)Lcom/google/gson/GsonBuilder;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v1, v0}, Lcom/google/gson/GsonBuilder;->registerTypeAdapterFactory(Lcom/google/gson/TypeAdapterFactory;)Lcom/google/gson/GsonBuilder;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    return-object v0
.end method

.method public static createProductGson()Lcom/google/gson/Gson;
    .locals 4

    .line 1
    const-class v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    const-string v1, "kind"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->of(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/apple/android/music/model/RadioStation;

    .line 10
    .line 11
    const-string v2, "radioStation"

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-class v2, Lcom/apple/android/music/model/Album;

    .line 18
    .line 19
    const-string v3, "album"

    .line 20
    .line 21
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-class v2, Lcom/apple/android/music/model/Playlist;

    .line 26
    .line 27
    const-string v3, "playlist"

    .line 28
    .line 29
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-class v2, Lcom/apple/android/music/model/MusicVideo;

    .line 34
    .line 35
    const-string v3, "musicVideo"

    .line 36
    .line 37
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const-class v2, Lcom/apple/android/music/model/Song;

    .line 42
    .line 43
    const-string v3, "song"

    .line 44
    .line 45
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-class v2, Lcom/apple/android/music/model/Curator;

    .line 50
    .line 51
    const-string v3, "brand"

    .line 52
    .line 53
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-class v2, Lcom/apple/android/music/model/Editor;

    .line 58
    .line 59
    const-string v3, "iTunesBrand"

    .line 60
    .line 61
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const-class v2, Lcom/apple/android/music/model/Artist;

    .line 66
    .line 67
    const-string v3, "artist"

    .line 68
    .line 69
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    const-class v2, Lcom/apple/android/music/model/Activity;

    .line 74
    .line 75
    const-string v3, "activity"

    .line 76
    .line 77
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-class v2, Lcom/apple/android/music/model/UploadedSong;

    .line 82
    .line 83
    const-string v3, "uploadedAudio"

    .line 84
    .line 85
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    const-class v2, Lcom/apple/android/music/model/UploadedVideo;

    .line 90
    .line 91
    const-string v3, "uploadedVideo"

    .line 92
    .line 93
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const-class v2, Lcom/apple/android/music/model/Movie;

    .line 98
    .line 99
    const-string v3, "movie"

    .line 100
    .line 101
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-class v2, Lcom/apple/android/music/model/TvSeason;

    .line 106
    .line 107
    const-string v3, "tvSeason"

    .line 108
    .line 109
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    const-class v2, Lcom/apple/android/music/model/TvEpisode;

    .line 114
    .line 115
    const-string v3, "tvEpisode"

    .line 116
    .line 117
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const-class v2, Lcom/apple/android/music/model/Show;

    .line 122
    .line 123
    const-string v3, "showBrand"

    .line 124
    .line 125
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    const-class v2, Lcom/apple/android/music/model/Work;

    .line 130
    .line 131
    const-string v3, "work"

    .line 132
    .line 133
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const-class v2, Lcom/apple/android/music/model/SocialProfile;

    .line 138
    .line 139
    const-string v3, "socialProfile"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 142
    .line 143
    .line 144
    new-instance v1, Lcom/google/gson/GsonBuilder;

    .line 145
    .line 146
    invoke-direct {v1}, Lcom/google/gson/GsonBuilder;-><init>()V

    .line 147
    .line 148
    .line 149
    const/16 v2, 0x8

    .line 150
    .line 151
    filled-new-array {v2}, [I

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v1, v2}, Lcom/google/gson/GsonBuilder;->excludeFieldsWithModifiers([I)Lcom/google/gson/GsonBuilder;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v1, v0}, Lcom/google/gson/GsonBuilder;->registerTypeAdapterFactory(Lcom/google/gson/TypeAdapterFactory;)Lcom/google/gson/GsonBuilder;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    return-object v0
.end method

.method public static createTestingGson(Landroid/content/Context;)Lcom/google/gson/Gson;
    .locals 3

    .line 1
    const-class p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    const-string v0, "kind"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->of(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-class v0, Lcom/apple/android/music/model/RadioStation;

    .line 10
    .line 11
    const-string v1, "radioStation"

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-class v1, Lcom/apple/android/music/model/Album;

    .line 18
    .line 19
    const-string v2, "album"

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-class v1, Lcom/apple/android/music/model/Playlist;

    .line 26
    .line 27
    const-string v2, "playlist"

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-class v1, Lcom/apple/android/music/model/MusicVideo;

    .line 34
    .line 35
    const-string v2, "musicVideo"

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-class v1, Lcom/apple/android/music/model/Song;

    .line 42
    .line 43
    const-string v2, "song"

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-class v1, Lcom/apple/android/music/model/Curator;

    .line 50
    .line 51
    const-string v2, "brand"

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-class v1, Lcom/apple/android/music/model/Editor;

    .line 58
    .line 59
    const-string v2, "iTunesBrand"

    .line 60
    .line 61
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-class v1, Lcom/apple/android/music/model/Artist;

    .line 66
    .line 67
    const-string v2, "artist"

    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-class v1, Lcom/apple/android/music/model/Activity;

    .line 74
    .line 75
    const-string v2, "activity"

    .line 76
    .line 77
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const-class v1, Lcom/apple/android/music/model/UploadedSong;

    .line 82
    .line 83
    const-string v2, "uploadedAudio"

    .line 84
    .line 85
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-class v1, Lcom/apple/android/music/model/UploadedVideo;

    .line 90
    .line 91
    const-string v2, "uploadedVideo"

    .line 92
    .line 93
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const-class v1, Lcom/apple/android/music/model/Movie;

    .line 98
    .line 99
    const-string v2, "movie"

    .line 100
    .line 101
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    const-class v1, Lcom/apple/android/music/model/TvSeason;

    .line 106
    .line 107
    const-string v2, "tvSeason"

    .line 108
    .line 109
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const-class v1, Lcom/apple/android/music/model/TvEpisode;

    .line 114
    .line 115
    const-string v2, "tvEpisode"

    .line 116
    .line 117
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const-class v1, Lcom/apple/android/music/model/Genre;

    .line 122
    .line 123
    const-string v2, "genre"

    .line 124
    .line 125
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const-class v1, Lcom/apple/android/music/model/Show;

    .line 130
    .line 131
    const-string v2, "showBrand"

    .line 132
    .line 133
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    const-class v1, Lcom/apple/android/music/model/Work;

    .line 138
    .line 139
    const-string v2, "work"

    .line 140
    .line 141
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    const-class v1, Lcom/apple/android/music/model/Composer;

    .line 146
    .line 147
    const-string v2, "composer"

    .line 148
    .line 149
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    const-class v1, Lcom/apple/android/music/model/SocialProfile;

    .line 154
    .line 155
    const-string v2, "socialProfile"

    .line 156
    .line 157
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;->registerSubtype(Ljava/lang/Class;Ljava/lang/String;)Lcom/apple/android/music/typeadapter/RuntimeTypeAdapterFactory;

    .line 158
    .line 159
    .line 160
    new-instance v0, Lcom/google/gson/GsonBuilder;

    .line 161
    .line 162
    invoke-direct {v0}, Lcom/google/gson/GsonBuilder;-><init>()V

    .line 163
    .line 164
    .line 165
    const/16 v1, 0x8

    .line 166
    .line 167
    filled-new-array {v1}, [I

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v0, v1}, Lcom/google/gson/GsonBuilder;->excludeFieldsWithModifiers([I)Lcom/google/gson/GsonBuilder;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v0, p0}, Lcom/google/gson/GsonBuilder;->registerTypeAdapterFactory(Lcom/google/gson/TypeAdapterFactory;)Lcom/google/gson/GsonBuilder;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-virtual {p0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    return-object p0
.end method
