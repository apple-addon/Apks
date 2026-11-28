.class public final Lcom/apple/android/music/common/G;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic a:I


# direct methods
.method public static a(Lcom/apple/android/music/common/b;ILq8/G0$c;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)Lad/h;
    .locals 8

    .line 1
    new-instance v0, Lad/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lad/h;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/common/b;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lad/a;->B(Landroid/content/res/Resources$Theme;)Lad/a;

    .line 15
    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Lcom/apple/android/music/common/b;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, p1}, Landroid/content/res/Resources$Theme;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, p0}, Lad/a;->j(Landroid/graphics/drawable/Drawable;)Lad/a;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    move-object v0, p0

    .line 36
    check-cast v0, Lad/h;

    .line 37
    .line 38
    :cond_0
    const/4 p0, 0x1

    .line 39
    if-eqz p2, :cond_3

    .line 40
    .line 41
    sget-object p1, Lcom/apple/android/music/common/G$a;->a:[I

    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    aget p1, p1, p2

    .line 48
    .line 49
    if-eq p1, p0, :cond_2

    .line 50
    .line 51
    const/4 p2, 0x2

    .line 52
    if-eq p1, p2, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-instance p1, Lcom/apple/android/music/utils/s0;

    .line 56
    .line 57
    invoke-static {}, Lcom/apple/android/music/utils/f1;->f()Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    invoke-direct {p1, p2}, Lcom/apple/android/music/utils/s0;-><init>(Z)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p1}, Lad/a;->D(LIc/m;)Lad/a;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    move-object v0, p1

    .line 69
    check-cast v0, Lad/h;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    new-instance p1, Lcom/apple/android/music/utils/k0;

    .line 73
    .line 74
    invoke-static {}, Lcom/apple/android/music/utils/f1;->f()Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    invoke-direct {p1, p2}, Lcom/apple/android/music/utils/k0;-><init>(Z)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, p1}, Lad/a;->D(LIc/m;)Lad/a;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    move-object v0, p1

    .line 86
    check-cast v0, Lad/h;

    .line 87
    .line 88
    :cond_3
    :goto_0
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 93
    .line 94
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-nez p1, :cond_6

    .line 103
    .line 104
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 116
    .line 117
    .line 118
    move-result-wide v1

    .line 119
    iget-object p1, p1, Lgc/d;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 120
    .line 121
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    check-cast v3, Lgc/d$c;

    .line 126
    .line 127
    if-eqz v3, :cond_4

    .line 128
    .line 129
    iget-wide v4, v3, Lgc/d$c;->b:J

    .line 130
    .line 131
    sub-long v4, v1, v4

    .line 132
    .line 133
    const-wide/16 v6, 0x3e8

    .line 134
    .line 135
    cmp-long v4, v4, v6

    .line 136
    .line 137
    if-gez v4, :cond_4

    .line 138
    .line 139
    iget-boolean p1, v3, Lgc/d$c;->a:Z

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_4
    invoke-static {p2}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 143
    .line 144
    .line 145
    move-result p2

    .line 146
    new-instance v3, Lgc/d$c;

    .line 147
    .line 148
    invoke-direct {v3, v1, v2, p2}, Lgc/d$c;-><init>(JZ)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    move p1, p2

    .line 155
    :goto_1
    if-eqz p1, :cond_6

    .line 156
    .line 157
    sget-object p1, Li7/a;->a:Ljava/io/File;

    .line 158
    .line 159
    if-eqz p4, :cond_5

    .line 160
    .line 161
    const-string p1, "https:"

    .line 162
    .line 163
    invoke-virtual {p4, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-eqz p1, :cond_5

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_5
    const/4 p0, 0x0

    .line 171
    :goto_2
    if-eqz p0, :cond_6

    .line 172
    .line 173
    invoke-virtual {v0}, Lad/a;->o()Lad/a;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    move-object v0, p0

    .line 178
    check-cast v0, Lad/h;

    .line 179
    .line 180
    :cond_6
    instance-of p0, p3, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 181
    .line 182
    if-eqz p0, :cond_7

    .line 183
    .line 184
    move-object p0, p3

    .line 185
    check-cast p0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    if-eqz p1, :cond_7

    .line 192
    .line 193
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isHasCloudArtwork()Z

    .line 194
    .line 195
    .line 196
    move-result p0

    .line 197
    if-eqz p0, :cond_7

    .line 198
    .line 199
    new-instance p0, Ldd/d;

    .line 200
    .line 201
    sget-object p1, Li7/j;->INSTANCE:Li7/j;

    .line 202
    .line 203
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 204
    .line 205
    .line 206
    move-result-wide p2

    .line 207
    invoke-virtual {p1, p2, p3}, Li7/j;->r(J)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-direct {p0, p1}, Ldd/d;-><init>(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, p0}, Lad/a;->z(LIc/f;)Lad/a;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    check-cast p0, Lad/h;

    .line 219
    .line 220
    return-object p0

    .line 221
    :cond_7
    return-object v0
.end method

.method public static b(I)Lj7/a;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x6

    .line 8
    if-eq p0, v0, :cond_1

    .line 9
    .line 10
    const/16 v0, 0x9

    .line 11
    .line 12
    if-eq p0, v0, :cond_1

    .line 13
    .line 14
    const/16 v0, 0xe

    .line 15
    .line 16
    if-eq p0, v0, :cond_2

    .line 17
    .line 18
    const/16 v0, 0x1b

    .line 19
    .line 20
    if-eq p0, v0, :cond_2

    .line 21
    .line 22
    const/16 v0, 0x1e

    .line 23
    .line 24
    if-eq p0, v0, :cond_0

    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    return-object p0

    .line 28
    :cond_0
    sget-object p0, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    sget-object p0, Lj7/a;->SQUARE_CENTER_CROP:Lj7/a;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    sget-object p0, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 35
    .line 36
    return-object p0
.end method

.method public static c(LM6/d;Ljava/lang/String;)LMh/l;
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/library/a;->q(Ljava/util/List;)Lzh/m;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Lcom/apple/android/music/common/F;

    .line 40
    .line 41
    invoke-direct {v2, p0, v0, p1}, Lcom/apple/android/music/common/F;-><init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/io/Serializable;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_0
    invoke-static {}, LC3/k;->e()V

    .line 50
    .line 51
    .line 52
    return-object v1
.end method

.method public static d(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 3

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 2
    .line 3
    const-string v1, "error url"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    return v0

    .line 30
    :cond_1
    if-eqz p0, :cond_2

    .line 31
    .line 32
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    const/16 v1, 0x2b

    .line 37
    .line 38
    if-ne p0, v1, :cond_2

    .line 39
    .line 40
    return v0

    .line 41
    :cond_2
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public static e(Lcom/apple/android/music/common/b;[Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILq8/G0$c;)V
    .locals 5

    .line 1
    invoke-interface {p0, p3}, Lcom/apple/android/music/common/b;->setPlaceholderId(I)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p3, p4, p2, v0}, Lcom/apple/android/music/common/G;->a(Lcom/apple/android/music/common/b;ILq8/G0$c;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)Lad/h;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p4, Lad/h;

    .line 13
    .line 14
    invoke-direct {p4}, Lad/h;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p4, p3}, Lad/a;->i(I)Lad/a;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    check-cast p3, Lad/h;

    .line 22
    .line 23
    :goto_0
    if-eqz p2, :cond_1

    .line 24
    .line 25
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isFolder()Z

    .line 26
    .line 27
    .line 28
    move-result p4

    .line 29
    if-eqz p4, :cond_1

    .line 30
    .line 31
    invoke-interface {p0}, Lcom/apple/android/music/common/b;->e()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    if-eqz p1, :cond_2

    .line 36
    .line 37
    array-length p4, p1

    .line 38
    if-lez p4, :cond_2

    .line 39
    .line 40
    invoke-interface {p0, p3, p1}, Lcom/apple/android/music/common/b;->g(Lad/h;[Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    if-eqz p2, :cond_5

    .line 45
    .line 46
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 47
    .line 48
    .line 49
    move-result-wide v1

    .line 50
    const-wide/16 v3, 0x0

    .line 51
    .line 52
    cmp-long p1, v1, v3

    .line 53
    .line 54
    if-eqz p1, :cond_5

    .line 55
    .line 56
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    array-length p1, p1

    .line 67
    if-lez p1, :cond_3

    .line 68
    .line 69
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-interface {p0, p3, p1}, Lcom/apple/android/music/common/b;->g(Lad/h;[Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-nez p1, :cond_4

    .line 92
    .line 93
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-interface {p0, p3, v0, p1}, Lcom/apple/android/music/common/b;->h(Lad/h;Lj7/a;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_4
    sget-object p0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 102
    .line 103
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    sget-object p1, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 107
    .line 108
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/common/N;->y(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_5
    invoke-interface {p0}, Lcom/apple/android/music/common/b;->e()V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public static f(Lq8/w0;Lcom/apple/android/music/common/b;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILj7/a;Lq8/G0$c;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    invoke-interface {v1}, Lcom/apple/android/music/common/b;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v7

    .line 17
    if-nez p7, :cond_0

    .line 18
    .line 19
    sget-object v8, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object/from16 v8, p7

    .line 23
    .line 24
    :goto_0
    invoke-static {v3}, Lcom/apple/android/music/common/G;->d(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 25
    .line 26
    .line 27
    move-result v9

    .line 28
    if-nez v9, :cond_2

    .line 29
    .line 30
    if-nez v3, :cond_1

    .line 31
    .line 32
    const-string v9, "error url"

    .line 33
    .line 34
    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v9

    .line 38
    if-eqz v9, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v9, v5

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    :goto_1
    move v9, v6

    .line 44
    :goto_2
    if-eqz v4, :cond_3

    .line 45
    .line 46
    invoke-interface {v1, v4}, Lcom/apple/android/music/common/b;->setPlaceholderId(I)V

    .line 47
    .line 48
    .line 49
    :cond_3
    const/4 v10, 0x0

    .line 50
    if-eqz v3, :cond_4

    .line 51
    .line 52
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlCacheKey()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v11

    .line 56
    goto :goto_3

    .line 57
    :cond_4
    move-object v11, v10

    .line 58
    :goto_3
    if-eqz v2, :cond_5

    .line 59
    .line 60
    if-eqz v11, :cond_5

    .line 61
    .line 62
    :try_start_0
    sget-object v12, Li7/j;->INSTANCE:Li7/j;

    .line 63
    .line 64
    invoke-virtual {v12, v11}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v11
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    if-nez v11, :cond_5

    .line 69
    .line 70
    move v11, v6

    .line 71
    goto :goto_4

    .line 72
    :catch_0
    :cond_5
    move v11, v5

    .line 73
    :goto_4
    if-eqz v9, :cond_6

    .line 74
    .line 75
    move-object v0, v1

    .line 76
    check-cast v0, Landroid/view/View;

    .line 77
    .line 78
    invoke-virtual {v0, v6}, Landroid/view/View;->setClipToOutline(Z)V

    .line 79
    .line 80
    .line 81
    sget-object v0, Landroid/widget/ImageView$ScaleType;->FIT_XY:Landroid/widget/ImageView$ScaleType;

    .line 82
    .line 83
    invoke-interface {v1, v0}, Lcom/apple/android/music/common/b;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 84
    .line 85
    .line 86
    if-eqz v4, :cond_13

    .line 87
    .line 88
    invoke-virtual {v7, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-interface {v1, v0}, Lcom/apple/android/music/common/b;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_6

    .line 96
    .line 97
    :cond_6
    const v9, 0x7f06002e

    .line 98
    .line 99
    .line 100
    const/4 v12, -0x1

    .line 101
    if-eqz v2, :cond_c

    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 104
    .line 105
    .line 106
    move-result v13

    .line 107
    if-nez v13, :cond_c

    .line 108
    .line 109
    if-nez v11, :cond_c

    .line 110
    .line 111
    if-nez p5, :cond_8

    .line 112
    .line 113
    if-eqz v3, :cond_8

    .line 114
    .line 115
    if-eqz v0, :cond_7

    .line 116
    .line 117
    invoke-interface {v0, v3}, Lq8/w0;->k(Lcom/apple/android/music/model/CollectionItemView;)Lj7/a;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    goto :goto_5

    .line 122
    :cond_7
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    invoke-static {v0}, Lcom/apple/android/music/common/G;->b(I)Lj7/a;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    goto :goto_5

    .line 131
    :cond_8
    move-object/from16 v0, p5

    .line 132
    .line 133
    :goto_5
    if-eqz v3, :cond_a

    .line 134
    .line 135
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    if-eqz v5, :cond_a

    .line 140
    .line 141
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-static {v5}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    if-ne v6, v12, :cond_9

    .line 150
    .line 151
    invoke-virtual {v7, v9}, Landroid/content/Context;->getColor(I)I

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    int-to-long v5, v5

    .line 156
    invoke-static {v5, v6}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    :cond_9
    invoke-interface {v1, v5}, Lcom/apple/android/music/common/b;->setBackgroundColor(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    :cond_a
    move-object/from16 v5, p6

    .line 164
    .line 165
    invoke-static {v1, v4, v5, v3, v2}, Lcom/apple/android/music/common/G;->a(Lcom/apple/android/music/common/b;ILq8/G0$c;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)Lad/h;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    if-eqz v3, :cond_b

    .line 170
    .line 171
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlCacheKey()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    if-eqz v5, :cond_b

    .line 176
    .line 177
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlCacheKey()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-interface {v1, v4, v0, v2, v3}, Lcom/apple/android/music/common/b;->f(Lad/h;Lj7/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    goto/16 :goto_6

    .line 185
    .line 186
    :cond_b
    invoke-interface {v1, v4, v0, v2}, Lcom/apple/android/music/common/b;->h(Lad/h;Lj7/a;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    goto/16 :goto_6

    .line 190
    .line 191
    :cond_c
    if-eqz v3, :cond_e

    .line 192
    .line 193
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 194
    .line 195
    .line 196
    move-result-wide v13

    .line 197
    const-wide/16 v15, 0x0

    .line 198
    .line 199
    cmp-long v0, v13, v15

    .line 200
    .line 201
    if-eqz v0, :cond_e

    .line 202
    .line 203
    if-eqz v11, :cond_d

    .line 204
    .line 205
    invoke-interface {v3, v10, v8}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 206
    .line 207
    .line 208
    :cond_d
    sget-object v0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 209
    .line 210
    invoke-virtual {v0, v3, v8}, Lcom/apple/android/music/common/N;->y(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 211
    .line 212
    .line 213
    goto/16 :goto_6

    .line 214
    .line 215
    :cond_e
    if-eqz v3, :cond_f

    .line 216
    .line 217
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-nez v0, :cond_f

    .line 222
    .line 223
    sget-object v0, Landroid/widget/ImageView$ScaleType;->FIT_XY:Landroid/widget/ImageView$ScaleType;

    .line 224
    .line 225
    invoke-interface {v1, v0}, Lcom/apple/android/music/common/b;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 226
    .line 227
    .line 228
    if-eqz v4, :cond_13

    .line 229
    .line 230
    invoke-virtual {v7, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-interface {v1, v0}, Lcom/apple/android/music/common/b;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 235
    .line 236
    .line 237
    goto :goto_6

    .line 238
    :cond_f
    instance-of v0, v1, Lcom/apple/android/music/common/CustomImageView;

    .line 239
    .line 240
    if-eqz v0, :cond_12

    .line 241
    .line 242
    move-object v0, v1

    .line 243
    check-cast v0, Lcom/apple/android/music/common/CustomImageView;

    .line 244
    .line 245
    invoke-virtual {v0}, Lcom/apple/android/music/common/CustomImageView;->getRoundedCornerRadius()F

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    const/4 v3, 0x0

    .line 250
    cmpl-float v2, v2, v3

    .line 251
    .line 252
    if-lez v2, :cond_12

    .line 253
    .line 254
    invoke-virtual {v0}, Lcom/apple/android/music/common/CustomImageView;->getBackgroundColor()I

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-ne v1, v12, :cond_10

    .line 259
    .line 260
    invoke-virtual {v7, v9}, Landroid/content/Context;->getColor(I)I

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    int-to-long v1, v1

    .line 265
    invoke-static {v1, v2}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    :cond_10
    if-nez v4, :cond_11

    .line 273
    .line 274
    goto :goto_6

    .line 275
    :cond_11
    invoke-static {v7}, Lcom/bumptech/glide/c;->d(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    invoke-virtual {v1, v2}, Lcom/bumptech/glide/l;->r(Ljava/lang/Integer;)Lcom/bumptech/glide/k;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    new-instance v2, Lad/h;

    .line 288
    .line 289
    invoke-direct {v2}, Lad/h;-><init>()V

    .line 290
    .line 291
    .line 292
    new-instance v3, LRc/r;

    .line 293
    .line 294
    invoke-direct {v3}, LRc/f;-><init>()V

    .line 295
    .line 296
    .line 297
    new-instance v4, LRc/z;

    .line 298
    .line 299
    invoke-virtual {v0}, Lcom/apple/android/music/common/CustomImageView;->getRoundedCornerRadius()F

    .line 300
    .line 301
    .line 302
    move-result v7

    .line 303
    float-to-int v7, v7

    .line 304
    invoke-direct {v4, v7}, LRc/z;-><init>(I)V

    .line 305
    .line 306
    .line 307
    const/4 v7, 0x2

    .line 308
    new-array v7, v7, [LIc/m;

    .line 309
    .line 310
    aput-object v3, v7, v5

    .line 311
    .line 312
    aput-object v4, v7, v6

    .line 313
    .line 314
    new-instance v3, LIc/g;

    .line 315
    .line 316
    invoke-direct {v3, v7}, LIc/g;-><init>([LIc/m;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v2, v3, v6}, Lad/a;->E(LIc/m;Z)Lad/a;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-virtual {v1, v2}, Lcom/bumptech/glide/k;->J(Lad/a;)Lcom/bumptech/glide/k;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/k;->O(Landroid/widget/ImageView;)V

    .line 328
    .line 329
    .line 330
    goto :goto_6

    .line 331
    :cond_12
    if-eqz v4, :cond_13

    .line 332
    .line 333
    invoke-virtual {v7, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    sget-object v2, Landroid/widget/ImageView$ScaleType;->FIT_XY:Landroid/widget/ImageView$ScaleType;

    .line 338
    .line 339
    invoke-interface {v1, v2}, Lcom/apple/android/music/common/b;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 340
    .line 341
    .line 342
    invoke-interface {v1, v0}, Lcom/apple/android/music/common/b;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 343
    .line 344
    .line 345
    :cond_13
    :goto_6
    return-void
.end method
