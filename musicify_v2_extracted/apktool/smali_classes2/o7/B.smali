.class public Lo7/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lo7/A;


# static fields
.field public static final synthetic k:I


# instance fields
.field public final a:Lcom/apple/android/music/common/BaseViewModel;

.field public final b:Landroidx/lifecycle/C;

.field public final c:Z

.field public final d:LJ9/a;

.field public final e:Lb8/c;

.field public f:Landroid/view/View;

.field public g:Landroid/view/View;

.field public h:Landroid/view/View;

.field public i:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

.field public final j:Lo7/D;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/g;Landroidx/lifecycle/C;ZLJ9/a;Lb8/c;)V
    .locals 1

    .line 1
    const-string v0, "viewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewLifecycleOwner"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    check-cast p1, Lcom/apple/android/music/common/BaseViewModel;

    .line 15
    .line 16
    iput-object p1, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 17
    .line 18
    iput-object p2, p0, Lo7/B;->b:Landroidx/lifecycle/C;

    .line 19
    .line 20
    iput-boolean p3, p0, Lo7/B;->c:Z

    .line 21
    .line 22
    iput-object p4, p0, Lo7/B;->d:LJ9/a;

    .line 23
    .line 24
    iput-object p5, p0, Lo7/B;->e:Lb8/c;

    .line 25
    .line 26
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    .line 27
    .line 28
    new-instance p2, Lo7/D;

    .line 29
    .line 30
    invoke-direct {p2, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 31
    .line 32
    .line 33
    iput-object p2, p0, Lo7/B;->j:Lo7/D;

    .line 34
    .line 35
    return-void
.end method

.method public static q(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x4

    .line 15
    const/4 v3, 0x2

    .line 16
    if-eq p1, v1, :cond_1

    .line 17
    .line 18
    if-eq p1, v3, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    if-eq p1, v2, :cond_1

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    goto :goto_2

    .line 27
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-nez p1, :cond_3

    .line 32
    .line 33
    new-instance p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 42
    .line 43
    .line 44
    move-result-wide v4

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const-wide/16 v4, 0x0

    .line 47
    .line 48
    :goto_1
    invoke-direct {p1, v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 49
    .line 50
    .line 51
    :cond_3
    :goto_2
    if-eqz v0, :cond_4

    .line 52
    .line 53
    if-eqz p1, :cond_5

    .line 54
    .line 55
    invoke-virtual {p1, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 56
    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_4
    if-eqz p1, :cond_5

    .line 60
    .line 61
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 62
    .line 63
    .line 64
    :cond_5
    :goto_3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 4

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containerMediaEntity"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    iget-object v1, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_3

    .line 24
    .line 25
    invoke-interface {v2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x1

    .line 30
    if-ne v2, v3, :cond_3

    .line 31
    .line 32
    iget-object p0, p0, Lo7/B;->d:LJ9/a;

    .line 33
    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-interface {p0, p1, p2}, LJ9/a;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    invoke-interface {p0, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    :cond_1
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 49
    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshState()V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    invoke-interface {v1, p1, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateItemAtPosition(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 60
    .line 61
    .line 62
    :cond_3
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object p0, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->setLaunchMode(I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->setShowOfflineContentOnly(Z)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->invalidateOptionsMenu()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->setOfflineBannerVisible(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 9

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v1

    .line 19
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {p1, v2}, Lo7/B;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 24
    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    invoke-virtual {v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/4 v3, 0x3

    .line 52
    const/4 v4, 0x0

    .line 53
    if-ne v2, v3, :cond_5

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    move-object v2, v4

    .line 67
    :goto_1
    if-eqz v2, :cond_5

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    if-eqz v2, :cond_3

    .line 74
    .line 75
    const-string v5, "tracks"

    .line 76
    .line 77
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 82
    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    goto :goto_2

    .line 90
    :cond_3
    move-object v2, v4

    .line 91
    :goto_2
    if-eqz v2, :cond_5

    .line 92
    .line 93
    array-length v5, v2

    .line 94
    move v6, v1

    .line 95
    :goto_3
    if-ge v6, v5, :cond_5

    .line 96
    .line 97
    aget-object v7, v2, v6

    .line 98
    .line 99
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-eqz v8, :cond_4

    .line 104
    .line 105
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    invoke-static {v7, v8}, Lo7/B;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 110
    .line 111
    .line 112
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-ne v2, v3, :cond_a

    .line 120
    .line 121
    if-nez v0, :cond_a

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 128
    .line 129
    if-eqz v2, :cond_6

    .line 130
    .line 131
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_6
    move-object v0, v4

    .line 135
    :goto_4
    if-eqz v0, :cond_7

    .line 136
    .line 137
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 146
    .line 147
    if-eqz v2, :cond_8

    .line 148
    .line 149
    move-object v4, v0

    .line 150
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 151
    .line 152
    :cond_8
    if-eqz v4, :cond_a

    .line 153
    .line 154
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    if-eqz p1, :cond_9

    .line 159
    .line 160
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    if-eqz p1, :cond_9

    .line 165
    .line 166
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    :cond_9
    invoke-virtual {v4, v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setLibraryItemCount(I)V

    .line 171
    .line 172
    .line 173
    :cond_a
    iget-object p0, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 174
    .line 175
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 176
    .line 177
    .line 178
    return-void
.end method

.method public final d(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lo7/B;->c:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object p0, p0, Lo7/B;->d:LJ9/a;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-interface {p0, p1}, LJ9/a;->D(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0

    .line 25
    :cond_1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 26
    .line 27
    return-object p0
.end method

.method public e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    const-string p0, "item"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 3

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getPreviewPlaybackItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getPreviewPlaybackItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-object p0, p0, Lo7/B;->e:Lb8/c;

    .line 37
    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    iget-object v1, p0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->pause()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lb8/c;->c()V

    .line 46
    .line 47
    .line 48
    :cond_1
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->addItemToEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final g(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    const-string v0, "containerMediaEntity"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "pageResponse"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lo7/B;->d:LJ9/a;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1}, LJ9/a;->A(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 v0, 0x0

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const-string v1, "tracks"

    .line 26
    .line 27
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object p1, v0

    .line 35
    :goto_0
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :cond_2
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/m0;

    .line 42
    .line 43
    const/16 v2, 0x8

    .line 44
    .line 45
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/m0;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0, v1}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget-object p0, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    sub-int/2addr p1, v1

    .line 75
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->setFilteredOutItemCount(I)V

    .line 76
    .line 77
    .line 78
    :cond_3
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_4

    .line 83
    .line 84
    check-cast v0, Ljava/util/Collection;

    .line 85
    .line 86
    invoke-interface {p1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 87
    .line 88
    .line 89
    :cond_4
    instance-of p1, p2, Lcom/apple/android/music/mediaapi/models/Album;

    .line 90
    .line 91
    if-eqz p1, :cond_5

    .line 92
    .line 93
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_5
    const/4 p1, 0x0

    .line 98
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public final getRoot()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/B;->h:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchItemPos(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSearchItemPos(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSearchResultItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSearchResultItems()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getViewLifecycleOwner()Landroidx/lifecycle/C;
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/B;->b:Landroidx/lifecycle/C;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/B;->f:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/B;->g:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-boolean v1, p0, Lo7/B;->c:Z

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    iget-object v1, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 12
    .line 13
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-interface {v2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x1

    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_0
    iget-object p0, p0, Lo7/B;->d:LJ9/a;

    .line 30
    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    invoke-interface {p0, p1}, LJ9/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_1
    return-object p0

    .line 59
    :cond_2
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 60
    .line 61
    return-object p0
.end method

.method public final isShowOfflineContentOnly()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isShowOfflineContentOnly()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 10

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getPreviewPlaybackItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-boolean v2, p0, Lo7/B;->c:Z

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    :cond_0
    iget-object v3, p0, Lo7/B;->i:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 33
    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    sget-object v4, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->SUGGESTED:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    .line 37
    .line 38
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const/4 v5, 0x1

    .line 43
    invoke-virtual {v3, p1, v5, v4}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->addSuggestionPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    const/4 v3, 0x2

    .line 47
    iget-object v4, p0, Lo7/B;->b:Landroidx/lifecycle/C;

    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    if-nez v1, :cond_4

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {v1, v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    const v6, 0x3dcccccd    # 0.1f

    .line 70
    .line 71
    .line 72
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {v1, v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    invoke-interface {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updatePreviewPlaybackItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 80
    .line 81
    .line 82
    invoke-static {v4}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 87
    .line 88
    sget-object v4, LXj/b;->b:LXj/b;

    .line 89
    .line 90
    new-instance v6, Lo7/C;

    .line 91
    .line 92
    invoke-direct {v6, p1, p0, v5}, Lo7/C;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lo7/B;Lkotlin/coroutines/Continuation;)V

    .line 93
    .line 94
    .line 95
    invoke-static {v1, v4, v5, v6, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 96
    .line 97
    .line 98
    goto/16 :goto_0

    .line 99
    .line 100
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    iget-object v7, p0, Lo7/B;->e:Lb8/c;

    .line 113
    .line 114
    const/4 v8, 0x0

    .line 115
    if-eqz v6, :cond_7

    .line 116
    .line 117
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-eqz p0, :cond_5

    .line 122
    .line 123
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 124
    .line 125
    invoke-virtual {p0, v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 126
    .line 127
    .line 128
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-eqz p0, :cond_6

    .line 133
    .line 134
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 139
    .line 140
    .line 141
    :cond_6
    invoke-interface {v0, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updatePreviewPlaybackItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 142
    .line 143
    .line 144
    if-eqz v7, :cond_d

    .line 145
    .line 146
    iget-object p0, v7, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v7}, Lb8/c;->c()V

    .line 152
    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_7
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    if-eqz v6, :cond_8

    .line 160
    .line 161
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 162
    .line 163
    invoke-virtual {v6, v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 164
    .line 165
    .line 166
    :cond_8
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    if-eqz v6, :cond_9

    .line 171
    .line 172
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    invoke-virtual {v6, v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 177
    .line 178
    .line 179
    :cond_9
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateItemInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 180
    .line 181
    .line 182
    if-eqz v7, :cond_a

    .line 183
    .line 184
    iget-object v1, v7, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 185
    .line 186
    invoke-virtual {v1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 187
    .line 188
    .line 189
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    if-eqz v1, :cond_b

    .line 194
    .line 195
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 196
    .line 197
    invoke-virtual {v1, v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 198
    .line 199
    .line 200
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    if-eqz v1, :cond_c

    .line 205
    .line 206
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    invoke-virtual {v1, v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 211
    .line 212
    .line 213
    :cond_c
    invoke-interface {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updatePreviewPlaybackItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 214
    .line 215
    .line 216
    invoke-static {v4}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 221
    .line 222
    sget-object v4, LXj/b;->b:LXj/b;

    .line 223
    .line 224
    new-instance v6, Lo7/C;

    .line 225
    .line 226
    invoke-direct {v6, p1, p0, v5}, Lo7/C;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lo7/B;Lkotlin/coroutines/Continuation;)V

    .line 227
    .line 228
    .line 229
    invoke-static {v1, v4, v5, v6, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 230
    .line 231
    .line 232
    :cond_d
    :goto_0
    if-eqz v2, :cond_f

    .line 233
    .line 234
    invoke-interface {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateItemInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    if-eqz p0, :cond_e

    .line 239
    .line 240
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 241
    .line 242
    .line 243
    :cond_e
    return-void

    .line 244
    :cond_f
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateCollectionPageExtraSection()V

    .line 245
    .line 246
    .line 247
    return-void
.end method

.method public final l(Lcom/apple/android/music/model/CoverArtworkRecipe;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lo7/B;->b:Landroidx/lifecycle/C;

    .line 2
    .line 3
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lo7/B$a;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, p0, p1, v2}, Lo7/B$a;-><init>(Lo7/B;Lcom/apple/android/music/model/CoverArtworkRecipe;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    iget-object p0, p0, Lo7/B;->j:Lo7/D;

    .line 15
    .line 16
    invoke-static {v0, p0, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public m()V
    .locals 0

    .line 1
    return-void
.end method

.method public final n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 2

    .line 1
    const-string v0, "containerMediaEntity"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "pageResponse"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lo7/B;->d:LJ9/a;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1}, LJ9/a;->g(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 v0, 0x0

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const-string v1, "tracks"

    .line 26
    .line 27
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object p1, v0

    .line 35
    :goto_0
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :cond_2
    iget-object p0, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    check-cast v0, Ljava/util/Collection;

    .line 58
    .line 59
    invoke-interface {p1, v0}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 60
    .line 61
    .line 62
    :cond_3
    instance-of p1, p2, Lcom/apple/android/music/mediaapi/models/Album;

    .line 63
    .line 64
    if-eqz p1, :cond_4

    .line 65
    .line 66
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_4
    const/4 p1, 0x0

    .line 71
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final o(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 3

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containerMediaEntity"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    iget-object v1, p0, Lo7/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_3

    .line 24
    .line 25
    invoke-interface {v2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object p0, p0, Lo7/B;->d:LJ9/a;

    .line 41
    .line 42
    if-eqz p0, :cond_1

    .line 43
    .line 44
    const/16 v0, 0x8

    .line 45
    .line 46
    invoke-static {p0, p1, p2, p3, v0}, LJ9/a;->e(LJ9/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 47
    .line 48
    .line 49
    :cond_1
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 50
    .line 51
    if-eqz p0, :cond_2

    .line 52
    .line 53
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshState()V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    invoke-interface {v1, p1, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateItemAtPosition(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 61
    .line 62
    .line 63
    :cond_3
    return-void
.end method

.method public final p(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lo7/B;->b:Landroidx/lifecycle/C;

    .line 2
    .line 3
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lo7/B$b;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, p0, p1, v2}, Lo7/B$b;-><init>(Lo7/B;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    iget-object p0, p0, Lo7/B;->j:Lo7/D;

    .line 15
    .line 16
    invoke-static {v0, p0, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method
