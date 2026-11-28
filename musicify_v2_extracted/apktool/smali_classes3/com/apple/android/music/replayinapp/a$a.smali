.class public final Lcom/apple/android/music/replayinapp/a$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/replayinapp/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Ljava/lang/String;)Lcom/apple/android/music/replayinapp/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->ARTIST_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->AllTimeTopArtist:Lcom/apple/android/music/replayinapp/a;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->SONG_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->AllTimeTopSong:Lcom/apple/android/music/replayinapp/a;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->ALBUM_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->AllTimeTopAlbum:Lcom/apple/android/music/replayinapp/a;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->AllTimeSummary:Lcom/apple/android/music/replayinapp/a;

    .line 47
    .line 48
    return-object p0
.end method

.method public static b(Ljava/lang/String;)Lcom/apple/android/music/replayinapp/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->ARTIST_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->MonthlyTopArtists:Lcom/apple/android/music/replayinapp/a;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->MONTHLY_SONG_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->MonthlyTopSongs:Lcom/apple/android/music/replayinapp/a;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->ALBUM_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->MonthlyTopAlbums:Lcom/apple/android/music/replayinapp/a;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->MUSIC_SUMMARIES_MILESTONES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->Milestone:Lcom/apple/android/music/replayinapp/a;

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_3
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->MonthlySummary:Lcom/apple/android/music/replayinapp/a;

    .line 62
    .line 63
    return-object p0
.end method

.method public static c(Ljava/lang/String;Z)Lcom/apple/android/music/replayinapp/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->ARTIST_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->YearSummaryArtistComparison:Lcom/apple/android/music/replayinapp/a;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->YearlyTopArtists:Lcom/apple/android/music/replayinapp/a;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->SONG_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->YearSummarySongComparison:Lcom/apple/android/music/replayinapp/a;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_2
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->YearlyTopSongs:Lcom/apple/android/music/replayinapp/a;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_3
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->ALBUM_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_5

    .line 52
    .line 53
    if-eqz p1, :cond_4

    .line 54
    .line 55
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->YearSummaryAlbumComparison:Lcom/apple/android/music/replayinapp/a;

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_4
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->YearlyTopAlbums:Lcom/apple/android/music/replayinapp/a;

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_5
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->MUSIC_SUMMARIES_MILESTONES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_6

    .line 72
    .line 73
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->Milestone:Lcom/apple/android/music/replayinapp/a;

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_6
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_7

    .line 87
    .line 88
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->TopArtistByMonth:Lcom/apple/android/music/replayinapp/a;

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_7
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_8

    .line 102
    .line 103
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->TopSongByMonth:Lcom/apple/android/music/replayinapp/a;

    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_8
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-eqz p0, :cond_9

    .line 117
    .line 118
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->TopAlbumByMonth:Lcom/apple/android/music/replayinapp/a;

    .line 119
    .line 120
    return-object p0

    .line 121
    :cond_9
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->YearlySummary:Lcom/apple/android/music/replayinapp/a;

    .line 122
    .line 123
    return-object p0
.end method
