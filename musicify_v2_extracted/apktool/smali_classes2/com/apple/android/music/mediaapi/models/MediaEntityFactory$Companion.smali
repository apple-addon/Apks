.class public final Lcom/apple/android/music/mediaapi/models/MediaEntityFactory$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/MediaEntityFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/MediaEntityFactory$Companion;",
        "",
        "<init>",
        "()V",
        "createEntity",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "type",
        "",
        "storeId",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntityFactory$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final createEntity(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    const-string p0, "type"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "storeId"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 24
    .line 25
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/models/Song;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Type;->MUSIC_VIDEOS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    new-instance p0, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 42
    .line 43
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/models/MusicVideo;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Type;->MOVIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_2

    .line 58
    .line 59
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Movie;

    .line 60
    .line 61
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/models/Movie;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_2
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_3

    .line 76
    .line 77
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 78
    .line 79
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/models/Album;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return-object p0

    .line 83
    :cond_3
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_4

    .line 94
    .line 95
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 96
    .line 97
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/models/Playlist;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-object p0

    .line 101
    :cond_4
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    if-eqz p0, :cond_5

    .line 112
    .line 113
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 114
    .line 115
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/models/Artist;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    return-object p0

    .line 119
    :cond_5
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Type;->GENRES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 120
    .line 121
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-eqz p0, :cond_6

    .line 130
    .line 131
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Genre;

    .line 132
    .line 133
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/models/Genre;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_6
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Type;->TVSHOWS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 138
    .line 139
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    if-eqz p0, :cond_7

    .line 148
    .line 149
    new-instance p0, Lcom/apple/android/music/mediaapi/models/TVShow;

    .line 150
    .line 151
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/models/TVShow;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    return-object p0

    .line 155
    :cond_7
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Type;->WORKS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 156
    .line 157
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p0

    .line 165
    if-eqz p0, :cond_8

    .line 166
    .line 167
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Work;

    .line 168
    .line 169
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/models/Work;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    return-object p0

    .line 173
    :cond_8
    const/4 p0, 0x0

    .line 174
    return-object p0
.end method
