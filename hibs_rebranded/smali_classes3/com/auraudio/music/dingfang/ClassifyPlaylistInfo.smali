.class public Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;
    }
.end annotation


# instance fields
.field public itemnum:I

.field public packs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;",
            ">;"
        }
    .end annotation
.end field

.field public total:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;->packs:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getItemnum()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;->itemnum:I

    .line 2
    .line 3
    return v0
.end method

.method public getPacks()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;->packs:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotal()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;->total:I

    .line 2
    .line 3
    return v0
.end method

.method public setItemnum(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;->itemnum:I

    .line 2
    .line 3
    return-void
.end method

.method public setPacks(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;->packs:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTotal(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;->total:I

    .line 2
    .line 3
    return-void
.end method
