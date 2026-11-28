.class public Lcom/apple/android/music/model/ConnectPost;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/ConnectPost$PostTarget;
    }
.end annotation


# instance fields
.field private artistName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "artistName"
    .end annotation
.end field

.field private artwork:Lcom/apple/android/music/model/Artwork;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "artwork"
    .end annotation
.end field

.field private artworkUrl:Ljava/lang/String;

.field private backgroundColor:I

.field public commentCount:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "commentCount"
    .end annotation
.end field

.field public contentIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public date:J
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "dateCreated"
    .end annotation
.end field

.field public id:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "id"
    .end annotation
.end field

.field private imageAspectRatio:F

.field public isAttributed:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isAttributed"
    .end annotation
.end field

.field public items:LF/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field public likeCount:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "likeCount"
    .end annotation
.end field

.field private likeState:I

.field public message:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "message"
    .end annotation
.end field

.field protected name:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "name"
    .end annotation
.end field

.field private postItem:Lcom/apple/android/music/model/CollectionItemView;

.field public shareCount:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "shareCount"
    .end annotation
.end field

.field public target:Lcom/apple/android/music/model/ConnectPost$PostTarget;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "target"
    .end annotation
.end field

.field public targetId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "targetId"
    .end annotation
.end field

.field protected targetType:I
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ContentTypeAdapter;
    .end annotation
.end field

.field public url:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "postUrl"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/model/ConnectPost;->likeState:I

    .line 6
    .line 7
    new-instance v1, LF/a;

    .line 8
    .line 9
    invoke-direct {v1}, LF/a;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/apple/android/music/model/ConnectPost;->items:LF/a;

    .line 13
    .line 14
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 15
    .line 16
    iput-object v1, p0, Lcom/apple/android/music/model/ConnectPost;->contentIds:Ljava/util/List;

    .line 17
    .line 18
    iput v0, p0, Lcom/apple/android/music/model/ConnectPost;->backgroundColor:I

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lcom/apple/android/music/model/ConnectPost;->artworkUrl:Ljava/lang/String;

    .line 22
    .line 23
    const/high16 v0, 0x3f800000    # 1.0f

    .line 24
    .line 25
    iput v0, p0, Lcom/apple/android/music/model/ConnectPost;->imageAspectRatio:F

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public getBackgroundColor()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/ConnectPost;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/Artwork;->getBgColor()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    iget p0, p0, Lcom/apple/android/music/model/ConnectPost;->backgroundColor:I

    .line 11
    .line 12
    return p0
.end method

.method public getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCommentCount()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget p0, p0, Lcom/apple/android/music/model/ConnectPost;->commentCount:I

    .line 3
    .line 4
    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x18

    .line 2
    .line 3
    return p0
.end method

.method public getDate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/ConnectPost;->date:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/ConnectPost;->message:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost;->message:Ljava/lang/String;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageAspectRatio()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/ConnectPost;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/Artwork;->getAspectRatio()F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    iget p0, p0, Lcom/apple/android/music/model/ConnectPost;->imageAspectRatio:F

    .line 11
    .line 12
    return p0
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/ConnectPost;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, v0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost;->artworkUrl:Ljava/lang/String;

    .line 9
    .line 10
    return-object p0
.end method

.method public getLikeCount()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget p0, p0, Lcom/apple/android/music/model/ConnectPost;->likeCount:I

    .line 3
    .line 4
    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public getPosition()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getPostItem()Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost;->postItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShareCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/ConnectPost;->shareCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost;->artistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTarget()Lcom/apple/android/music/model/ConnectPost$PostTarget;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost;->target:Lcom/apple/android/music/model/ConnectPost$PostTarget;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTargetAUCType()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/ConnectPost;->getTargetCollectionItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/ConnectPost;->isTargetAUC()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    instance-of p0, v0, Lcom/apple/android/music/model/UploadedVideo;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    check-cast v0, Lcom/apple/android/music/model/UploadedVideo;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/model/UploadedVideo;->getAucType()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    instance-of p0, v0, Lcom/apple/android/music/model/UploadedSong;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    check-cast v0, Lcom/apple/android/music/model/UploadedSong;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/model/UploadedSong;->getAucType()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method public getTargetCollectionItem()Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/ConnectPost;->target:Lcom/apple/android/music/model/ConnectPost$PostTarget;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/ConnectPost$PostTarget;->getId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/model/ConnectPost;->items:LF/a;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost;->target:Lcom/apple/android/music/model/ConnectPost$PostTarget;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/model/ConnectPost$PostTarget;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v0, p0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method public getTargetType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/ConnectPost;->targetType:I

    .line 2
    .line 3
    return p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isAttributed()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/ConnectPost;->isAttributed:Z

    .line 2
    .line 3
    return p0
.end method

.method public isExplicit()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/ConnectPost;->target:Lcom/apple/android/music/model/ConnectPost$PostTarget;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost;->items:LF/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/model/ConnectPost$PostTarget;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    return v1
.end method

.method public isTargetAUC()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/ConnectPost;->getTargetCollectionItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    instance-of v0, p0, Lcom/apple/android/music/model/UploadedSong;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    instance-of p0, p0, Lcom/apple/android/music/model/UploadedVideo;

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    :cond_0
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public setArtwork(Lcom/apple/android/music/model/Artwork;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ConnectPost;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/ConnectPost;->backgroundColor:I

    .line 2
    .line 3
    return-void
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ConnectPost;->message:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setImageAspectRatio(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/ConnectPost;->imageAspectRatio:F

    .line 2
    .line 3
    return-void
.end method

.method public setImageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ConnectPost;->artworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPostItem(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ConnectPost;->postItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/ConnectPost;->artistName:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lcom/apple/android/music/model/ConnectPost;->artistName:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ConnectPost;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
