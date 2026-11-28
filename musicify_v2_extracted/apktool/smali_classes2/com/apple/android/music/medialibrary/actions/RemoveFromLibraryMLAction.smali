.class public Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;
.super LD9/q;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent;
    }
.end annotation


# instance fields
.field public g:Ljava/lang/String;

.field public final h:Lcom/apple/android/music/model/BaseContentItem;

.field public final i:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 2

    .line 1
    invoke-direct {p0}, LD9/q;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->i:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final e(LDh/e;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x8

    .line 8
    .line 9
    if-eq v1, v2, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x5

    .line 16
    if-eq v1, v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x7

    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->p()LMh/l;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, LC2/b;

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-direct {v1, p0, v2}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p1, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->p()LMh/l;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    new-instance v0, Lcom/apple/android/music/common/D0;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p0, p1, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final f()Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 3
    .line 4
    invoke-virtual {v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    const-wide/16 v4, 0x0

    .line 12
    .line 13
    cmp-long v0, v2, v4

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-wide v2, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->i:J

    .line 18
    .line 19
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 20
    .line 21
    .line 22
    :cond_0
    new-instance p0, Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    invoke-direct {p0, v0, v1, v2}, LE9/b;-><init>(Ljava/lang/String;J)V

    .line 33
    .line 34
    .line 35
    return-object p0
.end method

.method public final g()Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-direct {v0, p0, v2, v3, v1}, LE9/b;-><init>(IJLjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public final h()Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 10
    .line 11
    .line 12
    move-result-wide v3

    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    invoke-direct {v0, v5, v3, v4, v2}, LE9/b;-><init>(IJLjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 v2, -0x1

    .line 21
    iput v2, v0, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;->d:I

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    .line 24
    .line 25
    .line 26
    iget p0, p0, LD9/q;->f:I

    .line 27
    .line 28
    iput p0, v0, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;->d:I

    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    invoke-virtual {v1, p0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 32
    .line 33
    .line 34
    const-wide/16 v2, 0x0

    .line 35
    .line 36
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method public final i()I
    .locals 0

    .line 1
    const/16 p0, 0x27

    .line 2
    .line 3
    return p0
.end method

.method public final j()I
    .locals 0

    .line 1
    const/16 p0, 0x2a

    .line 2
    .line 3
    return p0
.end method

.method public final k()I
    .locals 0

    .line 1
    const/16 p0, 0x1d

    .line 2
    .line 3
    return p0
.end method

.method public l()Landroid/view/View$OnClickListener;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$a;-><init>(Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final n()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->h:Lcom/apple/android/music/model/BaseContentItem;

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
    const p0, 0x7f140a5a

    .line 39
    .line 40
    .line 41
    return p0

    .line 42
    :cond_0
    const p0, 0x7f140a5b

    .line 43
    .line 44
    .line 45
    return p0

    .line 46
    :cond_1
    const p0, 0x7f140a5f

    .line 47
    .line 48
    .line 49
    return p0

    .line 50
    :cond_2
    const p0, 0x7f140a60

    .line 51
    .line 52
    .line 53
    return p0

    .line 54
    :cond_3
    const p0, 0x7f140a5d

    .line 55
    .line 56
    .line 57
    return p0

    .line 58
    :cond_4
    const p0, 0x7f140a59

    .line 59
    .line 60
    .line 61
    return p0

    .line 62
    :cond_5
    const p0, 0x7f140a5c

    .line 63
    .line 64
    .line 65
    return p0

    .line 66
    :cond_6
    const p0, 0x7f140a5e

    .line 67
    .line 68
    .line 69
    return p0
.end method

.method public final p()LMh/l;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-static {v0}, LF9/o;->j(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 9
    .line 10
    .line 11
    iget p0, p0, LD9/q;->f:I

    .line 12
    .line 13
    if-ltz p0, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 21
    .line 22
    invoke-virtual {p0, v1, v2}, Lcom/apple/android/medialibrary/library/a;->m(LM6/d;Z)Lzh/m;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance v0, LD9/f;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method
