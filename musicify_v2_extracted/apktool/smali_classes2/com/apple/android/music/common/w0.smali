.class public Lcom/apple/android/music/common/w0;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/L1;
.implements LZ6/f;


# instance fields
.field public a:Lcom/apple/android/music/model/CollectionItemView;

.field public b:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/BaseCollectionItemView;Z)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/w0;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    iput-boolean p2, p0, Lcom/apple/android/music/common/w0;->b:Z

    return-void
.end method


# virtual methods
.method public addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public clone()Lcom/apple/android/music/model/CollectionItemView;
    .locals 2

    .line 2
    invoke-super {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/common/w0;

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/w0;->a:Lcom/apple/android/music/model/CollectionItemView;

    instance-of v1, p0, Lcom/apple/android/music/model/BaseCollectionItemView;

    if-eqz v1, :cond_0

    .line 4
    check-cast p0, Lcom/apple/android/music/model/BaseCollectionItemView;

    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    iput-object p0, v0, Lcom/apple/android/music/common/w0;->a:Lcom/apple/android/music/model/CollectionItemView;

    :cond_0
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/w0;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
.end method

.method public f(I)I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getContentIds()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v1, "Trying to use a pagination function but it hasn\'t been implemented for "

    .line 12
    .line 13
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public getGroupedCollectionItemAtIndex(I)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/w0;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/w0;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public isEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 2
    .line 3
    return p0
.end method

.method public isGroupedCollectionItemDataSource()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public k(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public l(I)Z
    .locals 0

    .line 1
    instance-of p0, p0, Lf9/a;

    .line 2
    .line 3
    return p0
.end method

.method public m(Ljava/util/ArrayList;Ljava/util/HashMap;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string p2, "Trying to use a pagination function but it hasn\'t been implemented for "

    .line 12
    .line 13
    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public release()V
    .locals 0

    .line 1
    return-void
.end method

.method public removeItem(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/w0;->removeItemAt(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public removeItemAt(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method
