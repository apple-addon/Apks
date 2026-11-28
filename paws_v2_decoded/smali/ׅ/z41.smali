.class public final Lׅ/z41;
.super Lׅ/vd;
.source "_"


# instance fields
.field public final synthetic d:Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;

.field public final synthetic e:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;Lׅ/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/z41;->d:Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/z41;->e:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct/range {p0 .. p5}, Lׅ/vd;-><init>(Lׅ/wd;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;Lׅ/j;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Lׅ/yq;)Lׅ/ez0;
    .locals 9

    .line 1
    invoke-virtual {p1}, Lׅ/yq;->В()Lׅ/nc;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/z41;->d:Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;

    .line 6
    .line 7
    iget-wide v2, v1, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Q0:J

    .line 8
    .line 9
    const-wide/16 v4, 0x0

    .line 10
    .line 11
    cmp-long v6, v2, v4

    .line 12
    .line 13
    if-eqz v6, :cond_0

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    iget-object v2, v1, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->G0:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget-object v3, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v3, 0x0

    .line 24
    :goto_0
    if-eqz v2, :cond_2

    .line 25
    .line 26
    iget-object v6, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 27
    .line 28
    if-eqz v6, :cond_2

    .line 29
    .line 30
    array-length v7, v6

    .line 31
    if-lez v7, :cond_2

    .line 32
    .line 33
    const/4 v7, 0x0

    .line 34
    aget-wide v7, v6, v7

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    move-wide v7, v4

    .line 38
    :goto_1
    if-eqz v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->a2()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    cmp-long v2, v7, v4

    .line 47
    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    new-instance v2, Lׅ/y41;

    .line 53
    .line 54
    invoke-direct {v2, p1, v3, v7, v8}, Lׅ/y41;-><init>(Lׅ/yq;Landroid/net/Uri;J)V

    .line 55
    .line 56
    .line 57
    iget-object p1, v0, Lׅ/ez0;->X:Lׅ/a10;

    .line 58
    .line 59
    invoke-virtual {v2, p1}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v0}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 63
    .line 64
    .line 65
    new-instance p1, Lׅ/nc;

    .line 66
    .line 67
    const/4 v2, 0x3

    .line 68
    iget-object v3, p0, Lׅ/z41;->e:Landroid/content/Context;

    .line 69
    .line 70
    invoke-direct {p1, v1, v2, v3}, Lׅ/nc;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, p1}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const-string v1, "__Executors"

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const-string v1, "null cannot be cast to non-null type com.maxmpz.async.Executors"

    .line 87
    .line 88
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    check-cast v0, Lׅ/e10;

    .line 92
    .line 93
    iget-object v0, v0, Lׅ/e10;->В:Lׅ/gd;

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 96
    .line 97
    .line 98
    return-object p1

    .line 99
    :cond_3
    :goto_2
    return-object v0
.end method

.method public final h()[Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lׅ/wd;->F0:[Ljava/lang/String;

    .line 2
    .line 3
    sget v1, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->T0:I

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/z41;->d:Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->a2()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x3

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const-string v1, "EXISTS(SELECT 1 FROM playlist_entries WHERE playlist_entries.playlist_id=playlists._id AND playlist_entries.folder_file_id=?) AS _song_exists"

    .line 15
    .line 16
    aput-object v1, v0, v2

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    const-string v1, "0"

    .line 20
    .line 21
    aput-object v1, v0, v2

    .line 22
    .line 23
    return-object v0
.end method

.method public final o(I)I
    .locals 1

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    sget p1, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->T0:I

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/z41;->d:Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p1, v0, :cond_0

    .line 13
    .line 14
    const p1, 0x7f0400ac

    .line 15
    .line 16
    .line 17
    return p1

    .line 18
    :cond_0
    const p1, 0x7f0400ab

    .line 19
    .line 20
    .line 21
    return p1

    .line 22
    :cond_1
    invoke-super {p0, p1}, Lׅ/vd;->o(I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public final с()Lׅ/kl0;
    .locals 6

    .line 1
    invoke-super {p0}, Lׅ/vd;->с()Lׅ/kl0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->T0:I

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/z41;->d:Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->a2()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    iget-wide v1, v1, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Q0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x0

    .line 18
    .line 19
    cmp-long v5, v1, v3

    .line 20
    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    filled-new-array {v1}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, v0, Lׅ/kl0;->p:[Ljava/lang/String;

    .line 32
    .line 33
    :cond_0
    return-object v0
.end method
