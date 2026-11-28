.class public interface abstract LJ9/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ9/a$a;,
        LJ9/a$b;,
        LJ9/a$c;
    }
.end annotation


# direct methods
.method public static synthetic e(LJ9/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V
    .locals 1

    .line 1
    and-int/lit8 v0, p4, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    const/4 p3, -0x1

    .line 11
    :cond_1
    invoke-interface {p0, p1, p2, p3}, LJ9/a;->E(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public abstract A(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
.end method

.method public abstract B()Z
.end method

.method public abstract C()Z
.end method

.method public abstract D(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
.end method

.method public abstract E(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
.end method

.method public abstract F(Ljava/lang/String;)V
.end method

.method public abstract G()V
.end method

.method public abstract a()V
.end method

.method public abstract b()Lkotlin/Unit;
.end method

.method public abstract c()Lkotlin/Unit;
.end method

.method public abstract d()Ljava/lang/String;
.end method

.method public abstract f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
.end method

.method public abstract g(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
.end method

.method public abstract getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;
.end method

.method public abstract h()Ljava/lang/String;
.end method

.method public abstract i()Ljava/lang/Long;
.end method

.method public abstract isPlaylistVisible()Z
.end method

.method public abstract j(Ljava/lang/String;LK9/a;)Lkotlin/Unit;
.end method

.method public abstract k(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;
.end method

.method public abstract l(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$l;)Ljava/lang/Object;
.end method

.method public abstract m(Ljava/util/ArrayList;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZIIZLgi/c;)Ljava/lang/Object;
.end method

.method public abstract makePlaylistVisible(Z)V
.end method

.method public abstract moveItemToIdx(II)V
.end method

.method public abstract n(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
.end method

.method public abstract numOfItems()I
.end method

.method public abstract o(Ljava/lang/String;)Z
.end method

.method public abstract p()Z
.end method

.method public abstract playlistPersistentID()J
.end method

.method public abstract q(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract r(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$m;)Lkotlin/Unit;
.end method

.method public abstract release()V
.end method

.method public abstract removeItemAtIdx(I)V
.end method

.method public abstract s()Ljava/lang/String;
.end method

.method public abstract sessionLiveData()Landroidx/lifecycle/MutableLiveData;
.end method

.method public abstract setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;
.end method

.method public abstract t(LJ9/a$a;)V
.end method

.method public abstract u(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$s;)Lkotlin/Unit;
.end method

.method public abstract v()Lcom/apple/android/music/model/CoverArtworkRecipe;
.end method

.method public abstract w(Lcom/apple/android/music/model/CoverArtworkRecipe;)V
.end method

.method public abstract x(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
.end method

.method public abstract y()LJ9/a$c;
.end method

.method public abstract z()LK9/i;
.end method
