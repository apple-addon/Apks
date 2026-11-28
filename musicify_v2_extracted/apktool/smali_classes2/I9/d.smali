.class public final LI9/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ9/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI9/d$a;
    }
.end annotation


# instance fields
.field public A:J

.field public final B:I

.field public final a:LNj/G;

.field public final b:J

.field public final c:Z

.field public final d:Z

.field public final e:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/medialibrary/playlist/events/f;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LEe/f;

.field public final g:Ljava/lang/String;

.field public final h:LI9/y;

.field public final i:LK9/j;

.field public final j:LNj/j0;

.field public final k:LXj/b;

.field public final l:LNj/j0;

.field public final m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

.field public final n:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final o:LUj/d;

.field public final p:LPj/c;

.field public q:LNj/J0;

.field public r:LNj/J0;

.field public s:LNj/J0;

.field public t:LNj/a;

.field public u:LNj/r0;

.field public v:LNj/O;

.field public final w:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LJ9/a$c;",
            ">;"
        }
    .end annotation
.end field

.field public final x:LG9/g;

.field public y:I

.field public z:I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(LJ9/a$b;LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;JLcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/MediaLibrary;I)V
    .locals 5

    and-int/lit8 v0, p9, 0x4

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object p3, v1

    :cond_0
    and-int/lit8 v0, p9, 0x8

    if-eqz v0, :cond_1

    const-wide/16 p4, 0x0

    :cond_1
    and-int/lit8 v0, p9, 0x10

    if-eqz v0, :cond_2

    move-object p6, v1

    :cond_2
    and-int/lit8 p9, p9, 0x20

    if-eqz p9, :cond_3

    .line 1
    new-instance p7, Ljava/util/ArrayList;

    invoke-direct {p7}, Ljava/util/ArrayList;-><init>()V

    .line 2
    :cond_3
    const-string p9, "sessionType"

    invoke-static {p1, p9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p9, "scope"

    invoke-static {p2, p9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, LI9/d;->a:LNj/G;

    .line 5
    iput-wide p4, p0, LI9/d;->b:J

    .line 6
    new-instance p9, Landroidx/lifecycle/MutableLiveData;

    invoke-direct {p9}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    iput-object p9, p0, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 7
    new-instance v0, LEe/f;

    invoke-direct {v0, p9}, LEe/f;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LI9/d;->f:LEe/f;

    .line 8
    const-class p9, LJ9/a;

    invoke-virtual {p9}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p9

    iput-object p9, p0, LI9/d;->g:Ljava/lang/String;

    .line 9
    new-instance p9, LK9/j;

    invoke-direct {p9, v0}, LK9/j;-><init>(LEe/f;)V

    iput-object p9, p0, LI9/d;->i:LK9/j;

    .line 10
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p9

    const-string v0, "newSingleThreadExecutor(...)"

    invoke-static {p9, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v2, LNj/j0;

    invoke-direct {v2, p9}, LNj/j0;-><init>(Ljava/util/concurrent/Executor;)V

    .line 12
    iput-object v2, p0, LI9/d;->j:LNj/j0;

    .line 13
    sget-object p9, LNj/Y;->a:LXj/c;

    .line 14
    sget-object p9, LXj/b;->b:LXj/b;

    .line 15
    iput-object p9, p0, LI9/d;->k:LXj/b;

    .line 16
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v2

    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    new-instance v0, LNj/j0;

    invoke-direct {v0, v2}, LNj/j0;-><init>(Ljava/util/concurrent/Executor;)V

    .line 18
    iput-object v0, p0, LI9/d;->l:LNj/j0;

    .line 19
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, LI9/d;->n:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    invoke-static {}, LGj/p;->c()LNj/L0;

    move-result-object v0

    .line 21
    invoke-static {v0, p9}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    move-result-object p9

    .line 22
    new-instance v0, LI9/x;

    invoke-direct {v0, p0}, LI9/x;-><init>(LI9/d;)V

    .line 23
    invoke-interface {p9, v0}, Lei/e;->plus(Lei/e;)Lei/e;

    move-result-object p9

    .line 24
    invoke-static {p9}, LNj/H;->a(Lei/e;)LUj/d;

    move-result-object p9

    iput-object p9, p0, LI9/d;->o:LUj/d;

    const v0, 0x7fffffff

    const/4 v3, 0x6

    .line 25
    invoke-static {v0, v3, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object v0

    .line 26
    new-instance v3, LI9/o;

    invoke-direct {v3, v0, v1}, LI9/o;-><init>(LPj/c;Lkotlin/coroutines/Continuation;)V

    const/4 v4, 0x3

    invoke-static {p2, v1, v1, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    iput-object v0, p0, LI9/d;->p:LPj/c;

    .line 28
    new-instance p2, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v0, LJ9/a$c;->IDLE:LJ9/a$c;

    invoke-direct {p2, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    const/16 p2, 0x3c

    .line 29
    iput p2, p0, LI9/d;->B:I

    .line 30
    sget-object p2, LJ9/a$a;->START:LJ9/a$a;

    .line 31
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    if-eqz p8, :cond_10

    .line 32
    sget-object p2, LI9/d$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    const/4 p2, 0x1

    if-eq p1, p2, :cond_d

    const/4 p2, 0x2

    if-ne p1, p2, :cond_c

    .line 33
    new-instance p1, LI9/y;

    invoke-direct {p1, p3, p2}, LI9/y;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;I)V

    iput-object p1, p0, LI9/d;->h:LI9/y;

    if-eqz p3, :cond_4

    .line 34
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    goto :goto_0

    :cond_4
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_b

    .line 35
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    if-eqz p2, :cond_b

    .line 36
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p2

    instance-of p3, p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz p3, :cond_5

    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_1

    :cond_5
    move-object p2, v1

    :goto_1
    if-eqz p2, :cond_6

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    move-result p2

    goto :goto_2

    :cond_6
    move p2, v2

    :goto_2
    iput-boolean p2, p0, LI9/d;->c:Z

    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p2

    instance-of p3, p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz p3, :cond_7

    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_3

    :cond_7
    move-object p2, v1

    :goto_3
    if-eqz p2, :cond_8

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    move-result p2

    goto :goto_4

    :cond_8
    move p2, v2

    :goto_4
    iput-boolean p2, p0, LI9/d;->d:Z

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz p2, :cond_9

    move-object v1, p1

    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    :cond_9
    if-eqz v1, :cond_a

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSharedPlaylist()Z

    move-result v2

    .line 39
    :cond_a
    invoke-interface {p8}, Lcom/apple/android/medialibrary/library/MediaLibrary;->n()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    move-result-object p1

    invoke-static {p1, p4, p5}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistEditSession;->create(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;J)Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    move-result-object p1

    iput-object p1, p0, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 40
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    move-result-object p1

    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->init()V

    .line 41
    invoke-virtual {p0, v2}, LI9/d;->makePlaylistVisible(Z)V

    goto :goto_5

    .line 42
    :cond_b
    new-instance p0, Ljava/lang/Exception;

    const-string p1, "Init existing playlist, mediaApiResponse has no playlist inside the response"

    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p0

    .line 43
    :cond_c
    new-instance p0, Lai/n;

    .line 44
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 45
    throw p0

    .line 46
    :cond_d
    new-instance p1, LI9/y;

    invoke-direct {p1, v1, v4}, LI9/y;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;I)V

    iput-object p1, p0, LI9/d;->h:LI9/y;

    .line 47
    invoke-interface {p8}, Lcom/apple/android/medialibrary/library/MediaLibrary;->n()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    move-result-object p1

    invoke-static {p1, p4, p5, p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistCreateSession;->create(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;JZ)Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    move-result-object p1

    iput-object p1, p0, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    if-eqz p6, :cond_e

    .line 48
    new-instance p1, LI9/b;

    invoke-direct {p1, p0, p6, v1}, LI9/b;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    invoke-static {p9, v1, v1, p1, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 49
    :cond_e
    invoke-interface {p7}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_f

    goto :goto_5

    .line 50
    :cond_f
    new-instance p1, LI9/c;

    invoke-direct {p1, p0, p7, v1}, LI9/c;-><init>(LI9/d;Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)V

    invoke-static {p9, v1, v1, p1, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 51
    :goto_5
    new-instance p1, LG9/g;

    invoke-direct {p1}, LG9/g;-><init>()V

    iput-object p1, p0, LI9/d;->x:LG9/g;

    .line 52
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    iget-object p0, p0, LI9/d;->h:LI9/y;

    invoke-virtual {p0}, LI9/y;->g()I

    return-void

    .line 53
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "MediaApiPlaylistSessionImpl: MediaLibrary is null"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final H(LI9/d;LG9/a;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    :try_start_0
    invoke-virtual {p0, p2, p1}, LI9/d;->P(Ljava/lang/String;LG9/a;)Lci/c;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2}, Lci/c;->toString()Ljava/lang/String;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LI9/d;->h:LI9/y;

    .line 12
    .line 13
    iget-object p1, p1, LG9/a;->c:LG9/e;

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    :try_start_1
    invoke-virtual {v0, p2}, LI9/y;->i(Lci/c;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v1, p1, LG9/e;->b:Ljava/util/Map;

    .line 22
    .line 23
    iget-object p1, p1, LG9/e;->a:Lo8/h;

    .line 24
    .line 25
    iget-object v2, p1, Lo8/h;->b:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1, p2}, LI9/y;->b(Lo8/h;Lci/c;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LI9/d;->o:LUj/d;

    .line 37
    .line 38
    iget-object p2, p0, LI9/d;->k:LXj/b;

    .line 39
    .line 40
    new-instance v0, LI9/e;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-direct {v0, p0, v1, v2}, LI9/e;-><init>(LI9/d;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 44
    .line 45
    .line 46
    const/4 v1, 0x2

    .line 47
    invoke-static {p1, p2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, LI9/d;->s:LNj/J0;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 52
    .line 53
    return-void

    .line 54
    :catch_0
    move-exception p1

    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    sget-object p2, LK6/a;->ANTHEM_QUERY:LK6/a;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-nez p1, :cond_1

    .line 65
    .line 66
    const-string p1, ""

    .line 67
    .line 68
    :cond_1
    iget-object p0, p0, LI9/d;->f:LEe/f;

    .line 69
    .line 70
    const/16 v0, 0xc

    .line 71
    .line 72
    invoke-static {p0, p1, p2, v0}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :catch_1
    move-exception p0

    .line 77
    throw p0
.end method

.method public static final I(LI9/d;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LI9/f;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LI9/f;

    .line 10
    .line 11
    iget v1, v0, LI9/f;->d:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LI9/f;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LI9/f;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, LI9/f;-><init>(LI9/d;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, v0, LI9/f;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LI9/f;->d:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LI9/f;->a:LI9/d;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, LI9/d;->q:LNj/J0;

    .line 60
    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    iput-object p0, v0, LI9/f;->a:LI9/d;

    .line 64
    .line 65
    iput v3, v0, LI9/f;->d:I

    .line 66
    .line 67
    invoke-virtual {p1, v0}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 75
    .line 76
    .line 77
    iget-object p0, p0, LI9/d;->g:Ljava/lang/String;

    .line 78
    .line 79
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0
.end method

.method public static final J(LI9/d;LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p6

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    instance-of v2, v0, LI9/g;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move-object v2, v0

    .line 13
    check-cast v2, LI9/g;

    .line 14
    .line 15
    iget v3, v2, LI9/g;->d:I

    .line 16
    .line 17
    const/high16 v4, -0x80000000

    .line 18
    .line 19
    and-int v5, v3, v4

    .line 20
    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    sub-int/2addr v3, v4

    .line 24
    iput v3, v2, LI9/g;->d:I

    .line 25
    .line 26
    :goto_0
    move-object v11, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    new-instance v2, LI9/g;

    .line 29
    .line 30
    invoke-direct {v2, v1, v0}, LI9/g;-><init>(LI9/d;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :goto_1
    iget-object v0, v11, LI9/g;->b:Ljava/lang/Object;

    .line 35
    .line 36
    sget-object v12, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 37
    .line 38
    iget v2, v11, LI9/g;->d:I

    .line 39
    .line 40
    const/4 v13, 0x1

    .line 41
    const/4 v14, 0x0

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    if-ne v2, v13, :cond_1

    .line 45
    .line 46
    iget-object v1, v11, LI9/g;->a:LI9/d;

    .line 47
    .line 48
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    move-object/from16 p6, v14

    .line 52
    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :catch_0
    move-object/from16 p6, v14

    .line 56
    .line 57
    goto/16 :goto_5

    .line 58
    .line 59
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, v1, LI9/d;->h:LI9/y;

    .line 71
    .line 72
    :try_start_1
    iget-object v2, v0, LI9/y;->a:LK9/h;

    .line 73
    .line 74
    iget-object v2, v2, LK9/h;->b:Lo8/b;

    .line 75
    .line 76
    invoke-interface {v2}, Lo8/b;->b()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    iget-object v2, v0, LI9/y;->a:LK9/h;

    .line 81
    .line 82
    iget-object v2, v2, LK9/h;->b:Lo8/b;

    .line 83
    .line 84
    invoke-interface {v2, v14}, Lo8/b;->a(Ljava/lang/String;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    iget-object v3, v1, LI9/d;->x:LG9/g;

    .line 89
    .line 90
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    const-string v4, "revisions"

    .line 94
    .line 95
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v2}, Lbi/s;->F(Ljava/util/List;)Lbi/J;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v2}, Lbi/J;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    :cond_3
    move-object v4, v2

    .line 107
    check-cast v4, Lbi/J$a;

    .line 108
    .line 109
    iget-object v4, v4, Lbi/J$a;->a:Ljava/util/ListIterator;

    .line 110
    .line 111
    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_4

    .line 116
    .line 117
    invoke-interface {v4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    move-object v5, v4

    .line 122
    check-cast v5, Lo8/h;

    .line 123
    .line 124
    iget-object v6, v3, LG9/g;->b:Ljava/util/LinkedHashMap;

    .line 125
    .line 126
    iget-object v5, v5, Lo8/h;->a:Ljava/lang/String;

    .line 127
    .line 128
    invoke-interface {v6, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_3

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_4
    move-object v4, v14

    .line 136
    :goto_2
    move-object v8, v4

    .line 137
    check-cast v8, Lo8/h;

    .line 138
    .line 139
    if-eqz v8, :cond_5

    .line 140
    .line 141
    iget-object v2, v8, Lo8/h;->a:Ljava/lang/String;

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_5
    move-object v2, v14

    .line 145
    :goto_3
    iget-object v0, v0, LI9/y;->a:LK9/h;

    .line 146
    .line 147
    iget-object v0, v0, LK9/h;->b:Lo8/b;

    .line 148
    .line 149
    invoke-interface {v0, v2}, Lo8/b;->a(Ljava/lang/String;)Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 154
    .line 155
    .line 156
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 157
    .line 158
    .line 159
    iget v0, v1, LI9/d;->B:I

    .line 160
    .line 161
    sget-object v2, LHj/c;->SECONDS:LHj/c;

    .line 162
    .line 163
    invoke-static {v0, v2}, LGj/a;->u(ILHj/c;)J

    .line 164
    .line 165
    .line 166
    move-result-wide v2

    .line 167
    new-instance v0, LI9/h;
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_0

    .line 168
    .line 169
    const/4 v10, 0x0

    .line 170
    move-object/from16 v4, p3

    .line 171
    .line 172
    move-object/from16 v5, p4

    .line 173
    .line 174
    move-object/from16 v6, p5

    .line 175
    .line 176
    move-object/from16 p6, v14

    .line 177
    .line 178
    move-wide v14, v2

    .line 179
    move-object/from16 v2, p1

    .line 180
    .line 181
    move-object/from16 v3, p2

    .line 182
    .line 183
    :try_start_2
    invoke-direct/range {v0 .. v10}, LI9/h;-><init>(LI9/d;LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lo8/h;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 184
    .line 185
    .line 186
    iput-object v1, v11, LI9/g;->a:LI9/d;

    .line 187
    .line 188
    iput v13, v11, LI9/g;->d:I

    .line 189
    .line 190
    invoke-static {v14, v15, v0, v11}, LNj/S0;->c(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    if-ne v0, v12, :cond_6

    .line 195
    .line 196
    return-object v12

    .line 197
    :cond_6
    :goto_4
    check-cast v0, LG9/a;
    :try_end_2
    .catch LNj/Q0; {:try_start_2 .. :try_end_2} :catch_1

    .line 198
    .line 199
    return-object v0

    .line 200
    :catch_1
    :goto_5
    iget-object v0, v1, LI9/d;->g:Ljava/lang/String;

    .line 201
    .line 202
    return-object p6
.end method

.method public static final K(LI9/d;LK9/a;LG9/b;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    sget-object v0, LI9/d$a;->b:[I

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    aget p1, v0, p1

    .line 17
    .line 18
    packed-switch p1, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    new-instance p0, Lai/n;

    .line 22
    .line 23
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :pswitch_0
    sget-object p1, LK9/b;->QUERY:LK9/b;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_1
    sget-object p1, LK9/b;->INITIALIZE:LK9/b;

    .line 31
    .line 32
    :goto_0
    iget-object v0, p2, LG9/b;->a:LK6/a;

    .line 33
    .line 34
    iget-object p2, p2, LG9/b;->b:Ljava/lang/String;

    .line 35
    .line 36
    if-nez p2, :cond_0

    .line 37
    .line 38
    const-string p2, ""

    .line 39
    .line 40
    :cond_0
    iget-object v1, p0, LI9/d;->f:LEe/f;

    .line 41
    .line 42
    const/16 v2, 0xc

    .line 43
    .line 44
    invoke-static {v1, p2, v0, v2}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 45
    .line 46
    .line 47
    const/16 p2, 0xe

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-static {p0, p1, v0, v0, p2}, LI9/d;->X(LI9/d;LK9/b;Ljava/util/List;Ljava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static final L(LI9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, LI9/k;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, LI9/k;

    .line 10
    .line 11
    iget v1, v0, LI9/k;->e:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LI9/k;->e:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LI9/k;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, LI9/k;-><init>(LI9/d;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, LI9/k;->c:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LI9/k;->e:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LI9/k;->b:Lkotlin/jvm/internal/B;

    .line 40
    .line 41
    iget-object p1, v0, LI9/k;->a:LI9/d;

    .line 42
    .line 43
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    move-object p2, p0

    .line 47
    move-object p0, p1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    new-instance p2, Lkotlin/jvm/internal/B;

    .line 61
    .line 62
    invoke-direct {p2}, Lkotlin/jvm/internal/B;-><init>()V

    .line 63
    .line 64
    .line 65
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 66
    .line 67
    invoke-direct {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    new-instance v2, Ljava/lang/Integer;

    .line 75
    .line 76
    const/4 v4, 0x2

    .line 77
    invoke-direct {v2, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 78
    .line 79
    .line 80
    filled-new-array {v2}, [Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-static {v2}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 97
    .line 98
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-interface {v2, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    new-instance v2, LI9/l;

    .line 111
    .line 112
    const/4 v4, 0x0

    .line 113
    invoke-direct {v2, p2, v4}, LI9/l;-><init>(Ljava/lang/Object;I)V

    .line 114
    .line 115
    .line 116
    iput-object p0, v0, LI9/k;->a:LI9/d;

    .line 117
    .line 118
    iput-object p2, v0, LI9/k;->b:Lkotlin/jvm/internal/B;

    .line 119
    .line 120
    iput v3, v0, LI9/k;->e:I

    .line 121
    .line 122
    invoke-interface {p1, v2, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-ne p1, v1, :cond_3

    .line 127
    .line 128
    return-object v1

    .line 129
    :cond_3
    :goto_1
    iget-object p0, p0, LI9/d;->g:Ljava/lang/String;

    .line 130
    .line 131
    iget-boolean p0, p2, Lkotlin/jvm/internal/B;->a:Z

    .line 132
    .line 133
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0
.end method

.method public static final M(LI9/d;Ljava/util/List;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, LI9/d;->T()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_d

    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x0

    .line 27
    const-wide/16 v4, 0x0

    .line 28
    .line 29
    const/4 v6, 0x1

    .line 30
    if-eqz v2, :cond_3

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    if-eqz v7, :cond_2

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    if-nez v7, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 52
    .line 53
    .line 54
    move-result-wide v7

    .line 55
    cmp-long v4, v7, v4

    .line 56
    .line 57
    if-nez v4, :cond_0

    .line 58
    .line 59
    :cond_2
    invoke-static {v2, v3, v6, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/a;->a(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    if-eqz v2, :cond_0

    .line 68
    .line 69
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    iget-object v1, p0, LI9/d;->s:LNj/J0;

    .line 74
    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    invoke-virtual {v1}, LNj/x0;->e0()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-ne v1, v6, :cond_4

    .line 82
    .line 83
    goto/16 :goto_3

    .line 84
    .line 85
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_c

    .line 93
    .line 94
    new-instance v1, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;

    .line 95
    .line 96
    const/4 v2, 0x0

    .line 97
    new-array v2, v2, [Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 98
    .line 99
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, [Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 104
    .line 105
    array-length v2, v0

    .line 106
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, [Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 111
    .line 112
    invoke-direct {v1, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;-><init>([Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 116
    .line 117
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_5

    .line 122
    .line 123
    goto/16 :goto_3

    .line 124
    .line 125
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    if-nez v2, :cond_6

    .line 130
    .line 131
    goto/16 :goto_3

    .line 132
    .line 133
    :cond_6
    iget-object v2, p0, LI9/d;->s:LNj/J0;

    .line 134
    .line 135
    if-eqz v2, :cond_7

    .line 136
    .line 137
    invoke-virtual {v2}, LNj/x0;->e0()Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-ne v2, v6, :cond_7

    .line 142
    .line 143
    goto/16 :goto_3

    .line 144
    .line 145
    :cond_7
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->importItems(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;)Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapPtr;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapPtr;->get()Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    if-nez v1, :cond_8

    .line 158
    .line 159
    goto/16 :goto_3

    .line 160
    .line 161
    :cond_8
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapPtr;->get()Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;->size()J

    .line 166
    .line 167
    .line 168
    move-result-wide v1

    .line 169
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapPtr;->get()Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    invoke-virtual {v6}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;->size()J

    .line 174
    .line 175
    .line 176
    cmp-long v1, v1, v4

    .line 177
    .line 178
    if-lez v1, :cond_b

    .line 179
    .line 180
    new-instance v1, Ljava/util/HashMap;

    .line 181
    .line 182
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 183
    .line 184
    .line 185
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-eqz v2, :cond_a

    .line 194
    .line 195
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 200
    .line 201
    :try_start_0
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapPtr;->get()Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    invoke-virtual {v4, v5}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;->at(Ljava/lang/String;)J

    .line 210
    .line 211
    .line 212
    move-result-wide v4

    .line 213
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    if-eqz v6, :cond_9

    .line 218
    .line 219
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v1, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    goto :goto_1

    .line 234
    :catch_0
    move-exception v4

    .line 235
    goto :goto_2

    .line 236
    :cond_9
    iget-object v4, p0, LI9/d;->f:LEe/f;

    .line 237
    .line 238
    const-string v5, "Import - importItems oid canot be null"

    .line 239
    .line 240
    const/16 v6, 0xe

    .line 241
    .line 242
    invoke-static {v4, v5, v3, v6}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 243
    .line 244
    .line 245
    goto :goto_1

    .line 246
    :goto_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    new-instance v5, Ljava/lang/StringBuilder;

    .line 251
    .line 252
    const-string v6, "Import - Exception while trying to get the persistentId of the item imported "

    .line 253
    .line 254
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    const-string v2, " "

    .line 261
    .line 262
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    invoke-static {v2}, LI9/d;->U(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    goto :goto_1

    .line 276
    :cond_a
    iget-object p0, p0, LI9/d;->h:LI9/y;

    .line 277
    .line 278
    iget-object p1, p0, LI9/y;->a:LK9/h;

    .line 279
    .line 280
    iget-object p1, p1, LK9/h;->d:Ljava/util/HashMap;

    .line 281
    .line 282
    invoke-interface {p1, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    .line 286
    .line 287
    .line 288
    iget-object p0, p0, LI9/y;->a:LK9/h;

    .line 289
    .line 290
    iget-object p0, p0, LK9/h;->d:Ljava/util/HashMap;

    .line 291
    .line 292
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 293
    .line 294
    .line 295
    :cond_b
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 296
    .line 297
    .line 298
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    :cond_c
    :goto_3
    return-void

    .line 306
    :cond_d
    const-string p0, "Import - importItems"

    .line 307
    .line 308
    invoke-static {p0}, LI9/d;->V(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    return-void
.end method

.method public static final N(LI9/d;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LI9/q;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LI9/q;

    .line 10
    .line 11
    iget v1, v0, LI9/q;->e:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LI9/q;->e:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LI9/q;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, LI9/q;-><init>(LI9/d;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, v0, LI9/q;->c:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LI9/q;->e:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    const/4 v4, 0x0

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LI9/q;->b:Llb/b;

    .line 41
    .line 42
    iget-object v0, v0, LI9/q;->a:LI9/d;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :catch_0
    move-exception p1

    .line 49
    move-object v7, p1

    .line 50
    move-object p1, p0

    .line 51
    move-object p0, v0

    .line 52
    move-object v0, v7

    .line 53
    goto :goto_4

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 66
    .line 67
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    move-object p1, v4

    .line 82
    :goto_1
    if-eqz p1, :cond_5

    .line 83
    .line 84
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_4

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    return-object p1

    .line 92
    :cond_5
    :goto_2
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-interface {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-nez v2, :cond_6

    .line 105
    .line 106
    return-object v4

    .line 107
    :cond_6
    :try_start_1
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-interface {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 112
    .line 113
    .line 114
    move-result-wide v5

    .line 115
    iput-object p0, v0, LI9/q;->a:LI9/d;

    .line 116
    .line 117
    iput-object p1, v0, LI9/q;->b:Llb/b;

    .line 118
    .line 119
    iput v3, v0, LI9/q;->e:I

    .line 120
    .line 121
    invoke-static {v5, v6, v0}, Lzb/q;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 125
    if-ne v0, v1, :cond_7

    .line 126
    .line 127
    return-object v1

    .line 128
    :cond_7
    move-object v7, v0

    .line 129
    move-object v0, p0

    .line 130
    move-object p0, p1

    .line 131
    move-object p1, v7

    .line 132
    :goto_3
    :try_start_2
    check-cast p1, Lcom/apple/android/music/storeapi/model/UserProfile;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :catch_1
    move-exception v0

    .line 136
    :goto_4
    iget-object p0, p0, LI9/d;->g:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-object p0, p1

    .line 142
    move-object p1, v4

    .line 143
    :goto_5
    if-nez p1, :cond_8

    .line 144
    .line 145
    goto :goto_6

    .line 146
    :cond_8
    invoke-virtual {p0}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->addProfile(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-nez p1, :cond_9

    .line 162
    .line 163
    move-object v4, p0

    .line 164
    :cond_9
    :goto_6
    return-object v4

    .line 165
    :catch_2
    move-exception p0

    .line 166
    throw p0
.end method

.method public static final O(LI9/d;Ljava/util/ArrayList;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LI9/d;->T()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_6

    .line 6
    .line 7
    iget-object v0, p0, LI9/d;->h:LI9/y;

    .line 8
    .line 9
    iget-object v1, v0, LI9/y;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0}, LI9/y;->c()Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v3, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    move-object v5, v4

    .line 39
    check-cast v5, Ljava/lang/Number;

    .line 40
    .line 41
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-interface {v2, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-nez v5, :cond_0

    .line 54
    .line 55
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iget-object p0, p0, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 64
    .line 65
    if-nez v0, :cond_5

    .line 66
    .line 67
    new-instance v0, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    :cond_2
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_3

    .line 81
    .line 82
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    move-object v4, v2

    .line 87
    check-cast v4, Ljava/lang/Number;

    .line 88
    .line 89
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-nez v4, :cond_2

    .line 102
    .line 103
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-eqz p1, :cond_4

    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-nez p1, :cond_6

    .line 124
    .line 125
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    new-instance p1, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 130
    .line 131
    invoke-direct {p1, v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;-><init>(Ljava/util/List;)V

    .line 132
    .line 133
    .line 134
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 135
    .line 136
    invoke-direct {v0, v3}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;-><init>(Ljava/util/List;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->setChangedPids(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;)V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_5
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-nez p1, :cond_6

    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    new-instance p1, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 154
    .line 155
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 156
    .line 157
    invoke-direct {p1, v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;-><init>(Ljava/util/List;)V

    .line 158
    .line 159
    .line 160
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 161
    .line 162
    invoke-direct {v0, v3}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;-><init>(Ljava/util/List;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->setChangedPids(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;)V

    .line 166
    .line 167
    .line 168
    :cond_6
    return-void
.end method

.method public static Q(LI9/d;)V
    .locals 1

    .line 1
    iget-boolean p0, p0, LI9/d;->c:Z

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/Exception;

    .line 7
    .line 8
    const-string v0, "Import - SmartPlaylist cannot be edited"

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public static U(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->log(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public static V(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "playlist session ref is invalid release "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, LI9/d;->U(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static X(LI9/d;LK9/b;Ljava/util/List;Ljava/lang/String;I)V
    .locals 11

    .line 1
    const/4 v0, 0x2

    .line 2
    and-int/lit8 v1, p4, 0x2

    .line 3
    .line 4
    sget-object v6, Lbi/x;->a:Lbi/x;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    move-object v5, v6

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v5, p2

    .line 11
    :goto_0
    and-int/lit8 p2, p4, 0x8

    .line 12
    .line 13
    const/4 p4, 0x0

    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    move-object v8, p4

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move-object v8, p3

    .line 19
    :goto_1
    iget-object p2, p0, LI9/d;->h:LI9/y;

    .line 20
    .line 21
    const-string p3, "playlist_name_key"

    .line 22
    .line 23
    invoke-virtual {p2, p3}, LI9/y;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    const-string v1, ""

    .line 28
    .line 29
    if-nez p3, :cond_2

    .line 30
    .line 31
    move-object p3, v1

    .line 32
    :cond_2
    sget-object v2, LJ6/f$a;->PLAYLIST_NAME:LJ6/f$a;

    .line 33
    .line 34
    invoke-virtual {p0, v2, p3}, LI9/d;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 35
    .line 36
    .line 37
    const-string p3, "playlist_rationale_key"

    .line 38
    .line 39
    invoke-virtual {p2, p3}, LI9/y;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    if-nez p2, :cond_3

    .line 44
    .line 45
    move-object v7, v1

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    move-object v7, p2

    .line 48
    :goto_2
    invoke-virtual {p0}, LI9/d;->R()LK6/b;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 53
    .line 54
    .line 55
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 66
    .line 67
    sget-object p2, LUj/q;->a:LOj/e;

    .line 68
    .line 69
    new-instance v2, LI9/w;

    .line 70
    .line 71
    const/4 v10, 0x0

    .line 72
    move-object v3, p0

    .line 73
    move-object v4, p1

    .line 74
    invoke-direct/range {v2 .. v10}, LI9/w;-><init>(LI9/d;LK9/b;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;LK6/b;Lkotlin/coroutines/Continuation;)V

    .line 75
    .line 76
    .line 77
    iget-object p0, v3, LI9/d;->a:LNj/G;

    .line 78
    .line 79
    invoke-static {p0, p2, p4, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 80
    .line 81
    .line 82
    return-void
.end method


# virtual methods
.method public final A(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 1

    .line 1
    const-string v0, "mediaApiResponse"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, LI9/d;->W(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final B()Z
    .locals 0

    .line 1
    iget-object p0, p0, LI9/d;->h:LI9/y;

    .line 2
    .line 3
    iget-object p0, p0, LI9/y;->a:LK9/h;

    .line 4
    .line 5
    iget-object p0, p0, LK9/h;->b:Lo8/b;

    .line 6
    .line 7
    invoke-interface {p0}, Lo8/b;->c()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final C()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LI9/d;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public final D(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 2

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :goto_1
    if-eqz p1, :cond_2

    .line 29
    .line 30
    iget-object p0, p0, LI9/d;->i:LK9/j;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, LK9/j;->d:Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    return p0

    .line 42
    :cond_2
    iget-object p0, p0, LI9/d;->f:LEe/f;

    .line 43
    .line 44
    const-string p1, "Id cannot be null in isContainerSelected"

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    const/16 v1, 0xe

    .line 48
    .line 49
    invoke-static {p0, p1, v0, v1}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public final E(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 8

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, LI9/d;->Q(LI9/d;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LI9/d;->j:LNj/j0;

    .line 10
    .line 11
    new-instance v1, LI9/v;

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v2, p0

    .line 16
    move-object v3, p1

    .line 17
    move-object v4, p2

    .line 18
    move v6, p3

    .line 19
    invoke-direct/range {v1 .. v7}, LI9/v;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZILkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    iget-object p1, v2, LI9/d;->o:LUj/d;

    .line 24
    .line 25
    const/4 p2, 0x2

    .line 26
    invoke-static {p1, v0, p0, v1, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final F(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LJ6/f$a;->PLAYLIST_NAME:LJ6/f$a;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LI9/d;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    :try_start_0
    iget-object v1, p0, LI9/d;->h:LI9/y;

    .line 20
    .line 21
    new-instance v2, Lci/c;

    .line 22
    .line 23
    invoke-direct {v2}, Lci/c;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v3, "playlist_name_key"

    .line 27
    .line 28
    invoke-virtual {v2, v3, p1}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Lci/c;->b()Lci/c;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, LI9/y;->i(Lci/c;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, LI9/d;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :catch_0
    move-exception p1

    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    sget-object v0, LK6/a;->SESSION:LK6/a;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-nez p1, :cond_1

    .line 53
    .line 54
    const-string p1, ""

    .line 55
    .line 56
    :cond_1
    const/16 v1, 0xc

    .line 57
    .line 58
    iget-object p0, p0, LI9/d;->f:LEe/f;

    .line 59
    .line 60
    invoke-static {p0, p1, v0, v1}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 61
    .line 62
    .line 63
    :goto_0
    return-void
.end method

.method public final G()V
    .locals 2

    .line 1
    iget-object v0, p0, LI9/d;->k:LXj/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, LNj/u0;->e(Lei/e;Ljava/util/concurrent/CancellationException;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LI9/d;->j:LNj/j0;

    .line 8
    .line 9
    invoke-static {v0, v1}, LNj/u0;->e(Lei/e;Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, LI9/d;->i:LK9/j;

    .line 13
    .line 14
    invoke-virtual {p0}, LK9/j;->a()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final P(Ljava/lang/String;LG9/a;)Lci/c;
    .locals 3

    .line 1
    new-instance v0, Lci/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lci/c;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-lez v1, :cond_0

    .line 11
    .line 12
    const-string v1, "playlist_name_key"

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object p1, p0, LI9/d;->x:LG9/g;

    .line 18
    .line 19
    iget-object p1, p1, LG9/g;->c:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-static {p1}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/String;

    .line 26
    .line 27
    const-string v1, ""

    .line 28
    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    move-object p1, v1

    .line 32
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-lez v2, :cond_2

    .line 37
    .line 38
    const-string v2, "playlist_rationale_key"

    .line 39
    .line 40
    invoke-virtual {v0, v2, p1}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-virtual {p0}, LI9/d;->R()LK6/b;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    iget-object p1, p2, LG9/a;->b:LG9/f;

    .line 48
    .line 49
    const/4 p2, 0x0

    .line 50
    if-nez p0, :cond_4

    .line 51
    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    iget-object v2, p1, LG9/f;->a:Ljava/lang/String;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    move-object v2, p2

    .line 58
    :goto_0
    if-eqz v2, :cond_4

    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_7

    .line 65
    .line 66
    :cond_4
    if-eqz p0, :cond_5

    .line 67
    .line 68
    iget-object p0, p0, LK6/b;->a:Ljava/lang/String;

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_5
    move-object p0, p2

    .line 72
    :goto_1
    if-eqz p1, :cond_6

    .line 73
    .line 74
    iget-object p2, p1, LG9/f;->a:Ljava/lang/String;

    .line 75
    .line 76
    :cond_6
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    if-nez p0, :cond_9

    .line 81
    .line 82
    :cond_7
    if-eqz p1, :cond_8

    .line 83
    .line 84
    sget-object p0, Lgk/c;->d:Lgk/c$a;

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    sget-object p2, LG9/f;->Companion:LG9/f$b;

    .line 90
    .line 91
    invoke-virtual {p2}, LG9/f$b;->serializer()Lbk/c;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p0, p2, p1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    :cond_8
    const-string p0, "playlist_safety_key"

    .line 100
    .line 101
    invoke-virtual {v0, p0, v1}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    :cond_9
    invoke-virtual {v0}, Lci/c;->b()Lci/c;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method

.method public final R()LK6/b;
    .locals 3

    .line 1
    iget-object p0, p0, LI9/d;->h:LI9/y;

    .line 2
    .line 3
    const-string v0, "playlist_safety_key"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LI9/y;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v0, Lgk/c;->d:Lgk/c$a;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    sget-object v1, LG9/f;->Companion:LG9/f$b;

    .line 24
    .line 25
    invoke-virtual {v1}, LG9/f$b;->serializer()Lbk/c;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, LG9/f;

    .line 34
    .line 35
    new-instance v0, LK6/b;

    .line 36
    .line 37
    iget-object v1, p0, LG9/f;->a:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v2, p0, LG9/f;->b:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p0, p0, LG9/f;->c:Ljava/lang/String;

    .line 42
    .line 43
    invoke-direct {v0, v1, v2, p0}, LK6/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :catch_0
    move-exception p0

    .line 48
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 52
    return-object p0
.end method

.method public final S(Ljava/util/ArrayList;)Lkotlin/Pair;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_9

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/String;

    .line 26
    .line 27
    iget-object v3, p0, LI9/d;->h:LI9/y;

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    const-string v4, "id"

    .line 33
    .line 34
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v3, v3, LI9/y;->a:LK9/h;

    .line 38
    .line 39
    iget-object v3, v3, LK9/h;->b:Lo8/b;

    .line 40
    .line 41
    invoke-interface {v3}, Lo8/b;->b()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/Iterable;

    .line 46
    .line 47
    instance-of v4, v3, Ljava/util/Collection;

    .line 48
    .line 49
    const/4 v5, 0x1

    .line 50
    const/4 v6, 0x0

    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    move-object v4, v3

    .line 54
    check-cast v4, Ljava/util/Collection;

    .line 55
    .line 56
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_1

    .line 61
    .line 62
    :cond_0
    move v3, v6

    .line 63
    goto :goto_4

    .line 64
    :cond_1
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_0

    .line 73
    .line 74
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    check-cast v4, LK9/g;

    .line 79
    .line 80
    iget-object v7, v4, LK9/g;->c:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v2, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-nez v7, :cond_5

    .line 87
    .line 88
    iget-object v4, v4, LK9/g;->d:Ljava/lang/Long;

    .line 89
    .line 90
    if-eqz v4, :cond_3

    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    if-eqz v4, :cond_3

    .line 97
    .line 98
    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    goto :goto_1

    .line 103
    :cond_3
    move v4, v6

    .line 104
    :goto_1
    if-eqz v4, :cond_4

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    move v4, v6

    .line 108
    goto :goto_3

    .line 109
    :cond_5
    :goto_2
    move v4, v5

    .line 110
    :goto_3
    if-eqz v4, :cond_2

    .line 111
    .line 112
    move v3, v5

    .line 113
    :goto_4
    if-nez v3, :cond_8

    .line 114
    .line 115
    iget-object v3, p0, LI9/d;->i:LK9/j;

    .line 116
    .line 117
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    iget-object v3, v3, LK9/j;->c:Ljava/util/LinkedHashMap;

    .line 121
    .line 122
    invoke-virtual {v3, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    check-cast v3, LK9/j$a;

    .line 127
    .line 128
    if-eqz v3, :cond_6

    .line 129
    .line 130
    iget v3, v3, LK9/j$a;->d:I

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_6
    move v3, v6

    .line 134
    :goto_5
    if-lez v3, :cond_7

    .line 135
    .line 136
    goto :goto_6

    .line 137
    :cond_7
    move v5, v6

    .line 138
    :goto_6
    if-nez v5, :cond_8

    .line 139
    .line 140
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    goto/16 :goto_0

    .line 144
    .line 145
    :cond_8
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    goto/16 :goto_0

    .line 149
    .line 150
    :cond_9
    new-instance p0, Lkotlin/Pair;

    .line 151
    .line 152
    invoke-direct {p0, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    return-object p0
.end method

.method public final T()Z
    .locals 1

    .line 1
    iget-object p0, p0, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 2
    .line 3
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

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

.method public final W(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Z)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_15

    .line 6
    .line 7
    array-length v0, v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto/16 :goto_7

    .line 11
    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    aget-object v0, v0, v2

    .line 21
    .line 22
    move-object v5, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move-object v5, v1

    .line 25
    :goto_0
    if-eqz v5, :cond_2

    .line 26
    .line 27
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    move-object v0, v1

    .line 33
    :goto_1
    if-eqz v0, :cond_5

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_3

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_3
    if-eqz v5, :cond_4

    .line 43
    .line 44
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    goto :goto_3

    .line 49
    :cond_4
    move-object v0, v1

    .line 50
    goto :goto_3

    .line 51
    :cond_5
    :goto_2
    if-eqz v5, :cond_4

    .line 52
    .line 53
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    :goto_3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    if-eqz v5, :cond_6

    .line 65
    .line 66
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    :cond_6
    if-eqz v5, :cond_7

    .line 70
    .line 71
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    if-eqz v2, :cond_7

    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getUniversalCloudId()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    :cond_7
    if-eqz v5, :cond_8

    .line 81
    .line 82
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    :cond_8
    if-eqz v5, :cond_9

    .line 86
    .line 87
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    :cond_9
    if-eqz v5, :cond_a

    .line 91
    .line 92
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    if-eqz v2, :cond_a

    .line 97
    .line 98
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    :cond_a
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    const/16 v8, 0xe

    .line 105
    .line 106
    if-eqz v5, :cond_14

    .line 107
    .line 108
    if-eqz v0, :cond_14

    .line 109
    .line 110
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_b

    .line 115
    .line 116
    goto/16 :goto_6

    .line 117
    .line 118
    :cond_b
    iget-boolean v0, p0, LI9/d;->c:Z

    .line 119
    .line 120
    if-eqz v0, :cond_d

    .line 121
    .line 122
    if-eqz p2, :cond_c

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_c
    new-instance p0, Ljava/lang/Exception;

    .line 126
    .line 127
    const-string p1, "Import - SmartPlaylist cannot be edited"

    .line 128
    .line 129
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p0

    .line 133
    :cond_d
    :goto_4
    invoke-virtual {p0, v5}, LI9/d;->D(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_e

    .line 138
    .line 139
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, LI9/d;->Z()V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_e
    new-instance v2, LI9/d$i;

    .line 147
    .line 148
    const/4 v7, 0x0

    .line 149
    move-object v3, p0

    .line 150
    move-object v4, p1

    .line 151
    move v6, p2

    .line 152
    invoke-direct/range {v2 .. v7}, LI9/d$i;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLkotlin/coroutines/Continuation;)V

    .line 153
    .line 154
    .line 155
    instance-of p0, v5, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 156
    .line 157
    const/4 p1, 0x3

    .line 158
    iget-object p2, v3, LI9/d;->o:LUj/d;

    .line 159
    .line 160
    if-eqz p0, :cond_10

    .line 161
    .line 162
    new-instance p0, Lcom/apple/android/medialibrary/playlist/events/e;

    .line 163
    .line 164
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->START_PROCESSING_ITEMS:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 165
    .line 166
    invoke-direct {p0, v0}, Lcom/apple/android/medialibrary/playlist/events/f;-><init>(Lcom/apple/android/medialibrary/playlist/events/f$a;)V

    .line 167
    .line 168
    .line 169
    iget-object v0, v3, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 170
    .line 171
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSvQueryResults()Lcom/apple/android/medialibrary/results/l;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    if-eqz p0, :cond_f

    .line 179
    .line 180
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->i()[J

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    :cond_f
    new-instance p0, LI9/d$g;

    .line 185
    .line 186
    invoke-direct {p0, v2, v1}, LI9/d$g;-><init>(LI9/d$i;Lkotlin/coroutines/Continuation;)V

    .line 187
    .line 188
    .line 189
    invoke-static {p2, v1, v1, p0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    iput-object p0, v3, LI9/d;->t:LNj/a;

    .line 194
    .line 195
    return-void

    .line 196
    :cond_10
    instance-of p0, v5, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 197
    .line 198
    if-nez p0, :cond_12

    .line 199
    .line 200
    instance-of v0, v5, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 201
    .line 202
    if-nez v0, :cond_12

    .line 203
    .line 204
    instance-of v0, v5, Lcom/apple/android/music/mediaapi/models/Album;

    .line 205
    .line 206
    if-eqz v0, :cond_11

    .line 207
    .line 208
    goto :goto_5

    .line 209
    :cond_11
    new-instance p0, Ljava/lang/StringBuilder;

    .line 210
    .line 211
    const-string p1, "Not supported container "

    .line 212
    .line 213
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    iget-object p1, v3, LI9/d;->f:LEe/f;

    .line 224
    .line 225
    invoke-static {p1, p0, v1, v8}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :cond_12
    :goto_5
    if-eqz p0, :cond_13

    .line 230
    .line 231
    new-instance p0, Lcom/apple/android/medialibrary/playlist/events/e;

    .line 232
    .line 233
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->START_PROCESSING_ITEMS:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 234
    .line 235
    invoke-direct {p0, v0}, Lcom/apple/android/medialibrary/playlist/events/f;-><init>(Lcom/apple/android/medialibrary/playlist/events/f$a;)V

    .line 236
    .line 237
    .line 238
    iget-object v0, v3, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 239
    .line 240
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    :cond_13
    new-instance p0, LI9/d$h;

    .line 244
    .line 245
    invoke-direct {p0, v3, v4, v2, v1}, LI9/d$h;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LI9/d$i;Lkotlin/coroutines/Continuation;)V

    .line 246
    .line 247
    .line 248
    invoke-static {p2, v1, v1, p0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    iput-object p0, v3, LI9/d;->t:LNj/a;

    .line 253
    .line 254
    return-void

    .line 255
    :cond_14
    :goto_6
    move-object v3, p0

    .line 256
    iget-object p0, v3, LI9/d;->f:LEe/f;

    .line 257
    .line 258
    const-string p1, "selectContainer container is null"

    .line 259
    .line 260
    invoke-static {p0, p1, v1, v8}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 261
    .line 262
    .line 263
    :cond_15
    :goto_7
    return-void
.end method

.method public final Y(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LI9/d;->a()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/apple/android/medialibrary/playlist/events/d;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->PROCESSING_COMPLETE:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 9
    .line 10
    invoke-direct {p1, v0}, Lcom/apple/android/medialibrary/playlist/events/f;-><init>(Lcom/apple/android/medialibrary/playlist/events/f$a;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LI9/d;->h:LI9/y;

    .line 14
    .line 15
    invoke-virtual {v0}, LI9/y;->g()I

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p0}, LI9/d;->Z()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final Z()V
    .locals 3

    .line 1
    iget-object v0, p0, LI9/d;->i:LK9/j;

    .line 2
    .line 3
    invoke-virtual {v0}, LK9/j;->b()LK9/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LK9/i;->a()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, LI9/d;->h:LI9/y;

    .line 12
    .line 13
    invoke-virtual {v1}, LI9/y;->g()I

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, LI9/y;->g()I

    .line 17
    .line 18
    .line 19
    new-instance v2, Lcom/apple/android/medialibrary/playlist/events/c;

    .line 20
    .line 21
    invoke-virtual {v1}, LI9/y;->g()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    add-int/2addr v1, v0

    .line 26
    invoke-direct {v2, v1}, Lcom/apple/android/medialibrary/playlist/events/c;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 30
    .line 31
    invoke-virtual {p0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, LI9/d;->i:LK9/j;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, LI9/d;->h:LI9/y;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, LI9/y;->a(LK9/j;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/medialibrary/playlist/events/d;

    .line 9
    .line 10
    sget-object v2, Lcom/apple/android/medialibrary/playlist/events/f$a;->PROCESSING_COMPLETE:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 11
    .line 12
    invoke-direct {v1, v2}, Lcom/apple/android/medialibrary/playlist/events/f;-><init>(Lcom/apple/android/medialibrary/playlist/events/f$a;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, LI9/d;->h:LI9/y;

    .line 16
    .line 17
    invoke-virtual {v2}, LI9/y;->g()I

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, LK9/j;->a()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p0

    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception v1

    .line 32
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, LI9/d;->f:LEe/f;

    .line 36
    .line 37
    sget-object v2, LK6/a;->SESSION:LK6/a;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    const-string v1, ""

    .line 46
    .line 47
    :cond_0
    const/16 v3, 0xc

    .line 48
    .line 49
    invoke-static {p0, v1, v2, v3}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, LK9/j;->a()V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :goto_0
    invoke-virtual {v0}, LK9/j;->a()V

    .line 57
    .line 58
    .line 59
    throw p0
.end method

.method public final b()Lkotlin/Unit;
    .locals 3

    .line 1
    new-instance v0, LI9/j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LI9/j;-><init>(LI9/d;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x3

    .line 8
    iget-object p0, p0, LI9/d;->o:LUj/d;

    .line 9
    .line 10
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method public final c()Lkotlin/Unit;
    .locals 4

    .line 1
    new-instance v0, LI9/m;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LI9/m;-><init>(LI9/d;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x3

    .line 8
    iget-object v3, p0, LI9/d;->o:LUj/d;

    .line 9
    .line 10
    invoke-static {v3, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, LI9/d;->q:LNj/J0;

    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method public final d()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LI9/d;->x:LG9/g;

    .line 2
    .line 3
    iget-object p0, p0, LG9/g;->d:LG9/s;

    .line 4
    .line 5
    iget-object p0, p0, LG9/s;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/String;

    .line 12
    .line 13
    return-object p0
.end method

.method public final f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LI9/d;->i:LK9/j;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LK9/j;->c:Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, LK9/j$a;

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    iget p0, p0, LK9/j$a;->d:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move p0, p1

    .line 30
    :goto_0
    if-lez p0, :cond_1

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_1
    return p1
.end method

.method public final g(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 3

    .line 1
    const-string v0, "mediaApiResponse"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LI9/d$c;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, LI9/d$c;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x3

    .line 13
    iget-object v2, p0, LI9/d;->o:LUj/d;

    .line 14
    .line 15
    invoke-static {v2, v1, v1, v0, p1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, LI9/d;->t:LNj/a;

    .line 20
    .line 21
    return-void
.end method

.method public final getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, "propertyType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LI9/d;->T()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-string v1, ""

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object p0, p0, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p1}, LJ6/f$a;->a()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->getPlaylistProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    :goto_0
    if-eqz p1, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->getLength()J

    .line 46
    .line 47
    .line 48
    move-result-wide v2

    .line 49
    const-wide/16 v4, 0x0

    .line 50
    .line 51
    cmp-long p1, v2, v4

    .line 52
    .line 53
    if-lez p1, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 64
    .line 65
    .line 66
    return-object p1

    .line 67
    :cond_1
    return-object v1

    .line 68
    :cond_2
    const-string p0, "getPlaylistProperty"

    .line 69
    .line 70
    invoke-static {p0}, LI9/d;->V(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return-object v1
.end method

.method public final h()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LI9/d;->x:LG9/g;

    .line 2
    .line 3
    iget-object p0, p0, LG9/g;->d:LG9/s;

    .line 4
    .line 5
    iget-object p0, p0, LG9/s;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/String;

    .line 12
    .line 13
    return-object p0
.end method

.method public final i()Ljava/lang/Long;
    .locals 8

    .line 1
    iget-object p0, p0, LI9/d;->h:LI9/y;

    .line 2
    .line 3
    invoke-virtual {p0}, LI9/y;->g()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    move-wide v4, v1

    .line 11
    :goto_0
    if-ge v3, v0, :cond_2

    .line 12
    .line 13
    iget-object v6, p0, LI9/y;->a:LK9/h;

    .line 14
    .line 15
    iget-object v6, v6, LK9/h;->b:Lo8/b;

    .line 16
    .line 17
    invoke-interface {v6, v3}, Lo8/b;->d(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    check-cast v6, LK9/g;

    .line 22
    .line 23
    if-eqz v6, :cond_0

    .line 24
    .line 25
    iget-object v6, v6, LK9/g;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const/4 v6, 0x0

    .line 29
    :goto_1
    if-eqz v6, :cond_1

    .line 30
    .line 31
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    if-eqz v6, :cond_1

    .line 42
    .line 43
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 44
    .line 45
    .line 46
    move-result-wide v6

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    move-wide v6, v1

    .line 49
    :goto_2
    add-long/2addr v4, v6

    .line 50
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const/16 p0, 0x3e8

    .line 54
    .line 55
    int-to-long v0, p0

    .line 56
    div-long/2addr v4, v0

    .line 57
    new-instance p0, Ljava/lang/Long;

    .line 58
    .line 59
    invoke-direct {p0, v4, v5}, Ljava/lang/Long;-><init>(J)V

    .line 60
    .line 61
    .line 62
    return-object p0
.end method

.method public final isPlaylistVisible()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LI9/d;->T()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->isPlaylistVisible()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const-string p0, "isPlaylistVisible"

    .line 19
    .line 20
    invoke-static {p0}, LI9/d;->V(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final j(Ljava/lang/String;LK9/a;)Lkotlin/Unit;
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LI9/d;->p:LPj/c;

    .line 19
    .line 20
    sget-object v1, LNj/I;->LAZY:LNj/I;

    .line 21
    .line 22
    new-instance v2, LI9/n;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-direct {v2, p0, p2, p1, v3}, LI9/n;-><init>(LI9/d;LK9/a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    iget-object p0, p0, LI9/d;->o:LUj/d;

    .line 30
    .line 31
    invoke-static {p0, v3, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {v0, p0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method

.method public final k(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 2

    .line 1
    invoke-virtual {p0}, LI9/d;->T()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, LI9/d;->h:LI9/y;

    .line 9
    .line 10
    iget-object p0, p0, LI9/y;->a:LK9/h;

    .line 11
    .line 12
    iget-object p0, p0, LK9/h;->b:Lo8/b;

    .line 13
    .line 14
    invoke-interface {p0, p1}, Lo8/b;->d(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, LK9/g;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, LK9/g;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_0
    return-object v1
.end method

.method public final l(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$l;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {p0}, LI9/d;->Q(LI9/d;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LI9/d;->j:LNj/j0;

    .line 5
    .line 6
    new-instance v1, LI9/u;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, p0, p1, v2}, LI9/u;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    iget-object p0, p0, LI9/d;->o:LUj/d;

    .line 14
    .line 15
    invoke-static {p0, v0, v2, v1, p1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0, p2}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 24
    .line 25
    if-ne p0, p1, :cond_0

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method

.method public final m(Ljava/util/ArrayList;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZIIZLgi/c;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move-object/from16 v0, p7

    .line 6
    .line 7
    iget-object v2, v1, LI9/d;->f:LEe/f;

    .line 8
    .line 9
    instance-of v3, v0, LI9/r;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, LI9/r;

    .line 15
    .line 16
    iget v4, v3, LI9/r;->l:I

    .line 17
    .line 18
    const/high16 v5, -0x80000000

    .line 19
    .line 20
    and-int v7, v4, v5

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v4, v5

    .line 25
    iput v4, v3, LI9/r;->l:I

    .line 26
    .line 27
    :goto_0
    move-object v7, v3

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v3, LI9/r;

    .line 30
    .line 31
    invoke-direct {v3, v1, v0}, LI9/r;-><init>(LI9/d;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v0, v7, LI9/r;->j:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v3, v7, LI9/r;->l:I

    .line 40
    .line 41
    const/16 v9, 0xe

    .line 42
    .line 43
    const/4 v10, 0x0

    .line 44
    const/4 v13, 0x0

    .line 45
    const/4 v14, 0x1

    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    if-ne v3, v14, :cond_1

    .line 49
    .line 50
    iget v1, v7, LI9/r;->h:I

    .line 51
    .line 52
    iget-boolean v2, v7, LI9/r;->f:Z

    .line 53
    .line 54
    iget v3, v7, LI9/r;->g:I

    .line 55
    .line 56
    iget-boolean v4, v7, LI9/r;->e:Z

    .line 57
    .line 58
    iget-object v5, v7, LI9/r;->d:Lkotlin/jvm/internal/B;

    .line 59
    .line 60
    iget-object v6, v7, LI9/r;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 61
    .line 62
    iget-object v8, v7, LI9/r;->b:Ljava/util/List;

    .line 63
    .line 64
    check-cast v8, Ljava/util/List;

    .line 65
    .line 66
    iget-object v7, v7, LI9/r;->a:LI9/d;

    .line 67
    .line 68
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    move v11, v1

    .line 72
    move v13, v2

    .line 73
    move v12, v3

    .line 74
    move-object v2, v5

    .line 75
    move-object v1, v7

    .line 76
    const-wide/16 v16, 0x0

    .line 77
    .line 78
    move v5, v4

    .line 79
    move-object v4, v6

    .line 80
    goto/16 :goto_9

    .line 81
    .line 82
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 85
    .line 86
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw v0

    .line 90
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 94
    .line 95
    .line 96
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 104
    .line 105
    .line 106
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-instance v3, Ljava/util/HashMap;

    .line 111
    .line 112
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 113
    .line 114
    .line 115
    new-instance v4, Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 118
    .line 119
    .line 120
    :cond_3
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    const/4 v15, 0x2

    .line 125
    if-eqz v5, :cond_f

    .line 126
    .line 127
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    const-wide/16 v16, 0x0

    .line 132
    .line 133
    const-string v11, "next(...)"

    .line 134
    .line 135
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 139
    .line 140
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 141
    .line 142
    .line 143
    move-result-object v11

    .line 144
    instance-of v12, v11, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 145
    .line 146
    if-eqz v12, :cond_4

    .line 147
    .line 148
    check-cast v11, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_4
    move-object v11, v10

    .line 152
    :goto_3
    if-eqz v11, :cond_6

    .line 153
    .line 154
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v12

    .line 158
    if-nez v12, :cond_5

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_5
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 162
    .line 163
    .line 164
    move-result v12

    .line 165
    if-ne v12, v15, :cond_6

    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_6
    :goto_4
    if-eqz v11, :cond_8

    .line 169
    .line 170
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v12

    .line 174
    if-nez v12, :cond_7

    .line 175
    .line 176
    goto :goto_6

    .line 177
    :cond_7
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    if-ne v12, v14, :cond_8

    .line 182
    .line 183
    :goto_5
    move v12, v14

    .line 184
    goto :goto_7

    .line 185
    :cond_8
    :goto_6
    move v12, v13

    .line 186
    :goto_7
    iget-boolean v15, v1, LI9/d;->d:Z

    .line 187
    .line 188
    if-eqz v15, :cond_9

    .line 189
    .line 190
    if-eqz v11, :cond_9

    .line 191
    .line 192
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getAssetAdamId()J

    .line 193
    .line 194
    .line 195
    move-result-wide v18

    .line 196
    cmp-long v11, v18, v16

    .line 197
    .line 198
    if-nez v11, :cond_9

    .line 199
    .line 200
    if-eqz v12, :cond_9

    .line 201
    .line 202
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 203
    .line 204
    .line 205
    move-result v11

    .line 206
    if-ne v11, v14, :cond_9

    .line 207
    .line 208
    const-string v0, "trying to add uploaded item to collaborative playlist."

    .line 209
    .line 210
    invoke-static {v2, v0, v10, v9}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 211
    .line 212
    .line 213
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
    .line 215
    return-object v0

    .line 216
    :cond_9
    if-eqz v12, :cond_a

    .line 217
    .line 218
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 219
    .line 220
    .line 221
    move-result-object v11

    .line 222
    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v11

    .line 226
    goto :goto_8

    .line 227
    :cond_a
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v11

    .line 231
    :goto_8
    if-eqz v11, :cond_e

    .line 232
    .line 233
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    if-nez v12, :cond_b

    .line 240
    .line 241
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 242
    .line 243
    .line 244
    move-result-object v12

    .line 245
    if-eqz v12, :cond_d

    .line 246
    .line 247
    :cond_b
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 248
    .line 249
    .line 250
    move-result-object v12

    .line 251
    if-nez v12, :cond_c

    .line 252
    .line 253
    goto/16 :goto_2

    .line 254
    .line 255
    :cond_c
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    .line 256
    .line 257
    .line 258
    move-result-wide v18

    .line 259
    cmp-long v12, v18, v16

    .line 260
    .line 261
    if-nez v12, :cond_3

    .line 262
    .line 263
    :cond_d
    invoke-virtual {v3, v11, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    goto/16 :goto_2

    .line 267
    .line 268
    :cond_e
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 269
    .line 270
    .line 271
    goto/16 :goto_2

    .line 272
    .line 273
    :cond_f
    const-wide/16 v16, 0x0

    .line 274
    .line 275
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-eqz v0, :cond_10

    .line 280
    .line 281
    const-string v0, "mediaEntities list is empty"

    .line 282
    .line 283
    invoke-static {v2, v0, v10, v9}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 284
    .line 285
    .line 286
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 287
    .line 288
    return-object v0

    .line 289
    :cond_10
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 290
    .line 291
    .line 292
    new-instance v0, Ljava/util/ArrayList;

    .line 293
    .line 294
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v3}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    check-cast v2, Ljava/util/Collection;

    .line 302
    .line 303
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 304
    .line 305
    .line 306
    iget-object v0, v1, LI9/d;->k:LXj/b;

    .line 307
    .line 308
    new-instance v2, LI9/s;

    .line 309
    .line 310
    invoke-direct {v2, v1, v3, v6, v10}, LI9/s;-><init>(LI9/d;Ljava/util/HashMap;Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)V

    .line 311
    .line 312
    .line 313
    iget-object v3, v1, LI9/d;->o:LUj/d;

    .line 314
    .line 315
    invoke-static {v3, v0, v10, v2, v15}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    iput-object v0, v1, LI9/d;->s:LNj/J0;

    .line 320
    .line 321
    invoke-virtual {v1, v4}, LI9/d;->S(Ljava/util/ArrayList;)Lkotlin/Pair;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    check-cast v0, Ljava/util/List;

    .line 330
    .line 331
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 332
    .line 333
    .line 334
    move-result v11

    .line 335
    new-instance v2, Lkotlin/jvm/internal/B;

    .line 336
    .line 337
    invoke-direct {v2}, Lkotlin/jvm/internal/B;-><init>()V

    .line 338
    .line 339
    .line 340
    iput-boolean v14, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 341
    .line 342
    if-lez v11, :cond_11

    .line 343
    .line 344
    new-instance v5, Ljava/util/concurrent/Semaphore;

    .line 345
    .line 346
    invoke-direct {v5, v13}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    check-cast v0, Ljava/util/List;

    .line 354
    .line 355
    new-instance v12, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;

    .line 356
    .line 357
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 358
    .line 359
    .line 360
    move-result v15

    .line 361
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    move v4, v0

    .line 366
    new-instance v0, LI9/a;

    .line 367
    .line 368
    move v13, v4

    .line 369
    move/from16 v4, p4

    .line 370
    .line 371
    invoke-direct/range {v0 .. v5}, LI9/a;-><init>(LI9/d;Lkotlin/jvm/internal/B;Lkotlin/Pair;ILjava/util/concurrent/Semaphore;)V

    .line 372
    .line 373
    .line 374
    invoke-direct {v12, v15, v13, v0}, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;-><init>(IILcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;)V

    .line 375
    .line 376
    .line 377
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    iget-object v0, v1, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 385
    .line 386
    invoke-virtual {v0, v12}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 390
    .line 391
    sget-object v0, LXj/b;->b:LXj/b;

    .line 392
    .line 393
    new-instance v3, LI9/t;

    .line 394
    .line 395
    invoke-direct {v3, v5, v10}, LI9/t;-><init>(Ljava/util/concurrent/Semaphore;Lkotlin/coroutines/Continuation;)V

    .line 396
    .line 397
    .line 398
    iput-object v1, v7, LI9/r;->a:LI9/d;

    .line 399
    .line 400
    iput-object v6, v7, LI9/r;->b:Ljava/util/List;

    .line 401
    .line 402
    move-object/from16 v4, p2

    .line 403
    .line 404
    iput-object v4, v7, LI9/r;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 405
    .line 406
    iput-object v2, v7, LI9/r;->d:Lkotlin/jvm/internal/B;

    .line 407
    .line 408
    move/from16 v5, p3

    .line 409
    .line 410
    iput-boolean v5, v7, LI9/r;->e:Z

    .line 411
    .line 412
    move/from16 v12, p5

    .line 413
    .line 414
    iput v12, v7, LI9/r;->g:I

    .line 415
    .line 416
    move/from16 v13, p6

    .line 417
    .line 418
    iput-boolean v13, v7, LI9/r;->f:Z

    .line 419
    .line 420
    iput v11, v7, LI9/r;->h:I

    .line 421
    .line 422
    iput v14, v7, LI9/r;->l:I

    .line 423
    .line 424
    invoke-static {v0, v3, v7}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    if-ne v0, v8, :cond_12

    .line 429
    .line 430
    return-object v8

    .line 431
    :cond_11
    move-object/from16 v4, p2

    .line 432
    .line 433
    move/from16 v5, p3

    .line 434
    .line 435
    move/from16 v12, p5

    .line 436
    .line 437
    move/from16 v13, p6

    .line 438
    .line 439
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    const-string v3, "Select entity"

    .line 448
    .line 449
    invoke-static {v3, v0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    iget-object v3, v1, LI9/d;->g:Ljava/lang/String;

    .line 454
    .line 455
    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 456
    .line 457
    .line 458
    move-result v0

    .line 459
    invoke-static {v0}, LNj/K;->c(I)V

    .line 460
    .line 461
    .line 462
    :cond_12
    move-object v8, v6

    .line 463
    :goto_9
    if-eqz v11, :cond_14

    .line 464
    .line 465
    iget-boolean v0, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 466
    .line 467
    if-eqz v0, :cond_13

    .line 468
    .line 469
    goto :goto_a

    .line 470
    :cond_13
    const/4 v14, 0x0

    .line 471
    :cond_14
    :goto_a
    iget-object v0, v1, LI9/d;->g:Ljava/lang/String;

    .line 472
    .line 473
    if-eqz v14, :cond_1f

    .line 474
    .line 475
    if-eqz v4, :cond_15

    .line 476
    .line 477
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    goto :goto_b

    .line 482
    :cond_15
    move-object v0, v10

    .line 483
    :goto_b
    if-eqz v0, :cond_18

    .line 484
    .line 485
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 486
    .line 487
    .line 488
    move-result v0

    .line 489
    if-nez v0, :cond_16

    .line 490
    .line 491
    goto :goto_c

    .line 492
    :cond_16
    if-eqz v4, :cond_17

    .line 493
    .line 494
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v0

    .line 498
    goto :goto_d

    .line 499
    :cond_17
    move-object v0, v10

    .line 500
    goto :goto_d

    .line 501
    :cond_18
    :goto_c
    if-eqz v4, :cond_17

    .line 502
    .line 503
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    :goto_d
    check-cast v8, Ljava/lang/Iterable;

    .line 508
    .line 509
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 510
    .line 511
    .line 512
    move-result-object v2

    .line 513
    :cond_19
    :goto_e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 514
    .line 515
    .line 516
    move-result v3

    .line 517
    if-eqz v3, :cond_1e

    .line 518
    .line 519
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v3

    .line 523
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 524
    .line 525
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v4

    .line 529
    if-eqz v4, :cond_1d

    .line 530
    .line 531
    if-nez v0, :cond_1a

    .line 532
    .line 533
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v4

    .line 537
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    goto :goto_f

    .line 541
    :cond_1a
    move-object v4, v0

    .line 542
    :goto_f
    iget-object v6, v1, LI9/d;->i:LK9/j;

    .line 543
    .line 544
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v7

    .line 551
    if-eqz v7, :cond_1c

    .line 552
    .line 553
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 554
    .line 555
    .line 556
    move-result-object v8

    .line 557
    if-eqz v8, :cond_1b

    .line 558
    .line 559
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 560
    .line 561
    .line 562
    move-result-wide v14

    .line 563
    move-wide/from16 p3, v14

    .line 564
    .line 565
    :goto_10
    move-object/from16 p5, v3

    .line 566
    .line 567
    move-object/from16 p2, v4

    .line 568
    .line 569
    move-object/from16 p0, v6

    .line 570
    .line 571
    move-object/from16 p1, v7

    .line 572
    .line 573
    move/from16 p6, v12

    .line 574
    .line 575
    goto :goto_11

    .line 576
    :cond_1b
    move-wide/from16 p3, v16

    .line 577
    .line 578
    goto :goto_10

    .line 579
    :goto_11
    invoke-virtual/range {p0 .. p6}, LK9/j;->c(Ljava/lang/String;Ljava/lang/String;JLcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 580
    .line 581
    .line 582
    move/from16 v12, p6

    .line 583
    .line 584
    goto :goto_e

    .line 585
    :cond_1c
    move-object v3, v6

    .line 586
    iget-object v3, v3, LK9/j;->a:LEe/f;

    .line 587
    .line 588
    if-eqz v3, :cond_19

    .line 589
    .line 590
    const-string v4, "Id cannot be null when inserting to selection"

    .line 591
    .line 592
    invoke-static {v3, v4, v10, v9}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 593
    .line 594
    .line 595
    goto :goto_e

    .line 596
    :cond_1d
    iget-object v3, v1, LI9/d;->f:LEe/f;

    .line 597
    .line 598
    const-string v4, "Id cannot be null in addEntities"

    .line 599
    .line 600
    invoke-static {v3, v4, v10, v9}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 601
    .line 602
    .line 603
    goto :goto_e

    .line 604
    :cond_1e
    if-eqz v13, :cond_1f

    .line 605
    .line 606
    invoke-virtual {v1, v5}, LI9/d;->Y(Z)V

    .line 607
    .line 608
    .line 609
    :cond_1f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 610
    .line 611
    return-object v0
.end method

.method public final makePlaylistVisible(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LI9/d;->T()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :try_start_0
    iget-object p0, p0, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->makePlaylistVisible(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catch_0
    move-exception p0

    .line 18
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance p1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v0, "makePlaylistVisible I believe faulting not implemented message: "

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, LI9/d;->V(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    const-string p0, "makePlaylistVisible"

    .line 41
    .line 42
    invoke-static {p0}, LI9/d;->V(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final moveItemToIdx(II)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {p0}, LI9/d;->Q(LI9/d;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LI9/d;->h:LI9/y;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, LI9/y;->f(II)V

    .line 7
    .line 8
    .line 9
    sget-object p1, LK9/b;->MOVE:LK9/b;

    .line 10
    .line 11
    const/16 p2, 0xe

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-static {p0, p1, v0, v0, p2}, LI9/d;->X(LI9/d;LK9/b;Ljava/util/List;Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception p1

    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    sget-object p2, LK6/a;->SESSION:LK6/a;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    const-string p1, ""

    .line 31
    .line 32
    :cond_0
    const/16 v0, 0xc

    .line 33
    .line 34
    iget-object p0, p0, LI9/d;->f:LEe/f;

    .line 35
    .line 36
    invoke-static {p0, p1, p2, v0}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final n(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI9/d;->j:LNj/j0;

    .line 7
    .line 8
    new-instance v1, LI9/d$d;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, p0, p1, p2, v2}, LI9/d$d;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x2

    .line 15
    iget-object p0, p0, LI9/d;->o:LUj/d;

    .line 16
    .line 17
    invoke-static {p0, v0, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final numOfItems()I
    .locals 0

    .line 1
    iget-object p0, p0, LI9/d;->h:LI9/y;

    .line 2
    .line 3
    invoke-virtual {p0}, LI9/y;->g()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final o(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    iget-object p0, p0, LI9/d;->i:LK9/j;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LK9/j;->c:Ljava/util/LinkedHashMap;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, LK9/j$a;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    iget p0, p0, LK9/j$a;->d:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move p0, v0

    .line 23
    :goto_0
    if-lez p0, :cond_1

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_1
    return v0
.end method

.method public final p()Z
    .locals 0

    .line 1
    iget-object p0, p0, LI9/d;->h:LI9/y;

    .line 2
    .line 3
    iget-object p0, p0, LI9/y;->a:LK9/h;

    .line 4
    .line 5
    iget-object p0, p0, LK9/h;->b:Lo8/b;

    .line 6
    .line 7
    invoke-interface {p0}, Lo8/b;->g()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final playlistPersistentID()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LI9/d;->T()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->persistentID()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    return-wide v0

    .line 18
    :cond_0
    iget-wide v0, p0, LI9/d;->b:J

    .line 19
    .line 20
    return-wide v0
.end method

.method public final q(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, LI9/d;->Q(LI9/d;)V

    .line 5
    .line 6
    .line 7
    :try_start_0
    iget-object v0, p0, LI9/d;->h:LI9/y;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, LI9/y;->h(Ljava/util/List;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catch_0
    move-exception p1

    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    sget-object v0, LK6/a;->SESSION:LK6/a;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    const-string p1, ""

    .line 26
    .line 27
    :cond_0
    const/16 v1, 0xc

    .line 28
    .line 29
    iget-object p0, p0, LI9/d;->f:LEe/f;

    .line 30
    .line 31
    invoke-static {p0, p1, v0, v1}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final r(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$m;)Lkotlin/Unit;
    .locals 3

    .line 1
    iget-object v0, p0, LI9/d;->h:LI9/y;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, v0, LI9/y;->a:LK9/h;

    .line 4
    .line 5
    iget-object v1, v1, LK9/h;->b:Lo8/b;

    .line 6
    .line 7
    invoke-interface {v1}, Lo8/b;->g()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, v0, LI9/y;->a:LK9/h;

    .line 14
    .line 15
    iget-object v1, v1, LK9/h;->b:Lo8/b;

    .line 16
    .line 17
    invoke-interface {v1}, Lo8/b;->h()V

    .line 18
    .line 19
    .line 20
    iget-object v1, v0, LI9/y;->a:LK9/h;

    .line 21
    .line 22
    iget-object v1, v1, LK9/h;->b:Lo8/b;

    .line 23
    .line 24
    invoke-static {v1}, LI9/y;->d(Lo8/b;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {v0}, LI9/y;->g()I

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p0, v0}, LI9/d;->Y(Z)V

    .line 32
    .line 33
    .line 34
    sget-object v0, LK9/b;->REDO:LK9/b;

    .line 35
    .line 36
    const/16 v1, 0xe

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-static {p0, v0, v2, v2, v1}, LI9/d;->X(LI9/d;LK9/b;Ljava/util/List;Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, LNj/u0;->i(Lei/e;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    sget-object p1, LK6/a;->SESSION:LK6/a;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-nez v0, :cond_1

    .line 61
    .line 62
    const-string v0, ""

    .line 63
    .line 64
    :cond_1
    const/16 v1, 0xc

    .line 65
    .line 66
    iget-object p0, p0, LI9/d;->f:LEe/f;

    .line 67
    .line 68
    invoke-static {p0, v0, p1, v1}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 69
    .line 70
    .line 71
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0
.end method

.method public final release()V
    .locals 5

    .line 1
    iget-object v0, p0, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI9/d;->n:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, LI9/d;->l:LNj/j0;

    .line 18
    .line 19
    new-instance v1, LI9/d$b;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-direct {v1, p0, v2}, LI9/d$b;-><init>(LI9/d;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    iget-object v4, p0, LI9/d;->a:LNj/G;

    .line 27
    .line 28
    invoke-static {v4, v0, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, LC9/k;

    .line 33
    .line 34
    const/4 v2, 0x2

    .line 35
    invoke-direct {v1, p0, v2}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final removeItemAtIdx(I)V
    .locals 0

    .line 1
    invoke-static {p0}, LI9/d;->Q(LI9/d;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    filled-new-array {p1}, [Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, LI9/d;->q(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final s()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LJ6/f$a;->PLAYLIST_NAME:LJ6/f$a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI9/d;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final sessionLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;
    .locals 3

    .line 1
    const-string v0, "propertyType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 10
    .line 11
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 14
    .line 15
    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 19
    .line 20
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, LI9/d;->T()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    sget-object p0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 33
    .line 34
    invoke-virtual {p2, p0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string p2, "getBytes(...)"

    .line 39
    .line 40
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    array-length p2, p0

    .line 44
    const/4 v0, 0x1

    .line 45
    invoke-static {p0, p2, v0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->create([BIZ)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1}, LJ6/f$a;->a()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    invoke-virtual {p2, p1, p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->setPlaylistProperty(ILcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 62
    .line 63
    .line 64
    new-instance p0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 71
    .line 72
    .line 73
    return-object p0

    .line 74
    :cond_0
    const-string p0, "setPlaylistProperty"

    .line 75
    .line 76
    invoke-static {p0}, LI9/d;->V(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    return-object v0

    .line 80
    :cond_1
    const-string p0, "setPlaylistProperty maybe session null"

    .line 81
    .line 82
    invoke-static {p0}, LI9/d;->V(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-object v0
.end method

.method public final t(LJ9/a$a;)V
    .locals 0

    .line 1
    const-string p0, "moveState"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object p0, LJ9/a$a;->END:LJ9/a$a;

    .line 10
    .line 11
    if-ne p1, p0, :cond_0

    .line 12
    .line 13
    sget-object p0, LJ9/a$a;->START:LJ9/a$a;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final u(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$s;)Lkotlin/Unit;
    .locals 3

    .line 1
    iget-object v0, p0, LI9/d;->h:LI9/y;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, v0, LI9/y;->a:LK9/h;

    .line 4
    .line 5
    iget-object v1, v1, LK9/h;->b:Lo8/b;

    .line 6
    .line 7
    invoke-interface {v1}, Lo8/b;->c()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, v0, LI9/y;->a:LK9/h;

    .line 14
    .line 15
    iget-object v1, v1, LK9/h;->b:Lo8/b;

    .line 16
    .line 17
    invoke-interface {v1}, Lo8/b;->i()V

    .line 18
    .line 19
    .line 20
    iget-object v1, v0, LI9/y;->a:LK9/h;

    .line 21
    .line 22
    iget-object v1, v1, LK9/h;->b:Lo8/b;

    .line 23
    .line 24
    invoke-static {v1}, LI9/y;->d(Lo8/b;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {v0}, LI9/y;->g()I

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p0, v0}, LI9/d;->Y(Z)V

    .line 32
    .line 33
    .line 34
    sget-object v0, LK9/b;->UNDO:LK9/b;

    .line 35
    .line 36
    const/16 v1, 0xe

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-static {p0, v0, v2, v2, v1}, LI9/d;->X(LI9/d;LK9/b;Ljava/util/List;Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, LNj/u0;->i(Lei/e;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    sget-object p1, LK6/a;->SESSION:LK6/a;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-nez v0, :cond_1

    .line 61
    .line 62
    const-string v0, ""

    .line 63
    .line 64
    :cond_1
    const/16 v1, 0xc

    .line 65
    .line 66
    iget-object p0, p0, LI9/d;->f:LEe/f;

    .line 67
    .line 68
    invoke-static {p0, v0, p1, v1}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 69
    .line 70
    .line 71
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0
.end method

.method public final v()Lcom/apple/android/music/model/CoverArtworkRecipe;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/model/CoverArtworkRecipe;->Companion:Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;

    .line 2
    .line 3
    sget-object v1, LJ6/f$a;->PLAYLIST_COVER_ARTWORK_RECIPE:LJ6/f$a;

    .line 4
    .line 5
    invoke-virtual {p0, v1}, LI9/d;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;->createCoverArtworkRecipe(Ljava/lang/String;)Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final w(Lcom/apple/android/music/model/CoverArtworkRecipe;)V
    .locals 2

    .line 1
    const-string v0, "recipe"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LJ6/f$a;->PLAYLIST_COVER_ARTWORK_RECIPE:LJ6/f$a;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/model/CoverArtworkRecipe;->pack()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0, v0, v1}, LI9/d;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/CoverArtworkRecipe;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final x(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LI9/d$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LI9/d$e;

    .line 7
    .line 8
    iget v1, v0, LI9/d$e;->c:I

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
    iput v1, v0, LI9/d$e;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LI9/d$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LI9/d$e;-><init>(LI9/d;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LI9/d$e;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LI9/d$e;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, LI9/d;->l:LNj/j0;

    .line 52
    .line 53
    new-instance v2, LI9/d$f;

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-direct {v2, p0, v4}, LI9/d$f;-><init>(LI9/d;Lkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    const/4 v5, 0x2

    .line 60
    iget-object v6, p0, LI9/d;->a:LNj/G;

    .line 61
    .line 62
    invoke-static {v6, p1, v4, v2, v5}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object p1, p0, LI9/d;->v:LNj/O;

    .line 67
    .line 68
    iput v3, v0, LI9/d$e;->c:I

    .line 69
    .line 70
    invoke-virtual {p1, v0}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v1, :cond_3

    .line 75
    .line 76
    return-object v1

    .line 77
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/android/medialibrary/results/c;

    .line 78
    .line 79
    if-nez p1, :cond_4

    .line 80
    .line 81
    new-instance p0, Lcom/apple/android/medialibrary/results/c;

    .line 82
    .line 83
    new-instance p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 84
    .line 85
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->SavingPlaylistBusy:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 86
    .line 87
    invoke-direct {p1, v0}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 88
    .line 89
    .line 90
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/c;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 91
    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_4
    return-object p1
.end method

.method public final y()LJ9/a$c;
    .locals 1

    .line 1
    iget-object p0, p0, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "get(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, LJ9/a$c;

    .line 13
    .line 14
    return-object p0
.end method

.method public final z()LK9/i;
    .locals 0

    .line 1
    iget-object p0, p0, LI9/d;->i:LK9/j;

    .line 2
    .line 3
    invoke-virtual {p0}, LK9/j;->b()LK9/i;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
