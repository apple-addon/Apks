.class public final Ld9/f;
.super Landroidx/fragment/app/P;
.source "MusicApp"


# instance fields
.field public i:Lcom/apple/android/music/common/w0;

.field public j:Lcom/apple/android/music/common/fragment/a;

.field public k:Lcom/apple/android/music/library/model/LibraryState;

.field public l:LJ9/a;

.field public m:I

.field public n:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/fragment/app/o;",
            ">;"
        }
    .end annotation
.end field


# virtual methods
.method public final a(ILjava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ld9/f;->n:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->remove(I)V

    .line 4
    .line 5
    .line 6
    check-cast p2, Landroidx/fragment/app/o;

    .line 7
    .line 8
    iget-object v0, p0, Landroidx/fragment/app/P;->d:Landroidx/fragment/app/a;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/fragment/app/P;->c:Landroidx/fragment/app/G;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    new-instance v0, Landroidx/fragment/app/a;

    .line 18
    .line 19
    invoke-direct {v0, v1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Landroidx/fragment/app/P;->d:Landroidx/fragment/app/a;

    .line 23
    .line 24
    :cond_0
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/P;->e:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x0

    .line 31
    if-gt v2, p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-virtual {p2}, Landroidx/fragment/app/o;->isAdded()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v1, p2}, Landroidx/fragment/app/G;->d0(Landroidx/fragment/app/o;)Landroidx/fragment/app/o$n;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move-object v1, v3

    .line 49
    :goto_1
    invoke-virtual {v0, p1, v1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Landroidx/fragment/app/P;->f:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v0, p1, v3}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Landroidx/fragment/app/P;->d:Landroidx/fragment/app/a;

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Landroidx/fragment/app/a;->m(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Landroidx/fragment/app/P;->g:Landroidx/fragment/app/o;

    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroidx/fragment/app/o;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    iput-object v3, p0, Landroidx/fragment/app/P;->g:Landroidx/fragment/app/o;

    .line 71
    .line 72
    :cond_3
    return-void
.end method

.method public final c()I
    .locals 1

    .line 1
    iget-object v0, p0, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final d(Ljava/lang/Object;)I
    .locals 6

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 7
    .line 8
    iget-object v0, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getAdapterPosition()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/library/fragments/Y;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    check-cast p1, Lcom/apple/android/music/library/fragments/Y;

    .line 26
    .line 27
    iget-object v0, p1, Lcom/apple/android/music/library/fragments/Y;->x:Ljava/lang/String;

    .line 28
    .line 29
    iget p1, p1, Lcom/apple/android/music/library/fragments/Y;->y:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    instance-of p1, p1, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    return v1

    .line 37
    :cond_2
    const-string v0, ""

    .line 38
    .line 39
    move p1, v1

    .line 40
    :goto_0
    iget-object v2, p0, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    const/4 v3, 0x0

    .line 47
    :goto_1
    if-ge v3, v2, :cond_4

    .line 48
    .line 49
    iget-object v4, p0, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 50
    .line 51
    invoke-virtual {v4, v3}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    instance-of v5, v4, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 56
    .line 57
    if-eqz v5, :cond_3

    .line 58
    .line 59
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_3

    .line 68
    .line 69
    if-ne v3, p1, :cond_3

    .line 70
    .line 71
    return v1

    .line 72
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    const/4 p0, -0x2

    .line 76
    return p0
.end method

.method public final e(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final f(Landroidx/viewpager/widget/ViewPager;I)Landroidx/fragment/app/o;
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/P;->f:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    const-string v4, "intent_key_library_downloaded_music"

    .line 10
    .line 11
    if-le v1, p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/fragment/app/o;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto/16 :goto_5

    .line 22
    .line 23
    :cond_0
    iget-object v1, p0, Landroidx/fragment/app/P;->d:Landroidx/fragment/app/a;

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    iget-object v1, p0, Landroidx/fragment/app/P;->c:Landroidx/fragment/app/G;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    new-instance v5, Landroidx/fragment/app/a;

    .line 33
    .line 34
    invoke-direct {v5, v1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 35
    .line 36
    .line 37
    iput-object v5, p0, Landroidx/fragment/app/P;->d:Landroidx/fragment/app/a;

    .line 38
    .line 39
    :cond_1
    new-instance v1, Landroid/os/Bundle;

    .line 40
    .line 41
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 42
    .line 43
    .line 44
    iget-object v5, p0, Ld9/f;->k:Lcom/apple/android/music/library/model/LibraryState;

    .line 45
    .line 46
    sget-object v6, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 47
    .line 48
    const-string v7, "intent_key_library_add_music"

    .line 49
    .line 50
    if-eq v5, v6, :cond_2

    .line 51
    .line 52
    sget-object v6, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 53
    .line 54
    if-ne v5, v6, :cond_3

    .line 55
    .line 56
    :cond_2
    invoke-virtual {v1, v7, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 57
    .line 58
    .line 59
    :cond_3
    iget-object v5, p0, Ld9/f;->k:Lcom/apple/android/music/library/model/LibraryState;

    .line 60
    .line 61
    sget-object v6, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 62
    .line 63
    if-eq v5, v6, :cond_5

    .line 64
    .line 65
    sget-object v6, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 66
    .line 67
    if-ne v5, v6, :cond_4

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    invoke-virtual {v1, v4, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_5
    :goto_0
    invoke-virtual {v1, v4, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 75
    .line 76
    .line 77
    :goto_1
    iget-object v5, p0, Ld9/f;->l:LJ9/a;

    .line 78
    .line 79
    if-eqz v5, :cond_6

    .line 80
    .line 81
    invoke-virtual {v1, v7, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 82
    .line 83
    .line 84
    const-string v5, "intent_key_playlist_track_count"

    .line 85
    .line 86
    iget v6, p0, Ld9/f;->m:I

    .line 87
    .line 88
    invoke-virtual {v1, v5, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 89
    .line 90
    .line 91
    :cond_6
    const-string v5, "num"

    .line 92
    .line 93
    invoke-virtual {v1, v5, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 94
    .line 95
    .line 96
    if-nez p2, :cond_7

    .line 97
    .line 98
    new-instance v5, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 99
    .line 100
    invoke-direct {v5}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5, v1}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 104
    .line 105
    .line 106
    :goto_2
    move-object v1, v5

    .line 107
    goto :goto_3

    .line 108
    :cond_7
    iget-object v5, p0, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 109
    .line 110
    invoke-virtual {v5, p2}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getPosition()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    const-string v7, "intent_key_library_detail_title"

    .line 119
    .line 120
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    invoke-virtual {v1, v7, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const-string v5, "intent_key_library_detail_pagetype_position"

    .line 128
    .line 129
    invoke-virtual {v1, v5, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 130
    .line 131
    .line 132
    sget-object v5, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 133
    .line 134
    invoke-virtual {v5}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    if-ne v6, v5, :cond_8

    .line 139
    .line 140
    new-instance v5, Lcom/apple/android/music/library/fragments/Y;

    .line 141
    .line 142
    invoke-direct {v5}, Lcom/apple/android/music/library/fragments/Y;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v5, v1}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_8
    new-instance v5, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 150
    .line 151
    invoke-direct {v5}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;-><init>()V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v5, v1}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :goto_3
    iget-object v5, p0, Landroidx/fragment/app/P;->e:Ljava/util/ArrayList;

    .line 159
    .line 160
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    if-le v6, p2, :cond_9

    .line 165
    .line 166
    invoke-virtual {v5, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    check-cast v5, Landroidx/fragment/app/o$n;

    .line 171
    .line 172
    if-eqz v5, :cond_9

    .line 173
    .line 174
    invoke-virtual {v1, v5}, Landroidx/fragment/app/o;->setInitialSavedState(Landroidx/fragment/app/o$n;)V

    .line 175
    .line 176
    .line 177
    :cond_9
    :goto_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    const/4 v6, 0x0

    .line 182
    if-gt v5, p2, :cond_a

    .line 183
    .line 184
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_a
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->setMenuVisibility(Z)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->setUserVisibleHint(Z)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0, p2, v1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    iget-object v0, p0, Landroidx/fragment/app/P;->d:Landroidx/fragment/app/a;

    .line 198
    .line 199
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    invoke-virtual {v0, p1, v1, v6, v3}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 204
    .line 205
    .line 206
    :goto_5
    iget-object p1, p0, Ld9/f;->n:Landroid/util/SparseArray;

    .line 207
    .line 208
    invoke-virtual {p1, p2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    iget-object p0, p0, Ld9/f;->k:Lcom/apple/android/music/library/model/LibraryState;

    .line 216
    .line 217
    sget-object p2, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 218
    .line 219
    if-eq p0, p2, :cond_c

    .line 220
    .line 221
    sget-object p2, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 222
    .line 223
    if-ne p0, p2, :cond_b

    .line 224
    .line 225
    goto :goto_6

    .line 226
    :cond_b
    invoke-virtual {p1, v4, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 227
    .line 228
    .line 229
    return-object v1

    .line 230
    :cond_c
    :goto_6
    invoke-virtual {p1, v4, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 231
    .line 232
    .line 233
    return-object v1
.end method

.method public final j(Ljava/lang/Object;)V
    .locals 3

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Landroidx/fragment/app/o;

    .line 3
    .line 4
    iget-object v1, p0, Landroidx/fragment/app/P;->g:Landroidx/fragment/app/o;

    .line 5
    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->setMenuVisibility(Z)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Landroidx/fragment/app/P;->g:Landroidx/fragment/app/o;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->setUserVisibleHint(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->setMenuVisibility(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->setUserVisibleHint(Z)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Landroidx/fragment/app/P;->g:Landroidx/fragment/app/o;

    .line 27
    .line 28
    :cond_1
    instance-of v0, p1, Lcom/apple/android/music/common/fragment/a;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    check-cast p1, Lcom/apple/android/music/common/fragment/a;

    .line 33
    .line 34
    iput-object p1, p0, Ld9/f;->j:Lcom/apple/android/music/common/fragment/a;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    iput-object p1, p0, Ld9/f;->j:Lcom/apple/android/music/common/fragment/a;

    .line 39
    .line 40
    return-void
.end method

.method public final l(Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 5

    .line 1
    iput-object p1, p0, Ld9/f;->k:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    move v0, p1

    .line 5
    :goto_0
    invoke-virtual {p0}, Ld9/f;->c()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_3

    .line 10
    .line 11
    iget-object v1, p0, Ld9/f;->n:Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/fragment/app/o;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v3, p0, Ld9/f;->k:Lcom/apple/android/music/library/model/LibraryState;

    .line 26
    .line 27
    sget-object v4, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 28
    .line 29
    if-eq v3, v4, :cond_1

    .line 30
    .line 31
    sget-object v4, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 32
    .line 33
    if-ne v3, v4, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    move v3, p1

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    :goto_1
    const/4 v3, 0x1

    .line 39
    :goto_2
    const-string v4, "intent_key_library_downloaded_music"

    .line 40
    .line 41
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    return-void
.end method
