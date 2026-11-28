.class public final Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;
.super LD9/q;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;
    }
.end annotation


# static fields
.field public static final synthetic i:I


# instance fields
.field public g:Lcom/apple/android/music/model/BaseContentItem;

.field public final h:LUj/d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LD9/q;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 5
    .line 6
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 11
    .line 12
    sget-object v0, LXj/b;->b:LXj/b;

    .line 13
    .line 14
    invoke-static {p1, v0}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->h:LUj/d;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 4

    .line 1
    invoke-super {p0}, LD9/q;->c()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LD9/q;->m()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    new-instance v1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 20
    .line 21
    sget-object v2, LW7/d$c;->ADD_TO_LIBRARY:LW7/d$c;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-direct {v1, v2, v0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 39
    .line 40
    invoke-virtual {p0}, LD9/q;->m()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    const/4 v2, 0x0

    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-direct {v1, v3, p0, v2}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(IILandroid/view/View$OnClickListener;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final e(LDh/e;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    :cond_0
    const-string v0, ""

    .line 12
    .line 13
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 14
    .line 15
    const/4 v2, 0x4

    .line 16
    if-eqz v1, :cond_3

    .line 17
    .line 18
    instance-of v3, v1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 19
    .line 20
    if-eqz v3, :cond_3

    .line 21
    .line 22
    instance-of v3, v1, Lcom/apple/android/music/model/Album;

    .line 23
    .line 24
    if-eqz v3, :cond_2

    .line 25
    .line 26
    check-cast v1, Lcom/apple/android/music/model/Album;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/model/Album;->getChildren()Ljava/util/Map;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    :cond_2
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Ljava/util/Collection;

    .line 43
    .line 44
    const-string v3, "product"

    .line 45
    .line 46
    invoke-static {v1, v3, v2}, Lkb/l;->c(Ljava/util/Collection;Ljava/lang/String;I)LMh/a;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v2, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$a;

    .line 51
    .line 52
    check-cast p1, LD9/d;

    .line 53
    .line 54
    invoke-direct {v2, p0, v0, p1}, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$a;-><init>(Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;Ljava/lang/String;LD9/d;)V

    .line 55
    .line 56
    .line 57
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 58
    .line 59
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {v1, v2, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 71
    .line 72
    instance-of v3, v1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 73
    .line 74
    if-eqz v3, :cond_4

    .line 75
    .line 76
    instance-of v1, v1, Lcom/apple/android/music/model/Playlist;

    .line 77
    .line 78
    if-nez v1, :cond_4

    .line 79
    .line 80
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Ljava/util/Collection;

    .line 85
    .line 86
    const-string v3, "playlist-product"

    .line 87
    .line 88
    invoke-static {v1, v3, v2}, Lkb/l;->c(Ljava/util/Collection;Ljava/lang/String;I)LMh/a;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    new-instance v2, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$b;

    .line 93
    .line 94
    check-cast p1, LD9/d;

    .line 95
    .line 96
    invoke-direct {v2, p0, v0, p1}, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$b;-><init>(Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;Ljava/lang/String;LD9/d;)V

    .line 97
    .line 98
    .line 99
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 100
    .line 101
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-virtual {v1, v2, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_4
    check-cast p1, LD9/d;

    .line 113
    .line 114
    invoke-virtual {p0, p1}, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->p(LD9/d;)V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public final f()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-direct {v0, p0}, LE9/b;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public final g()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-direct {v0, p0}, LE9/b;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public final h()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;-><init>(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return-object p0
.end method

.method public final i()I
    .locals 0

    .line 1
    const/16 p0, 0x29

    .line 2
    .line 3
    return p0
.end method

.method public final j()I
    .locals 0

    .line 1
    const/16 p0, 0x28

    .line 2
    .line 3
    return p0
.end method

.method public final k()I
    .locals 0

    .line 1
    const/16 p0, 0x1b

    .line 2
    .line 3
    return p0
.end method

.method public final n()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final p(LD9/d;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    new-instance v0, LD9/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, LD9/a;-><init>(Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;LD9/d;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->h:LUj/d;

    .line 9
    .line 10
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method
