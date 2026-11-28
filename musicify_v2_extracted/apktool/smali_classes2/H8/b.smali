.class public final LH8/b;
.super Lcom/apple/android/music/model/BasePlaybackItem;
.source "MusicApp"


# instance fields
.field public final a:J

.field public final b:J

.field public final c:I

.field public final d:I

.field public final e:Ljava/lang/String;

.field public final f:J

.field public final g:J

.field public final h:J

.field public final j:I

.field public final k:I

.field public final l:I

.field public x:I

.field public y:Ljava/lang/String;


# direct methods
.method public constructor <init>(LH8/a;)V
    .locals 7

    .line 1
    iget v0, p1, LH8/a;->d:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;-><init>(I)V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p1, LH8/a;->a:J

    .line 7
    .line 8
    iput-wide v1, p0, LH8/b;->a:J

    .line 9
    .line 10
    iget-wide v1, p1, LH8/a;->b:J

    .line 11
    .line 12
    iput-wide v1, p0, LH8/b;->b:J

    .line 13
    .line 14
    iget v3, p1, LH8/a;->c:I

    .line 15
    .line 16
    iput v3, p0, LH8/b;->c:I

    .line 17
    .line 18
    iput v0, p0, LH8/b;->d:I

    .line 19
    .line 20
    iget-object v0, p1, LH8/a;->e:Ljava/lang/String;

    .line 21
    .line 22
    iput-object v0, p0, LH8/b;->e:Ljava/lang/String;

    .line 23
    .line 24
    iget-wide v3, p1, LH8/a;->f:J

    .line 25
    .line 26
    iput-wide v3, p0, LH8/b;->f:J

    .line 27
    .line 28
    iget-wide v5, p1, LH8/a;->g:J

    .line 29
    .line 30
    iput-wide v5, p0, LH8/b;->g:J

    .line 31
    .line 32
    iget-wide v5, p1, LH8/a;->h:J

    .line 33
    .line 34
    iput-wide v5, p0, LH8/b;->h:J

    .line 35
    .line 36
    iget v0, p1, LH8/a;->k:I

    .line 37
    .line 38
    iput v0, p0, LH8/b;->j:I

    .line 39
    .line 40
    iget v0, p1, LH8/a;->l:I

    .line 41
    .line 42
    iput v0, p0, LH8/b;->k:I

    .line 43
    .line 44
    iget v0, p1, LH8/a;->m:I

    .line 45
    .line 46
    iput v0, p0, LH8/b;->l:I

    .line 47
    .line 48
    iget v0, p1, LH8/a;->n:I

    .line 49
    .line 50
    iput v0, p0, LH8/b;->x:I

    .line 51
    .line 52
    iget-object v0, p1, LH8/a;->o:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p1, LH8/a;->i:Ljava/lang/String;

    .line 58
    .line 59
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 60
    .line 61
    iget v0, p1, LH8/a;->j:I

    .line 62
    .line 63
    iput v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->trackNumber:I

    .line 64
    .line 65
    invoke-virtual {p0, v3, v4}, Lcom/apple/android/music/model/BaseContentItem;->setCollectionPersistentId(J)V

    .line 66
    .line 67
    .line 68
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->id:Ljava/lang/String;

    .line 73
    .line 74
    iget-boolean v0, p1, LH8/a;->p:Z

    .line 75
    .line 76
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setExplicit(Z)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p1, LH8/a;->q:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setDownloadParams(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-boolean p1, p1, LH8/a;->r:Z

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BasePlaybackItem;->setHasLyrics(Z)V

    .line 87
    .line 88
    .line 89
    return-void
.end method


# virtual methods
.method public final getArtistId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, LH8/b;->h:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getContentType()I
    .locals 0

    .line 1
    iget p0, p0, LH8/b;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, LH8/b;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getProgress()F
    .locals 0

    .line 1
    iget p0, p0, LH8/b;->k:I

    .line 2
    .line 3
    int-to-float p0, p0

    .line 4
    return p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LH8/b;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasVideo()Z
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    iget p0, p0, LH8/b;->d:I

    .line 3
    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/16 v0, 0x1e

    .line 7
    .line 8
    if-eq p0, v0, :cond_1

    .line 9
    .line 10
    const/16 v0, 0x1b

    .line 11
    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public final isDownloaded()Z
    .locals 1

    .line 1
    sget-object v0, LG8/A;->DOWNLOADED:LG8/A;

    .line 2
    .line 3
    invoke-virtual {v0}, LG8/A;->a()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget p0, p0, LH8/b;->j:I

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final isDownloading()Z
    .locals 1

    .line 1
    sget-object v0, LG8/A;->DOWNLOADING:LG8/A;

    .line 2
    .line 3
    invoke-virtual {v0}, LG8/A;->a()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget p0, p0, LH8/b;->j:I

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final isInLibrary()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
