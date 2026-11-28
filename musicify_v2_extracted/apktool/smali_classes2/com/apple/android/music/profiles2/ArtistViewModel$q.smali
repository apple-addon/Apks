.class public final Lcom/apple/android/music/profiles2/ArtistViewModel$q;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles2/ArtistViewModel;->toggleArtistFavorite()Lcom/apple/android/music/profiles2/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.profiles2.ArtistViewModel$toggleArtistFavorite$1"
    f = "ArtistViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/profiles2/ArtistViewModel;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "I",
            "Lcom/apple/android/music/profiles2/ArtistViewModel;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/profiles2/ArtistViewModel$q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->b:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->c:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->d:Z

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->c:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 4
    .line 5
    iget-boolean v4, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->d:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->b:I

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles2/ArtistViewModel$q;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/profiles2/ArtistViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getLikeState()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    new-instance v2, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-direct {v2, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v2, v1

    .line 26
    :goto_0
    const/4 v0, 0x1

    .line 27
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 28
    .line 29
    .line 30
    move-result-object v3
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    iget v4, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->b:I

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    :try_start_1
    invoke-virtual {v3, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setLikeState(I)V

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-static {p1, v1, v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    instance-of v5, v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 43
    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move-object v3, v1

    .line 50
    :goto_1
    if-nez v3, :cond_3

    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :cond_3
    invoke-static {v4}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-static {v3, v5, v4, v0}, LF9/o;->v(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;IZ)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :catch_0
    invoke-static {}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    if-eqz v2, :cond_4

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_4

    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setLikeState(I)V

    .line 79
    .line 80
    .line 81
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->c:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 82
    .line 83
    invoke-static {p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$get_isArtistFavorite$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)LQj/j0;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iget-boolean p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$q;->d:Z

    .line 88
    .line 89
    xor-int/2addr p0, v0

    .line 90
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-interface {v2, p0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-static {p1, v1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$setPendingFavoriteWrite$p(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Boolean;)V

    .line 98
    .line 99
    .line 100
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0

    .line 103
    :catch_1
    move-exception p0

    .line 104
    throw p0
.end method
