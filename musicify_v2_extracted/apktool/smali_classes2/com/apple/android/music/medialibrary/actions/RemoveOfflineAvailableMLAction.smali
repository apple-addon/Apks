.class public final Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;
.super LD9/q;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$a;,
        Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;
    }
.end annotation


# static fields
.field public static final synthetic m:I


# instance fields
.field public final g:Lcom/apple/android/music/model/BaseContentItem;

.field public final h:Ljava/lang/String;

.field public final i:Z

.field public final j:I

.field public final k:Z

.field public final l:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/BaseContentItem;ZZZLcom/apple/android/medialibrary/library/MediaLibrary$e;IJ)V
    .locals 5

    .line 1
    invoke-direct {p0}, LD9/e;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LD9/q;->c:Z

    .line 6
    .line 7
    iput-boolean v0, p0, LD9/q;->d:Z

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    iput v1, p0, LD9/q;->f:I

    .line 11
    .line 12
    iput-boolean p2, p0, LD9/q;->e:Z

    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    const-wide/16 v3, 0x0

    .line 21
    .line 22
    cmp-long p2, v1, v3

    .line 23
    .line 24
    if-lez p2, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    :cond_0
    iput-boolean v0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->i:Z

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    :goto_0
    iput-object p2, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->h:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iput p2, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->j:I

    .line 51
    .line 52
    iput-boolean p3, p0, LD9/e;->a:Z

    .line 53
    .line 54
    iput-boolean p4, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->k:Z

    .line 55
    .line 56
    new-instance v0, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string v1, "RemoveOfflineAvailableMLAction type "

    .line 59
    .line 60
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string p2, " DownloadProxyCallback:"

    .line 67
    .line 68
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string p2, " InLibraryMode:"

    .line 75
    .line 76
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string p2, " contentType: "

    .line 83
    .line 84
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string p2, " playlistEntityChangedEvent: "

    .line 91
    .line 92
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, p6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p2, " entityPID: "

    .line 99
    .line 100
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, p7, p8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string p2, " title: "

    .line 107
    .line 108
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->l:Ljava/lang/String;

    .line 123
    .line 124
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    invoke-super {p0}, LD9/q;->a()V

    .line 2
    .line 3
    .line 4
    const-string v0, "RemoveOfflineAvailableMLAction9 ERROR while removing an entity "

    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->q(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e(LDh/e;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-boolean p1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->i:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    iget v3, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->j:I

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->h:Ljava/lang/String;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    :try_start_1
    invoke-static {v3, v0}, LF9/o;->m(ILjava/lang/String;)Lzh/m;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, LC2/f;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LC2/f;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, LC2/g;

    .line 19
    .line 20
    invoke-direct {v1, p0}, LC2/g;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    move-object p1, v0

    .line 28
    iget-object v0, p0, LD9/e;->b:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    new-instance v5, LD9/n;

    .line 35
    .line 36
    invoke-direct {v5, p0}, LD9/n;-><init>(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;)V

    .line 37
    .line 38
    .line 39
    iget-object v4, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->l:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static/range {v0 .. v5}, Ls8/j;->b(Landroid/content/Context;JILjava/lang/String;LD9/n;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catch_0
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->a()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final f()Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 3
    .line 4
    invoke-virtual {v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 5
    .line 6
    .line 7
    const/high16 v0, -0x40800000    # -1.0f

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setProgress(F)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 14
    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->i:Z

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->h:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;

    .line 23
    .line 24
    invoke-static {p0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-direct {v0, p0, v2, v3, v1}, LE9/b;-><init>(IJLjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_0
    new-instance v0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$a;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const-wide/16 v2, 0x0

    .line 48
    .line 49
    invoke-direct {v0, v1, v2, v3, p0}, LE9/b;-><init>(IJLjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-object v0
.end method

.method public final g()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-boolean v0, p0, LD9/e;->a:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->i:Z

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->h:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$a;

    .line 18
    .line 19
    invoke-static {p0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {v0, p0, v2, v3, v1}, LE9/b;-><init>(IJLjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_1
    new-instance v0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$a;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const-wide/16 v2, 0x0

    .line 43
    .line 44
    invoke-direct {v0, v1, v2, v3, p0}, LE9/b;-><init>(IJLjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

.method public final h()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 5
    .line 6
    .line 7
    const/high16 v2, -0x40800000    # -1.0f

    .line 8
    .line 9
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BaseContentItem;->setProgress(F)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 13
    .line 14
    .line 15
    iget-boolean v1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->i:Z

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->h:Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    new-instance v1, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {p0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-direct {v1, p0, v3, v4, v2}, LE9/b;-><init>(IJLjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    new-instance v1, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 44
    .line 45
    invoke-direct {v1, p0}, LE9/b;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionPersistentId()J

    .line 49
    .line 50
    .line 51
    return-object v1
.end method

.method public final i()I
    .locals 0

    .line 1
    const/16 p0, 0x25

    .line 2
    .line 3
    return p0
.end method

.method public final j()I
    .locals 0

    .line 1
    const/16 p0, 0x2b

    .line 2
    .line 3
    return p0
.end method

.method public final k()I
    .locals 0

    .line 1
    const/16 p0, 0x2c

    .line 2
    .line 3
    return p0
.end method

.method public final n()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x1

    .line 8
    if-eq p0, v0, :cond_6

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-eq p0, v0, :cond_5

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    if-eq p0, v0, :cond_4

    .line 15
    .line 16
    const/4 v0, 0x4

    .line 17
    if-eq p0, v0, :cond_3

    .line 18
    .line 19
    const/4 v0, 0x5

    .line 20
    if-eq p0, v0, :cond_4

    .line 21
    .line 22
    const/16 v0, 0x1a

    .line 23
    .line 24
    if-eq p0, v0, :cond_2

    .line 25
    .line 26
    const/16 v0, 0x1b

    .line 27
    .line 28
    if-eq p0, v0, :cond_1

    .line 29
    .line 30
    const/16 v0, 0x1e

    .line 31
    .line 32
    if-eq p0, v0, :cond_0

    .line 33
    .line 34
    const/16 v0, 0x21

    .line 35
    .line 36
    if-eq p0, v0, :cond_2

    .line 37
    .line 38
    const p0, 0x7f140a50

    .line 39
    .line 40
    .line 41
    return p0

    .line 42
    :cond_0
    const p0, 0x7f140a51

    .line 43
    .line 44
    .line 45
    return p0

    .line 46
    :cond_1
    const p0, 0x7f140a56

    .line 47
    .line 48
    .line 49
    return p0

    .line 50
    :cond_2
    const p0, 0x7f140a57

    .line 51
    .line 52
    .line 53
    return p0

    .line 54
    :cond_3
    const p0, 0x7f140a54

    .line 55
    .line 56
    .line 57
    return p0

    .line 58
    :cond_4
    const p0, 0x7f140a4f

    .line 59
    .line 60
    .line 61
    return p0

    .line 62
    :cond_5
    const p0, 0x7f140a52

    .line 63
    .line 64
    .line 65
    return p0

    .line 66
    :cond_6
    const p0, 0x7f140a55

    .line 67
    .line 68
    .line 69
    return p0
.end method

.method public final p(LM6/d;Z)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$d;->SourceLibraryPage:Lcom/apple/android/medialibrary/library/MediaLibrary$d;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    iget v2, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->j:I

    .line 5
    .line 6
    if-eq v2, v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x5

    .line 9
    if-ne v2, v1, :cond_1

    .line 10
    .line 11
    :cond_0
    iget-boolean v1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->k:Z

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$d;->SourceStorePage:Lcom/apple/android/medialibrary/library/MediaLibrary$d;

    .line 16
    .line 17
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->a()V

    .line 24
    .line 25
    .line 26
    new-instance p2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v0, "RemoveOfflineAvailableMLAction clearItemDownloadState skipped: MediaLibrary instance is null for entity with type "

    .line 29
    .line 30
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p2, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 45
    .line 46
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->q(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 51
    .line 52
    invoke-virtual {v1, p1, v0}, Lcom/apple/android/medialibrary/library/a;->u(LM6/d;Lcom/apple/android/medialibrary/library/MediaLibrary$d;)Lzh/m;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, LD9/l;

    .line 57
    .line 58
    invoke-direct {v1, p0, p2, p1}, LD9/l;-><init>(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;ZLM6/d;)V

    .line 59
    .line 60
    .line 61
    new-instance p2, LD9/m;

    .line 62
    .line 63
    invoke-direct {p2, p0, p1}, LD9/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1, p2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final q(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V
    .locals 5

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v1, v0

    .line 11
    :goto_0
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_1
    if-eqz p1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    const-wide/16 v2, -0x1

    .line 25
    .line 26
    :goto_1
    if-eqz p1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_3

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    goto :goto_2

    .line 36
    :cond_3
    const/4 p1, 0x0

    .line 37
    :goto_2
    new-instance v4, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p2, ", Title: "

    .line 46
    .line 47
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string p2, " id: "

    .line 54
    .line 55
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string p2, " pid "

    .line 62
    .line 63
    const-string v0, " downloaded: "

    .line 64
    .line 65
    invoke-static {v4, p2, v2, v3, v0}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p1, " reason: "

    .line 72
    .line 73
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->l:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-static {p0}, Ldc/c;->e(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method
