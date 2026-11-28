.class public Lcom/apple/android/music/library/LibrarySortOptionsViewModel;
.super Lcom/apple/android/music/common/BaseViewModel;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "LibrarySortOptionsViewModel"


# instance fields
.field protected detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

.field protected editSession:LJ6/f;

.field protected isShowAlbumsListForContentType:Z

.field protected librarySectionToShowAlbumSubSection:Lcom/apple/android/music/library/model/LibrarySections;

.field private metricPageId:Ljava/lang/String;

.field protected sectionToDetail:I

.field protected subsessionId:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseViewModel;-><init>()V

    const-wide/16 v0, -0x1

    .line 2
    iput-wide v0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->subsessionId:J

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->librarySectionToShowAlbumSubSection:Lcom/apple/android/music/library/model/LibrarySections;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    const-wide/16 p1, -0x1

    .line 5
    iput-wide p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->subsessionId:J

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->librarySectionToShowAlbumSubSection:Lcom/apple/android/music/library/model/LibrarySections;

    return-void
.end method


# virtual methods
.method public getAllItemsMenuItemIcon()I
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    aget v0, v0, v1

    .line 12
    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    return p0

    .line 25
    :pswitch_0
    const p0, 0x7f080677

    .line 26
    .line 27
    .line 28
    return p0

    .line 29
    :pswitch_1
    const p0, 0x7f080679

    .line 30
    .line 31
    .line 32
    return p0

    .line 33
    :pswitch_2
    const p0, 0x7f080678

    .line 34
    .line 35
    .line 36
    return p0

    .line 37
    :pswitch_3
    const p0, 0x7f08067b

    .line 38
    .line 39
    .line 40
    return p0

    .line 41
    :pswitch_4
    const p0, 0x7f080675

    .line 42
    .line 43
    .line 44
    return p0

    .line 45
    :pswitch_5
    const p0, 0x7f080676

    .line 46
    .line 47
    .line 48
    return p0

    .line 49
    :pswitch_6
    const p0, 0x7f08067a

    .line 50
    .line 51
    .line 52
    return p0

    .line 53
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

.method public getAllItemsMenuItemTitle()Ljava/lang/Integer;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isTopLibrarySection()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f1405eb

    .line 6
    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    sget-object v0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel$a;->a:[I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    aget v0, v0, v2

    .line 26
    .line 27
    packed-switch v0, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    goto :goto_0

    .line 39
    :pswitch_0
    const v1, 0x7f1405ed

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_1
    const v1, 0x7f1405ef

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :pswitch_2
    const v1, 0x7f1405ee

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :pswitch_3
    const v1, 0x7f1405f0

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_4
    const v1, 0x7f1405ec

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :pswitch_5
    const v1, 0x7f14018f

    .line 60
    .line 61
    .line 62
    :goto_0
    :pswitch_6
    if-nez v1, :cond_1

    .line 63
    .line 64
    const/4 p0, 0x0

    .line 65
    return-object p0

    .line 66
    :cond_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_6
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public getAvailableSortOptions()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LOa/d;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    sget-object v1, Lcom/apple/android/music/library/LibrarySortOptionsViewModel$a;->a:[I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    aget p0, v1, p0

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    if-eq p0, v1, :cond_1

    .line 26
    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    if-eq p0, v1, :cond_0

    .line 30
    .line 31
    const/16 v1, 0x9

    .line 32
    .line 33
    if-eq p0, v1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    sget-object p0, LOa/d;->BY_TITLE:LOa/d;

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    sget-object p0, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 42
    .line 43
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    sget-object p0, LOa/d;->BY_ARTIST:LOa/d;

    .line 47
    .line 48
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    sget-object p0, LOa/d;->BY_NEWEST_FIRST:LOa/d;

    .line 52
    .line 53
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    sget-object p0, LOa/d;->BY_OLDEST_FIRST:LOa/d;

    .line 57
    .line 58
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_1
    sget-object p0, LOa/d;->BY_TITLE:LOa/d;

    .line 63
    .line 64
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    sget-object p0, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 68
    .line 69
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    sget-object p0, LOa/d;->BY_NEWEST_FIRST:LOa/d;

    .line 73
    .line 74
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    sget-object p0, LOa/d;->BY_OLDEST_FIRST:LOa/d;

    .line 78
    .line 79
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    return-object v0

    .line 83
    :cond_2
    sget-object v1, Lcom/apple/android/music/library/LibrarySortOptionsViewModel$a;->a:[I

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    aget p0, v1, p0

    .line 94
    .line 95
    const/4 v1, 0x1

    .line 96
    if-eq p0, v1, :cond_6

    .line 97
    .line 98
    const/16 v1, 0xa

    .line 99
    .line 100
    if-eq p0, v1, :cond_5

    .line 101
    .line 102
    const/4 v1, 0x3

    .line 103
    if-eq p0, v1, :cond_4

    .line 104
    .line 105
    const/4 v1, 0x4

    .line 106
    if-eq p0, v1, :cond_3

    .line 107
    .line 108
    const/4 v1, 0x5

    .line 109
    if-eq p0, v1, :cond_6

    .line 110
    .line 111
    const/4 v1, 0x6

    .line 112
    if-eq p0, v1, :cond_3

    .line 113
    .line 114
    const/4 v1, 0x7

    .line 115
    if-eq p0, v1, :cond_4

    .line 116
    .line 117
    :goto_0
    return-object v0

    .line 118
    :cond_3
    sget-object p0, LOa/d;->BY_TITLE:LOa/d;

    .line 119
    .line 120
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    sget-object p0, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 124
    .line 125
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    sget-object p0, LOa/d;->BY_ARTIST:LOa/d;

    .line 129
    .line 130
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    return-object v0

    .line 134
    :cond_4
    sget-object p0, LOa/d;->BY_TITLE:LOa/d;

    .line 135
    .line 136
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    sget-object p0, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 140
    .line 141
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    sget-object p0, LOa/d;->BY_ARTIST:LOa/d;

    .line 145
    .line 146
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    sget-object p0, LOa/d;->BY_NEWEST_FIRST:LOa/d;

    .line 150
    .line 151
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    sget-object p0, LOa/d;->BY_OLDEST_FIRST:LOa/d;

    .line 155
    .line 156
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    return-object v0

    .line 160
    :cond_5
    sget-object p0, LOa/d;->BY_TITLE:LOa/d;

    .line 161
    .line 162
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    sget-object p0, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 166
    .line 167
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    sget-object p0, LOa/d;->BY_NEWEST_FIRST:LOa/d;

    .line 171
    .line 172
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    sget-object p0, LOa/d;->BY_OLDEST_FIRST:LOa/d;

    .line 176
    .line 177
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    return-object v0

    .line 181
    :cond_6
    sget-object p0, LOa/d;->BY_TITLE:LOa/d;

    .line 182
    .line 183
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    sget-object p0, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 187
    .line 188
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    sget-object p0, LOa/d;->BY_RECENTLY_PLAYED:LOa/d;

    .line 192
    .line 193
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    sget-object p0, LOa/d;->BY_RECENTLY_UPDATED:LOa/d;

    .line 197
    .line 198
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    sget-object p0, LOa/d;->BY_PLAYLIST_TYPE:LOa/d;

    .line 202
    .line 203
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    return-object v0
.end method

.method public getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    return-object p0
.end method

.method public getEditSession()LJ6/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->editSession:LJ6/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->librarySectionToShowAlbumSubSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->metricPageId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSectionToDetail()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    .line 2
    .line 3
    return p0
.end method

.method public getSortOrderPosition()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, -0x1

    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->GENRES:Lcom/apple/android/music/library/model/LibrarySections;

    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 21
    .line 22
    if-ne v0, v1, :cond_1

    .line 23
    .line 24
    :cond_0
    return v2

    .line 25
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Lja/Y;->h(Lcom/apple/android/music/library/model/LibrarySections;)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    if-nez v0, :cond_3

    .line 41
    .line 42
    return v2

    .line 43
    :cond_3
    invoke-static {v0}, Lja/Y;->h(Lcom/apple/android/music/library/model/LibrarySections;)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    :goto_0
    if-ne p0, v2, :cond_4

    .line 48
    .line 49
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getDefaultSortPreferenceForSection(Lcom/apple/android/music/library/model/LibrarySections;)I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    :cond_4
    return p0
.end method

.method public getSubsessionId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->subsessionId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public isArtistDetailPage()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isTopLibrarySection()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 12
    .line 13
    if-ne p0, v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public isComposerDetailPage()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isTopLibrarySection()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 12
    .line 13
    if-ne p0, v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public isOnlyFavoriteFilterActive()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->shouldShowFavoriteMenuItemFiltersForLibrarySection()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isTopLibrarySection()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lja/Y;->e(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0

    .line 24
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 29
    .line 30
    const-string v0, "section"

    .line 31
    .line 32
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sget-object v0, Lja/Y;->L:Ljava/util/concurrent/ConcurrentHashMap;

    .line 36
    .line 37
    new-instance v1, LK/F;

    .line 38
    .line 39
    const/4 v2, 0x7

    .line 40
    invoke-direct {v1, p0, v2}, LK/F;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    new-instance v2, Lja/V;

    .line 44
    .line 45
    invoke-direct {v2, v1}, Lja/V;-><init>(LK/F;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, p0, v2}, Ljava/util/concurrent/ConcurrentHashMap;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const-string v0, "computeIfAbsent(...)"

    .line 53
    .line 54
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    check-cast p0, Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0
.end method

.method public isShowAlbumsListForContentType()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType:Z

    .line 2
    .line 3
    return p0
.end method

.method public isTopLibrarySection()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    xor-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    return p0
.end method

.method public resourceForFavoriteFilterStatus()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isOnlyFavoriteFilterActive()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const p0, 0x7f080673

    .line 8
    .line 9
    .line 10
    return p0

    .line 11
    :cond_0
    const p0, 0x7f080672

    .line 12
    .line 13
    .line 14
    return p0
.end method

.method public setDetailTypeSection(Lcom/apple/android/music/library/model/LibrarySections;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    return-void
.end method

.method public setEditSession(LJ6/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->editSession:LJ6/f;

    .line 2
    .line 3
    return-void
.end method

.method public setIsShowAlbumsListForContentType(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLibrarySectionToShowAlbumSubSection(Lcom/apple/android/music/library/model/LibrarySections;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->librarySectionToShowAlbumSubSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    return-void
.end method

.method public setMetricPageId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->metricPageId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSectionToDetail(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    .line 2
    .line 3
    return-void
.end method

.method public setShowAlbumsListForContentType(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSubsessionId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->subsessionId:J

    .line 2
    .line 3
    return-void
.end method

.method public shouldShowFavoriteMenuItemFiltersForLibrarySection()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->GENRES:Lcom/apple/android/music/library/model/LibrarySections;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 15
    .line 16
    if-eq v0, v3, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 23
    .line 24
    if-ne v0, v3, :cond_1

    .line 25
    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    return v2

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eq v0, v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 44
    .line 45
    if-eq v0, v1, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 52
    .line 53
    if-eq p0, v0, :cond_2

    .line 54
    .line 55
    const/4 p0, 0x1

    .line 56
    return p0

    .line 57
    :cond_2
    return v2
.end method
