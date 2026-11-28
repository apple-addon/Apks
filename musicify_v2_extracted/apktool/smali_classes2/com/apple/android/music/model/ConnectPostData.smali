.class public Lcom/apple/android/music/model/ConnectPostData;
.super Lcom/apple/android/music/model/PageModule;
.source "MusicApp"


# instance fields
.field public hasRecommendations:Z

.field public posts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/ConnectPost;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/ConnectPost;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 4
    filled-new-array {p1}, [Lcom/apple/android/music/model/ConnectPost;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/model/ConnectPostData;->posts:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/ConnectPost;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/model/ConnectPostData;->posts:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPostData;->posts:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isHasRecommendations()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/ConnectPostData;->hasRecommendations:Z

    .line 2
    .line 3
    return p0
.end method

.method public setHasRecommendations(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/ConnectPostData;->hasRecommendations:Z

    .line 2
    .line 3
    return-void
.end method
