.class public final Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryContainersByRelevance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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

.field final synthetic $maxDateModified$inlined:J

.field final synthetic $maxDatePlayed$inlined:J

.field final synthetic $maxPlayCount$inlined:J

.field final synthetic $minDateAdded$inlined:J

.field final synthetic $minDateModified$inlined:J

.field final synthetic $minDatePlayed$inlined:J

.field final synthetic $minPlayCount$inlined:J


# direct methods
.method public constructor <init>(JJJJJJJJ)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minDateAdded$inlined:J

    .line 2
    .line 3
    iput-wide p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxDateAdded$inlined:J

    .line 4
    .line 5
    iput-wide p5, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minDatePlayed$inlined:J

    .line 6
    .line 7
    iput-wide p7, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxDatePlayed$inlined:J

    .line 8
    .line 9
    iput-wide p9, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minPlayCount$inlined:J

    .line 10
    .line 11
    iput-wide p11, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxPlayCount$inlined:J

    .line 12
    .line 13
    iput-wide p13, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minDateModified$inlined:J

    .line 14
    .line 15
    move-wide p1, p15

    .line 16
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxDateModified$inlined:J

    .line 17
    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 18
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
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_1
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"

    .line 24
    .line 25
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getDateCreated()J

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    iget-wide v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minDateAdded$inlined:J

    .line 35
    .line 36
    sub-long/2addr v4, v6

    .line 37
    long-to-double v4, v4

    .line 38
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 39
    .line 40
    mul-double/2addr v4, v8

    .line 41
    iget-wide v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxDateAdded$inlined:J

    .line 42
    .line 43
    sub-long/2addr v10, v6

    .line 44
    long-to-double v6, v10

    .line 45
    div-double/2addr v4, v6

    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastDatePlayed()J

    .line 47
    .line 48
    .line 49
    move-result-wide v6

    .line 50
    iget-wide v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minDatePlayed$inlined:J

    .line 51
    .line 52
    sub-long/2addr v6, v10

    .line 53
    long-to-double v6, v6

    .line 54
    mul-double/2addr v6, v8

    .line 55
    iget-wide v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxDatePlayed$inlined:J

    .line 56
    .line 57
    sub-long/2addr v12, v10

    .line 58
    long-to-double v10, v12

    .line 59
    div-double/2addr v6, v10

    .line 60
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getPlayCount()J

    .line 61
    .line 62
    .line 63
    move-result-wide v10

    .line 64
    iget-wide v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minPlayCount$inlined:J

    .line 65
    .line 66
    sub-long/2addr v10, v12

    .line 67
    long-to-double v10, v10

    .line 68
    mul-double/2addr v10, v8

    .line 69
    iget-wide v14, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxPlayCount$inlined:J

    .line 70
    .line 71
    sub-long/2addr v14, v12

    .line 72
    long-to-double v12, v14

    .line 73
    div-double/2addr v10, v12

    .line 74
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastModifiedDate()J

    .line 75
    .line 76
    .line 77
    move-result-wide v12

    .line 78
    iget-wide v14, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minDateModified$inlined:J

    .line 79
    .line 80
    sub-long/2addr v12, v14

    .line 81
    long-to-double v12, v12

    .line 82
    mul-double/2addr v12, v8

    .line 83
    move-wide/from16 v16, v4

    .line 84
    .line 85
    iget-wide v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxDateModified$inlined:J

    .line 86
    .line 87
    sub-long/2addr v3, v14

    .line 88
    long-to-double v3, v3

    .line 89
    div-double/2addr v12, v3

    .line 90
    add-double v4, v16, v6

    .line 91
    .line 92
    add-double/2addr v4, v12

    .line 93
    add-double/2addr v4, v10

    .line 94
    invoke-virtual {v1, v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setRelevanceScore(D)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getRelevanceScore()D

    .line 98
    .line 99
    .line 100
    move-result-wide v3

    .line 101
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    move-object/from16 v3, p1

    .line 106
    .line 107
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 108
    .line 109
    instance-of v4, v3, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 110
    .line 111
    if-eqz v4, :cond_2

    .line 112
    .line 113
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_2
    const/4 v3, 0x0

    .line 117
    :goto_2
    if-eqz v3, :cond_3

    .line 118
    .line 119
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    goto :goto_3

    .line 124
    :cond_3
    const/4 v3, 0x0

    .line 125
    :goto_3
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 129
    .line 130
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getDateCreated()J

    .line 131
    .line 132
    .line 133
    move-result-wide v4

    .line 134
    iget-wide v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minDateAdded$inlined:J

    .line 135
    .line 136
    sub-long/2addr v4, v6

    .line 137
    long-to-double v4, v4

    .line 138
    mul-double/2addr v4, v8

    .line 139
    iget-wide v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxDateAdded$inlined:J

    .line 140
    .line 141
    sub-long/2addr v10, v6

    .line 142
    long-to-double v6, v10

    .line 143
    div-double/2addr v4, v6

    .line 144
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastDatePlayed()J

    .line 145
    .line 146
    .line 147
    move-result-wide v6

    .line 148
    iget-wide v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minDatePlayed$inlined:J

    .line 149
    .line 150
    sub-long/2addr v6, v10

    .line 151
    long-to-double v6, v6

    .line 152
    mul-double/2addr v6, v8

    .line 153
    iget-wide v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxDatePlayed$inlined:J

    .line 154
    .line 155
    sub-long/2addr v12, v10

    .line 156
    long-to-double v10, v12

    .line 157
    div-double/2addr v6, v10

    .line 158
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getPlayCount()J

    .line 159
    .line 160
    .line 161
    move-result-wide v10

    .line 162
    iget-wide v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minPlayCount$inlined:J

    .line 163
    .line 164
    sub-long/2addr v10, v12

    .line 165
    long-to-double v10, v10

    .line 166
    mul-double/2addr v10, v8

    .line 167
    iget-wide v14, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxPlayCount$inlined:J

    .line 168
    .line 169
    sub-long/2addr v14, v12

    .line 170
    long-to-double v12, v14

    .line 171
    div-double/2addr v10, v12

    .line 172
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastModifiedDate()J

    .line 173
    .line 174
    .line 175
    move-result-wide v12

    .line 176
    iget-wide v14, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$minDateModified$inlined:J

    .line 177
    .line 178
    sub-long/2addr v12, v14

    .line 179
    long-to-double v12, v12

    .line 180
    mul-double/2addr v12, v8

    .line 181
    iget-wide v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;->$maxDateModified$inlined:J

    .line 182
    .line 183
    sub-long/2addr v8, v14

    .line 184
    long-to-double v8, v8

    .line 185
    div-double/2addr v12, v8

    .line 186
    add-double/2addr v4, v6

    .line 187
    add-double/2addr v4, v12

    .line 188
    add-double/2addr v4, v10

    .line 189
    invoke-virtual {v3, v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setRelevanceScore(D)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getRelevanceScore()D

    .line 193
    .line 194
    .line 195
    move-result-wide v2

    .line 196
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-static {v1, v0}, Lcom/apple/android/music/library3/librarypin/o;->g(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    return v0
.end method
