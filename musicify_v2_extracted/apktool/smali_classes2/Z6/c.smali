.class public LZ6/c;
.super Lcom/apple/android/music/model/BaseResponse;
.source "MusicApp"

# interfaces
.implements LZ6/f;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public clone()Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 2
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LZ6/c;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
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
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getItemCount()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public isGroupedCollectionItemDataSource()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public release()V
    .locals 0

    .line 1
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
