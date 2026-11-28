.class public interface abstract LZ6/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ6/f$a;
    }
.end annotation


# virtual methods
.method public abstract addObserver(LZ6/f$a;)V
.end method

.method public abstract clone()Lcom/apple/android/music/model/CollectionItemView;
.end method

.method public abstract getGroupedCollectionItemAtIndex(I)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
.end method

.method public abstract getItemCount()I
.end method

.method public abstract getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I
.end method

.method public abstract isGroupedCollectionItemDataSource()Z
.end method

.method public abstract removeItemAt(I)V
.end method

.method public abstract removeObserver(LZ6/f$a;)V
.end method
