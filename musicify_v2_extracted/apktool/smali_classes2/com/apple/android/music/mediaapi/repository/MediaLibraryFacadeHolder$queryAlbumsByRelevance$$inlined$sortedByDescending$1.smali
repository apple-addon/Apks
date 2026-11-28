.class public final Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryAlbumsByRelevance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Comparator;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $maxDateAdded$inlined:J

.field final synthetic $maxDatePlayed$inlined:J

.field final synthetic $maxPlayCount$inlined:J

.field final synthetic $minDateAdded$inlined:J

.field final synthetic $minDatePlayed$inlined:J

.field final synthetic $minPlayCount$inlined:J


# direct methods
.method public constructor <init>(JJJJJJ)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$minDateAdded$inlined:J

    .line 2
    .line 3
    iput-wide p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$maxDateAdded$inlined:J

    .line 4
    .line 5
    iput-wide p5, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$minDatePlayed$inlined:J

    .line 6
    .line 7
    iput-wide p7, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$maxDatePlayed$inlined:J

    .line 8
    .line 9
    iput-wide p9, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$minPlayCount$inlined:J

    .line 10
    .line 11
    iput-wide p11, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$maxPlayCount$inlined:J

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)I"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v1, v3

    .line 16
    :goto_0
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object v1, v3

    .line 24
    :goto_1
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes"

    .line 25
    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDateAdded()J

    .line 32
    .line 33
    .line 34
    move-result-wide v4

    .line 35
    iget-wide v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$minDateAdded$inlined:J

    .line 36
    .line 37
    sub-long/2addr v4, v6

    .line 38
    long-to-double v4, v4

    .line 39
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 40
    .line 41
    mul-double/2addr v4, v8

    .line 42
    iget-wide v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$maxDateAdded$inlined:J

    .line 43
    .line 44
    sub-long/2addr v10, v6

    .line 45
    long-to-double v6, v10

    .line 46
    div-double/2addr v4, v6

    .line 47
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDatePlayed()J

    .line 48
    .line 49
    .line 50
    move-result-wide v6

    .line 51
    iget-wide v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$minDatePlayed$inlined:J

    .line 52
    .line 53
    sub-long/2addr v6, v10

    .line 54
    long-to-double v6, v6

    .line 55
    mul-double/2addr v6, v8

    .line 56
    iget-wide v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$maxDatePlayed$inlined:J

    .line 57
    .line 58
    sub-long/2addr v12, v10

    .line 59
    long-to-double v10, v12

    .line 60
    div-double/2addr v6, v10

    .line 61
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getItemPlayCount()J

    .line 62
    .line 63
    .line 64
    move-result-wide v10

    .line 65
    iget-wide v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$minPlayCount$inlined:J

    .line 66
    .line 67
    sub-long/2addr v10, v12

    .line 68
    long-to-double v10, v10

    .line 69
    mul-double/2addr v10, v8

    .line 70
    iget-wide v14, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$maxPlayCount$inlined:J

    .line 71
    .line 72
    sub-long/2addr v14, v12

    .line 73
    long-to-double v12, v14

    .line 74
    div-double/2addr v10, v12

    .line 75
    add-double/2addr v4, v6

    .line 76
    add-double/2addr v4, v10

    .line 77
    invoke-virtual {v1, v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setRelevanceScore(D)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getRelevanceScore()D

    .line 81
    .line 82
    .line 83
    move-result-wide v4

    .line 84
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    move-object/from16 v4, p1

    .line 89
    .line 90
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/Album;

    .line 93
    .line 94
    if-eqz v5, :cond_2

    .line 95
    .line 96
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Album;

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_2
    move-object v4, v3

    .line 100
    :goto_2
    if-eqz v4, :cond_3

    .line 101
    .line 102
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    :cond_3
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 110
    .line 111
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDateAdded()J

    .line 112
    .line 113
    .line 114
    move-result-wide v4

    .line 115
    iget-wide v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$minDateAdded$inlined:J

    .line 116
    .line 117
    sub-long/2addr v4, v6

    .line 118
    long-to-double v4, v4

    .line 119
    mul-double/2addr v4, v8

    .line 120
    iget-wide v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$maxDateAdded$inlined:J

    .line 121
    .line 122
    sub-long/2addr v10, v6

    .line 123
    long-to-double v6, v10

    .line 124
    div-double/2addr v4, v6

    .line 125
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDatePlayed()J

    .line 126
    .line 127
    .line 128
    move-result-wide v6

    .line 129
    iget-wide v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$minDatePlayed$inlined:J

    .line 130
    .line 131
    sub-long/2addr v6, v10

    .line 132
    long-to-double v6, v6

    .line 133
    mul-double/2addr v6, v8

    .line 134
    iget-wide v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$maxDatePlayed$inlined:J

    .line 135
    .line 136
    sub-long/2addr v12, v10

    .line 137
    long-to-double v10, v12

    .line 138
    div-double/2addr v6, v10

    .line 139
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getItemPlayCount()J

    .line 140
    .line 141
    .line 142
    move-result-wide v10

    .line 143
    iget-wide v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$minPlayCount$inlined:J

    .line 144
    .line 145
    sub-long/2addr v10, v12

    .line 146
    long-to-double v10, v10

    .line 147
    mul-double/2addr v10, v8

    .line 148
    iget-wide v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;->$maxPlayCount$inlined:J

    .line 149
    .line 150
    sub-long/2addr v8, v12

    .line 151
    long-to-double v8, v8

    .line 152
    div-double/2addr v10, v8

    .line 153
    add-double/2addr v4, v6

    .line 154
    add-double/2addr v4, v10

    .line 155
    invoke-virtual {v3, v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setRelevanceScore(D)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getRelevanceScore()D

    .line 159
    .line 160
    .line 161
    move-result-wide v2

    .line 162
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-static {v1, v0}, Lcom/apple/android/music/library3/librarypin/o;->g(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    return v0
.end method
