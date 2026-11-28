.class public interface abstract LJ6/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ6/f$a;,
        LJ6/f$b;
    }
.end annotation


# virtual methods
.method public abstract addEntities(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract addEntities(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ")V"
        }
    .end annotation
.end method

.method public abstract addEntity(LM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V
.end method

.method public abstract addEntity(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract discardActiveSession()V
.end method

.method public abstract getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
.end method

.method public abstract getItemsSizeFromCurrentSession()I
.end method

.method public abstract getPlaylistItemsIdsToSave()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;
.end method

.method public abstract isPlaylistVisible()Z
.end method

.method public abstract isSaved()Z
.end method

.method public abstract makePlaylistVisible(Z)V
.end method

.method public abstract moveItemToIdx(II)Lcom/apple/android/medialibrary/results/SVMediaError;
.end method

.method public abstract numOfItems()I
.end method

.method public abstract playlistPersistentID()J
.end method

.method public abstract release()V
.end method

.method public abstract removeEntities(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract removeEntities(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ")V"
        }
    .end annotation
.end method

.method public abstract removeEntity(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract removeItemAtIdx(I)Lcom/apple/android/medialibrary/results/SVMediaError;
.end method

.method public abstract save()Lzh/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;"
        }
    .end annotation
.end method

.method public abstract saveActiveSession()V
.end method

.method public abstract sessionID()I
.end method

.method public abstract sessionLiveData()Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/medialibrary/playlist/events/f;",
            ">;"
        }
    .end annotation
.end method

.method public abstract sessionRegistry()LJ6/e;
.end method

.method public abstract sessionType()LJ6/f$b;
.end method

.method public abstract setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;
.end method

.method public abstract wasChanged()Z
.end method
