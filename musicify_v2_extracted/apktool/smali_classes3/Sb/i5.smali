.class public final LSb/i5;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/i5$a;
    }
.end annotation


# static fields
.field public static final o:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lt8/d;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lz0/A0;

.field public final b:Lz0/z0;

.field public final c:Lz0/C0;

.field public final d:Lz0/C0;

.field public final e:Lz0/C0;

.field public f:LSb/l5;

.field public volatile g:Z

.field public volatile h:J

.field public i:LUj/d;

.field public j:LNj/J0;

.field public k:LNj/J0;

.field public l:LNj/J0;

.field public m:Landroid/os/Handler;

.field public n:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lt8/d;->SERVICE_CANCEL_ALL:Lt8/d;

    .line 2
    .line 3
    sget-object v1, Lt8/d;->SERVICE_COMPLETE_ALL:Lt8/d;

    .line 4
    .line 5
    sget-object v2, Lt8/d;->SERVICE_OUT_OF_STORAGE:Lt8/d;

    .line 6
    .line 7
    sget-object v3, Lt8/d;->SERVICE_PAUSED:Lt8/d;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lt8/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, LSb/i5;->o:Ljava/util/Set;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lz0/A0;

    .line 5
    .line 6
    const/16 v1, 0x64

    .line 7
    .line 8
    invoke-direct {v0, v1}, Lz0/A0;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LSb/i5;->a:Lz0/A0;

    .line 12
    .line 13
    new-instance v0, Lz0/z0;

    .line 14
    .line 15
    const/high16 v1, -0x40800000    # -1.0f

    .line 16
    .line 17
    invoke-direct {v0, v1}, Lz0/z0;-><init>(F)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LSb/i5;->b:Lz0/z0;

    .line 21
    .line 22
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, LSb/i5;->c:Lz0/C0;

    .line 29
    .line 30
    const-wide/16 v0, 0x0

    .line 31
    .line 32
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, LSb/i5;->d:Lz0/C0;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, LSb/i5;->e:Lz0/C0;

    .line 48
    .line 49
    return-void
.end method

.method public static final a(LSb/i5;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    instance-of v3, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    move-object v3, v0

    .line 18
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v3, v2

    .line 22
    :goto_0
    if-nez v3, :cond_2

    .line 23
    .line 24
    instance-of v3, p2, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    move-object v3, p2

    .line 29
    check-cast v3, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object v3, v2

    .line 33
    :goto_1
    if-eqz v3, :cond_9

    .line 34
    .line 35
    new-instance v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 36
    .line 37
    invoke-direct {v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;-><init>(Lcom/apple/android/music/model/AlbumCollectionItem;)V

    .line 38
    .line 39
    .line 40
    goto :goto_5

    .line 41
    :cond_2
    move-object v2, v3

    .line 42
    goto :goto_5

    .line 43
    :cond_3
    instance-of v3, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 44
    .line 45
    if-eqz v3, :cond_6

    .line 46
    .line 47
    instance-of v3, v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 48
    .line 49
    if-eqz v3, :cond_4

    .line 50
    .line 51
    move-object v3, v0

    .line 52
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_4
    move-object v3, v2

    .line 56
    :goto_2
    if-nez v3, :cond_2

    .line 57
    .line 58
    instance-of v3, p2, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 59
    .line 60
    if-eqz v3, :cond_5

    .line 61
    .line 62
    move-object v3, p2

    .line 63
    check-cast v3, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_5
    move-object v3, v2

    .line 67
    :goto_3
    if-eqz v3, :cond_9

    .line 68
    .line 69
    new-instance v2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 70
    .line 71
    invoke-direct {v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;-><init>(Lcom/apple/android/music/model/PlaylistCollectionItem;)V

    .line 72
    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_6
    if-nez v0, :cond_8

    .line 76
    .line 77
    instance-of v3, p2, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 78
    .line 79
    if-eqz v3, :cond_7

    .line 80
    .line 81
    move-object v3, p2

    .line 82
    check-cast v3, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_7
    move-object v3, v2

    .line 86
    :goto_4
    if-eqz v3, :cond_9

    .line 87
    .line 88
    new-instance v2, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 89
    .line 90
    invoke-direct {v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(Lcom/apple/android/music/model/BasePlaybackItem;)V

    .line 91
    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_8
    move-object v2, v0

    .line 95
    :cond_9
    :goto_5
    if-nez v2, :cond_a

    .line 96
    .line 97
    if-nez v0, :cond_b

    .line 98
    .line 99
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 100
    .line 101
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 102
    .line 103
    .line 104
    move-result-wide v2

    .line 105
    invoke-direct {v0, v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;-><init>(J)V

    .line 106
    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_a
    move-object v0, v2

    .line 110
    :cond_b
    :goto_6
    if-eqz v1, :cond_c

    .line 111
    .line 112
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 113
    .line 114
    if-nez v1, :cond_c

    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_c
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 121
    .line 122
    .line 123
    move-result-wide v1

    .line 124
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 125
    .line 126
    .line 127
    const/4 v1, 0x1

    .line 128
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 129
    .line 130
    .line 131
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 136
    .line 137
    .line 138
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 139
    .line 140
    if-eqz v1, :cond_d

    .line 141
    .line 142
    instance-of v1, p2, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 143
    .line 144
    if-eqz v1, :cond_d

    .line 145
    .line 146
    move-object v1, v0

    .line 147
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 148
    .line 149
    move-object v2, p2

    .line 150
    check-cast v2, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 151
    .line 152
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    invoke-virtual {v1, v3}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setLibraryItemCount(I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getDownloadedItemCount()I

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setDownloadedItemCount(I)V

    .line 164
    .line 165
    .line 166
    :cond_d
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 170
    .line 171
    .line 172
    move-result-wide v0

    .line 173
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    iget-object v0, p0, LSb/i5;->d:Lz0/C0;

    .line 178
    .line 179
    invoke-virtual {v0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 183
    .line 184
    .line 185
    move-result-wide p1

    .line 186
    iput-wide p1, p0, LSb/i5;->h:J

    .line 187
    .line 188
    return-void
.end method

.method public static final b(LSb/i5;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p2, LSb/n5;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LSb/n5;

    .line 7
    .line 8
    iget v1, v0, LSb/n5;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LSb/n5;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LSb/n5;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LSb/n5;-><init>(LSb/i5;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LSb/n5;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LSb/n5;->f:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const-wide/16 v5, 0x0

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-object p2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    iget-object p0, v0, LSb/n5;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 55
    .line 56
    iget-object p1, v0, LSb/n5;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    iget-object v2, v0, LSb/n5;->a:LSb/i5;

    .line 59
    .line 60
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    move-object v10, p2

    .line 64
    move-object p2, p0

    .line 65
    move-object p0, v2

    .line 66
    move-object v2, v10

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    new-instance p2, Landroid/os/Bundle;

    .line 72
    .line 73
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 74
    .line 75
    .line 76
    const/4 v2, 0x0

    .line 77
    invoke-virtual {p1, p2, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    instance-of v2, p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 82
    .line 83
    if-eqz v2, :cond_4

    .line 84
    .line 85
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_4
    move-object p2, v7

    .line 89
    :goto_1
    if-nez p2, :cond_5

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    return-object v7

    .line 95
    :cond_5
    iput-object p0, v0, LSb/n5;->a:LSb/i5;

    .line 96
    .line 97
    iput-object p1, v0, LSb/n5;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 98
    .line 99
    iput-object p2, v0, LSb/n5;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 100
    .line 101
    iput v4, v0, LSb/n5;->f:I

    .line 102
    .line 103
    invoke-virtual {p0, p2, v5, v6, v0}, LSb/i5;->i(Lcom/apple/android/music/model/BaseContentItem;JLgi/c;)Ljava/io/Serializable;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    if-ne v2, v1, :cond_6

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_6
    :goto_2
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 111
    .line 112
    if-eqz v2, :cond_7

    .line 113
    .line 114
    return-object v2

    .line 115
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-eqz p1, :cond_8

    .line 120
    .line 121
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 122
    .line 123
    .line 124
    move-result-wide v8

    .line 125
    goto :goto_3

    .line 126
    :cond_8
    move-wide v8, v5

    .line 127
    :goto_3
    cmp-long p1, v8, v5

    .line 128
    .line 129
    if-nez p1, :cond_9

    .line 130
    .line 131
    return-object v7

    .line 132
    :cond_9
    iput-object v7, v0, LSb/n5;->a:LSb/i5;

    .line 133
    .line 134
    iput-object v7, v0, LSb/n5;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 135
    .line 136
    iput-object v7, v0, LSb/n5;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 137
    .line 138
    iput v3, v0, LSb/n5;->f:I

    .line 139
    .line 140
    invoke-virtual {p0, p2, v8, v9, v0}, LSb/i5;->i(Lcom/apple/android/music/model/BaseContentItem;JLgi/c;)Ljava/io/Serializable;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    if-ne p0, v1, :cond_a

    .line 145
    .line 146
    :goto_4
    return-object v1

    .line 147
    :cond_a
    return-object p0
.end method

.method public static final c(LSb/i5;Loi/a;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object p0, p0, LSb/i5;->m:Landroid/os/Handler;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    new-instance v0, LSb/h5;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-direct {v0, p1, v1}, LSb/h5;-><init>(Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public static e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-lez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-nez v0, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    return-object v0

    .line 19
    :cond_2
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 13

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x4

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x2

    .line 7
    const/4 v5, 0x0

    .line 8
    if-eqz v0, :cond_14

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v6, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 17
    .line 18
    if-eqz v6, :cond_0

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v6, v5

    .line 32
    :goto_1
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getDownloadedItemCount()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move v0, v5

    .line 40
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    if-eqz v7, :cond_3

    .line 45
    .line 46
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    if-eqz v7, :cond_3

    .line 51
    .line 52
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    move v7, v5

    .line 58
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    if-eqz v8, :cond_4

    .line 63
    .line 64
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    goto :goto_4

    .line 69
    :cond_4
    move v8, v5

    .line 70
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    if-eqz v9, :cond_5

    .line 75
    .line 76
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 77
    .line 78
    .line 79
    move-result v9

    .line 80
    if-ne v9, v4, :cond_5

    .line 81
    .line 82
    move v9, v3

    .line 83
    goto :goto_5

    .line 84
    :cond_5
    move v9, v5

    .line 85
    :goto_5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 86
    .line 87
    .line 88
    move-result-object v10

    .line 89
    if-eqz v10, :cond_6

    .line 90
    .line 91
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    if-ne v10, v2, :cond_6

    .line 96
    .line 97
    move v10, v3

    .line 98
    goto :goto_6

    .line 99
    :cond_6
    move v10, v5

    .line 100
    :goto_6
    if-nez v8, :cond_8

    .line 101
    .line 102
    if-lez v6, :cond_7

    .line 103
    .line 104
    if-lez v0, :cond_7

    .line 105
    .line 106
    if-ne v6, v0, :cond_7

    .line 107
    .line 108
    if-ge v6, v7, :cond_7

    .line 109
    .line 110
    goto :goto_7

    .line 111
    :cond_7
    move v11, v5

    .line 112
    goto :goto_8

    .line 113
    :cond_8
    :goto_7
    move v11, v3

    .line 114
    :goto_8
    if-nez v8, :cond_a

    .line 115
    .line 116
    if-lez v0, :cond_9

    .line 117
    .line 118
    if-ne v0, v7, :cond_9

    .line 119
    .line 120
    if-ne v6, v7, :cond_9

    .line 121
    .line 122
    goto :goto_9

    .line 123
    :cond_9
    move v0, v5

    .line 124
    goto :goto_a

    .line 125
    :cond_a
    :goto_9
    move v0, v3

    .line 126
    :goto_a
    sget-object v8, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 127
    .line 128
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    invoke-static {p1, v5}, Lcom/apple/android/music/download/controller/a;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-lez v6, :cond_b

    .line 136
    .line 137
    if-lez v7, :cond_b

    .line 138
    .line 139
    if-ge v6, v7, :cond_b

    .line 140
    .line 141
    move v12, v3

    .line 142
    goto :goto_b

    .line 143
    :cond_b
    move v12, v5

    .line 144
    :goto_b
    if-lez v6, :cond_c

    .line 145
    .line 146
    if-lez v7, :cond_c

    .line 147
    .line 148
    if-ne v6, v7, :cond_c

    .line 149
    .line 150
    move v6, v3

    .line 151
    goto :goto_c

    .line 152
    :cond_c
    move v6, v5

    .line 153
    :goto_c
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    if-eqz p1, :cond_d

    .line 158
    .line 159
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    if-ne p1, v3, :cond_d

    .line 164
    .line 165
    move p1, v3

    .line 166
    goto :goto_d

    .line 167
    :cond_d
    move p1, v5

    .line 168
    :goto_d
    if-nez v0, :cond_13

    .line 169
    .line 170
    if-nez v11, :cond_13

    .line 171
    .line 172
    if-eqz v8, :cond_e

    .line 173
    .line 174
    goto :goto_f

    .line 175
    :cond_e
    if-eqz v9, :cond_f

    .line 176
    .line 177
    move v1, v4

    .line 178
    goto :goto_f

    .line 179
    :cond_f
    if-nez v12, :cond_12

    .line 180
    .line 181
    if-nez v6, :cond_12

    .line 182
    .line 183
    if-eqz p1, :cond_10

    .line 184
    .line 185
    goto :goto_e

    .line 186
    :cond_10
    if-eqz v10, :cond_11

    .line 187
    .line 188
    move v1, v2

    .line 189
    goto :goto_f

    .line 190
    :cond_11
    move v1, v5

    .line 191
    goto :goto_f

    .line 192
    :cond_12
    :goto_e
    move v1, v3

    .line 193
    :cond_13
    :goto_f
    invoke-virtual {p0, v1, v5}, LSb/i5;->l(IZ)V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_14
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 198
    .line 199
    if-eqz v0, :cond_1c

    .line 200
    .line 201
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 202
    .line 203
    sget-object v0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 204
    .line 205
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->o(Lcom/apple/android/music/mediaapi/models/Playlist;)Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 213
    .line 214
    .line 215
    move-result-object v6

    .line 216
    if-eqz v6, :cond_15

    .line 217
    .line 218
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 219
    .line 220
    .line 221
    move-result v6

    .line 222
    if-ne v6, v4, :cond_15

    .line 223
    .line 224
    move v6, v3

    .line 225
    goto :goto_10

    .line 226
    :cond_15
    move v6, v5

    .line 227
    :goto_10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    if-eqz v7, :cond_16

    .line 232
    .line 233
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 234
    .line 235
    .line 236
    move-result v7

    .line 237
    if-ne v7, v3, :cond_16

    .line 238
    .line 239
    move v7, v3

    .line 240
    goto :goto_11

    .line 241
    :cond_16
    move v7, v5

    .line 242
    :goto_11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    if-eqz p1, :cond_17

    .line 247
    .line 248
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 249
    .line 250
    .line 251
    move-result p1

    .line 252
    if-ne p1, v2, :cond_17

    .line 253
    .line 254
    move p1, v3

    .line 255
    goto :goto_12

    .line 256
    :cond_17
    move p1, v5

    .line 257
    :goto_12
    if-eqz v0, :cond_18

    .line 258
    .line 259
    goto :goto_13

    .line 260
    :cond_18
    if-eqz v6, :cond_19

    .line 261
    .line 262
    move v1, v4

    .line 263
    goto :goto_13

    .line 264
    :cond_19
    if-eqz v7, :cond_1a

    .line 265
    .line 266
    move v1, v3

    .line 267
    goto :goto_13

    .line 268
    :cond_1a
    if-eqz p1, :cond_1b

    .line 269
    .line 270
    move v1, v2

    .line 271
    goto :goto_13

    .line 272
    :cond_1b
    move v1, v5

    .line 273
    :goto_13
    invoke-virtual {p0, v1, v5}, LSb/i5;->l(IZ)V

    .line 274
    .line 275
    .line 276
    return-void

    .line 277
    :cond_1c
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 278
    .line 279
    if-eqz v0, :cond_1d

    .line 280
    .line 281
    iget-boolean v0, p0, LSb/i5;->n:Z

    .line 282
    .line 283
    if-eqz v0, :cond_1d

    .line 284
    .line 285
    invoke-virtual {p0, p1}, LSb/i5;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :cond_1d
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Movie;

    .line 290
    .line 291
    if-eqz v0, :cond_1e

    .line 292
    .line 293
    iget-boolean v0, p0, LSb/i5;->n:Z

    .line 294
    .line 295
    if-eqz v0, :cond_1e

    .line 296
    .line 297
    invoke-virtual {p0, p1}, LSb/i5;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 298
    .line 299
    .line 300
    return-void

    .line 301
    :cond_1e
    sget-object v0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 302
    .line 303
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 307
    .line 308
    .line 309
    move-result p1

    .line 310
    invoke-virtual {p0, p1, v5}, LSb/i5;->l(IZ)V

    .line 311
    .line 312
    .line 313
    return-void
.end method

.method public final f()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, LSb/i5;->e:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    return-object p0
.end method

.method public final g(LE9/b;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCollectionPersistentId()Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    const-wide/16 v3, 0x0

    .line 21
    .line 22
    cmp-long v1, v1, v3

    .line 23
    .line 24
    if-eqz v1, :cond_3

    .line 25
    .line 26
    :goto_0
    iget-wide v1, p1, LE9/b;->b:J

    .line 27
    .line 28
    if-nez p0, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 32
    .line 33
    .line 34
    move-result-wide p0

    .line 35
    cmp-long p0, v1, p0

    .line 36
    .line 37
    if-nez p0, :cond_3

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_3
    :goto_1
    return v0
.end method

.method public final h(LE9/b;)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    iget-wide v1, p1, LE9/b;->b:J

    .line 10
    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    cmp-long v3, v1, v3

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    if-eqz v3, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 26
    .line 27
    .line 28
    move-result-wide v5

    .line 29
    cmp-long v1, v1, v5

    .line 30
    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    return v4

    .line 34
    :cond_2
    :goto_0
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 35
    .line 36
    if-nez p1, :cond_3

    .line 37
    .line 38
    return v0

    .line 39
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_6

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_6

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-eqz p0, :cond_4

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    goto :goto_1

    .line 70
    :cond_4
    const/4 p0, 0x0

    .line 71
    :goto_1
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_5

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_5
    return v0

    .line 79
    :cond_6
    :goto_2
    return v4
.end method

.method public final i(Lcom/apple/android/music/model/BaseContentItem;JLgi/c;)Ljava/io/Serializable;
    .locals 4

    .line 1
    instance-of v0, p4, LSb/m5;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LSb/m5;

    .line 7
    .line 8
    iget v1, v0, LSb/m5;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LSb/m5;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LSb/m5;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, LSb/m5;-><init>(LSb/i5;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LSb/m5;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LSb/m5;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2, p3}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, LF9/o;->x(Lcom/apple/android/music/model/BaseContentItem;)Lzh/m;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    new-instance v1, LK/b0;

    .line 59
    .line 60
    invoke-direct {v1, p1, p2, p3}, LK/b0;-><init>(Lcom/apple/android/music/model/BaseContentItem;J)V

    .line 61
    .line 62
    .line 63
    iput v2, v0, LSb/m5;->c:I

    .line 64
    .line 65
    invoke-static {p0, v1, v0}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    if-ne p0, p4, :cond_3

    .line 70
    .line 71
    return-object p4

    .line 72
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/mediaservices/utils/b;

    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    if-eqz p0, :cond_5

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-nez p2, :cond_4

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    move-object p0, p1

    .line 85
    :goto_2
    if-eqz p0, :cond_5

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_5
    return-object p1
.end method

.method public final j()V
    .locals 8

    .line 1
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    if-nez v3, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v6, p0, LSb/i5;->i:LUj/d;

    .line 9
    .line 10
    if-nez v6, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    invoke-static {v3}, LSb/i5;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-nez v2, :cond_2

    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :cond_2
    instance-of v0, v3, Lcom/apple/android/music/mediaapi/models/Album;

    .line 21
    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 25
    .line 26
    invoke-direct {v0, v2}, Lcom/apple/android/music/mediaapi/models/Album;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_3
    instance-of v0, v3, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 31
    .line 32
    if-eqz v0, :cond_4

    .line 33
    .line 34
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 35
    .line 36
    invoke-direct {v0, v2}, Lcom/apple/android/music/mediaapi/models/Playlist;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_4
    instance-of v0, v3, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 41
    .line 42
    if-eqz v0, :cond_5

    .line 43
    .line 44
    new-instance v0, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 45
    .line 46
    invoke-direct {v0, v2}, Lcom/apple/android/music/mediaapi/models/MusicVideo;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_5
    instance-of v0, v3, Lcom/apple/android/music/mediaapi/models/Movie;

    .line 51
    .line 52
    if-eqz v0, :cond_6

    .line 53
    .line 54
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Movie;

    .line 55
    .line 56
    invoke-direct {v0, v2}, Lcom/apple/android/music/mediaapi/models/Movie;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_6
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 61
    .line 62
    invoke-direct {v0, v2}, Lcom/apple/android/music/mediaapi/models/Song;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :goto_1
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 66
    .line 67
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const/4 v1, 0x1

    .line 75
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    const/4 v5, 0x2

    .line 80
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    filled-new-array {v4, v7}, [Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-static {v4}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {v0, v4}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    filled-new-array {v1, v4}, [Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-static {v1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    iget-object v0, p0, LSb/i5;->k:LNj/J0;

    .line 121
    .line 122
    const/4 v7, 0x0

    .line 123
    if-eqz v0, :cond_7

    .line 124
    .line 125
    invoke-virtual {v0, v7}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 126
    .line 127
    .line 128
    :cond_7
    new-instance v0, LSb/i5$b;

    .line 129
    .line 130
    const/4 v5, 0x0

    .line 131
    move-object v4, p0

    .line 132
    invoke-direct/range {v0 .. v5}, LSb/i5$b;-><init>(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;LSb/i5;Lkotlin/coroutines/Continuation;)V

    .line 133
    .line 134
    .line 135
    const/4 p0, 0x3

    .line 136
    invoke-static {v6, v7, v7, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    iput-object p0, v4, LSb/i5;->k:LNj/J0;

    .line 141
    .line 142
    return-void
.end method

.method public final k()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/high16 v1, -0x40800000    # -1.0f

    .line 9
    .line 10
    invoke-virtual {p0, v1}, LSb/i5;->m(F)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-virtual {p0, v0}, LSb/i5;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final l(IZ)V
    .locals 1

    .line 1
    if-nez p2, :cond_1

    .line 2
    .line 3
    const/4 p2, 0x6

    .line 4
    if-ne p1, p2, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p2, 0x0

    .line 8
    goto :goto_1

    .line 9
    :cond_1
    :goto_0
    const/4 p2, 0x1

    .line 10
    :goto_1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget-object v0, p0, LSb/i5;->c:Lz0/C0;

    .line 15
    .line 16
    invoke-virtual {v0, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, LSb/i5;->a:Lz0/A0;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lz0/q1;->f(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final m(F)V
    .locals 0

    .line 1
    iget-object p0, p0, LSb/i5;->b:Lz0/z0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/p1;->o(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final n(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, p0, LSb/i5;->i:LUj/d;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    :goto_0
    return-void

    .line 13
    :cond_1
    invoke-static {v0}, LSb/i5;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, LSb/i5;->l:LNj/J0;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    invoke-virtual {v2, v3}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 23
    .line 24
    .line 25
    :cond_2
    new-instance v2, LSb/i5$c;

    .line 26
    .line 27
    invoke-direct {v2, p1, v0, p0, v3}, LSb/i5$c;-><init>(ZLjava/lang/String;LSb/i5;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x3

    .line 31
    invoke-static {v1, v3, v3, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, LSb/i5;->l:LNj/J0;

    .line 36
    .line 37
    return-void
.end method

.method public final o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x2

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-ne v3, v0, :cond_0

    .line 15
    .line 16
    move v3, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v3, v2

    .line 19
    :goto_0
    const/4 v4, 0x4

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-ne v5, v4, :cond_1

    .line 27
    .line 28
    move v5, v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v5, v2

    .line 31
    :goto_1
    if-eqz p1, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-ne v6, v1, :cond_2

    .line 38
    .line 39
    const/4 v0, 0x3

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    if-eqz v3, :cond_3

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    if-eqz p1, :cond_4

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-ne p1, v1, :cond_4

    .line 51
    .line 52
    move v0, v1

    .line 53
    goto :goto_2

    .line 54
    :cond_4
    if-eqz v5, :cond_5

    .line 55
    .line 56
    move v0, v4

    .line 57
    goto :goto_2

    .line 58
    :cond_5
    move v0, v2

    .line 59
    :goto_2
    invoke-virtual {p0, v0, v2}, LSb/i5;->l(IZ)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;)V
    .locals 1

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0, p1}, LSb/i5;->l(IZ)V

    :cond_0
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;)V
    .locals 2

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 4
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p1

    const/high16 v0, -0x40800000    # -1.0f

    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 6
    :cond_0
    invoke-virtual {p0, v0}, LSb/i5;->m(F)V

    const/4 p1, 0x0

    const/4 v0, 0x3

    .line 7
    invoke-virtual {p0, v0, p1}, LSb/i5;->l(IZ)V

    :cond_1
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;)V
    .locals 1

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    const/4 v0, 0x2

    .line 11
    invoke-virtual {p0, v0, p1}, LSb/i5;->l(IZ)V

    :cond_0
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;)V
    .locals 1

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0, p1}, LSb/i5;->l(IZ)V

    :cond_0
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V
    .locals 6

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;->a()LDh/b;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_2

    .line 13
    :cond_0
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_2

    .line 14
    :cond_1
    :try_start_0
    iget-object v1, p0, LSb/i5;->f:LSb/l5;

    if-nez v1, :cond_2

    .line 15
    new-instance v1, LSb/l5;

    invoke-direct {v1, p0}, LSb/l5;-><init>(LSb/i5;)V

    .line 16
    iput-object v1, p0, LSb/i5;->f:LSb/l5;

    .line 17
    :cond_2
    sget-object p0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long p0, v2, v4

    if-eqz p0, :cond_4

    :goto_0
    const/4 p0, 0x1

    goto :goto_1

    :cond_4
    const/4 p0, 0x0

    .line 19
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    invoke-interface {p1, p0, v1}, LDh/b;->a(Ljava/io/Serializable;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    .line 20
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_2
    return-void
.end method
