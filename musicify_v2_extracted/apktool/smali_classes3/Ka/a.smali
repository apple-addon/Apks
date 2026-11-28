.class public final LKa/a;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public c:Landroid/content/Context;

.field public d:Lcom/apple/android/medialibrary/results/l;

.field public e:I

.field public f:Lcom/apple/android/music/model/CommonHeaderCollectionItem;

.field public g:Z


# virtual methods
.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 7

    .line 1
    iget-object v0, p0, LKa/a;->d:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_9

    .line 5
    .line 6
    iget v2, p0, LKa/a;->e:I

    .line 7
    .line 8
    if-lez v2, :cond_9

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, LKa/a;->f:Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const/4 v2, 0x1

    .line 16
    sub-int/2addr p1, v2

    .line 17
    invoke-virtual {v0, p1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getFileSize()J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    const-wide/16 v5, 0x3e8

    .line 26
    .line 27
    div-long/2addr v3, v5

    .line 28
    const-wide/16 v5, 0x400

    .line 29
    .line 30
    mul-long/2addr v3, v5

    .line 31
    iget-object p0, p0, LKa/a;->c:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {p0, v3, v4}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/4 v4, 0x6

    .line 42
    const v5, 0x7f120030

    .line 43
    .line 44
    .line 45
    if-ne v3, v4, :cond_1

    .line 46
    .line 47
    instance-of v3, p1, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 48
    .line 49
    if-eqz v3, :cond_1

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    move-object v1, p1

    .line 56
    check-cast v1, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {p0, v5, v2, v3}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-interface {p1, p0}, Lcom/apple/android/music/model/CollectionItemView;->setSubTitle(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-object p1

    .line 85
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    const/16 v4, 0x1b

    .line 90
    .line 91
    if-ne v3, v4, :cond_2

    .line 92
    .line 93
    move v3, v2

    .line 94
    goto :goto_0

    .line 95
    :cond_2
    const/4 v3, 0x0

    .line 96
    :goto_0
    instance-of v4, p1, Lcom/apple/android/music/model/TvEpisode;

    .line 97
    .line 98
    and-int/2addr v3, v4

    .line 99
    if-eqz v3, :cond_3

    .line 100
    .line 101
    move-object p0, p1

    .line 102
    check-cast p0, Lcom/apple/android/music/model/TvEpisode;

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/TvEpisode;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    return-object p1

    .line 108
    :cond_3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    const/16 v4, 0x1e

    .line 113
    .line 114
    if-ne v3, v4, :cond_4

    .line 115
    .line 116
    instance-of v3, p1, Lcom/apple/android/music/model/Movie;

    .line 117
    .line 118
    if-eqz v3, :cond_4

    .line 119
    .line 120
    move-object p0, p1

    .line 121
    check-cast p0, Lcom/apple/android/music/model/Movie;

    .line 122
    .line 123
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/Movie;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    return-object p1

    .line 127
    :cond_4
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    const/4 v4, 0x2

    .line 132
    if-ne v3, v4, :cond_5

    .line 133
    .line 134
    move-object p0, p1

    .line 135
    check-cast p0, Lcom/apple/android/music/model/MusicVideo;

    .line 136
    .line 137
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    return-object p1

    .line 141
    :cond_5
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    const/4 v4, 0x3

    .line 146
    if-eq v3, v4, :cond_8

    .line 147
    .line 148
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    const/4 v4, 0x5

    .line 153
    if-ne v3, v4, :cond_6

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_6
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    if-ne p0, v2, :cond_7

    .line 161
    .line 162
    instance-of p0, p1, Lcom/apple/android/music/model/Song;

    .line 163
    .line 164
    if-eqz p0, :cond_7

    .line 165
    .line 166
    move-object p0, p1

    .line 167
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 168
    .line 169
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-interface {p1, v1}, Lcom/apple/android/music/model/CollectionItemView;->setSubTitle(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    :cond_7
    return-object p1

    .line 176
    :cond_8
    :goto_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    move-object v1, p1

    .line 181
    check-cast v1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 182
    .line 183
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getDownloadedItemCount()I

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getDownloadedItemCount()I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-virtual {p0, v5, v2, v3}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    invoke-interface {p1, p0}, Lcom/apple/android/music/model/CollectionItemView;->setSubTitle(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    return-object p1

    .line 210
    :cond_9
    return-object v1
.end method

.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, LKa/a;->d:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget p0, p0, LKa/a;->e:I

    .line 12
    .line 13
    if-lez p0, :cond_0

    .line 14
    .line 15
    add-int/lit8 p0, p0, 0x1

    .line 16
    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final isEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LKa/a;->d:Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget p0, p0, LKa/a;->e:I

    .line 14
    .line 15
    if-lez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final n(Lcom/apple/android/medialibrary/results/l;)V
    .locals 2

    .line 1
    iput-object p1, p0, LKa/a;->d:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, LKa/a;->g:Z

    .line 14
    .line 15
    iget-object v1, p0, LKa/a;->d:Lcom/apple/android/medialibrary/results/l;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iput v1, p0, LKa/a;->e:I

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, LKa/a;->d:Lcom/apple/android/medialibrary/results/l;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 28
    .line 29
    .line 30
    iput-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iput-boolean p1, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iput-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 37
    .line 38
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    iget-object p0, p0, LKa/a;->d:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final setTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LKa/a;->f:Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 7
    .line 8
    return-void
.end method
