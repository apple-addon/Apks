.class public Lcom/apple/android/music/model/SocialNetwork;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# instance fields
.field private description:Ljava/lang/String;

.field protected imageUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "artwork"
    .end annotation
.end field

.field private imageUrls:[Ljava/lang/String;

.field private isAuthenticated:Z

.field private name:Ljava/lang/String;

.field private nameForDisplay:Ljava/lang/String;

.field private oauthProtocol:Ljava/lang/String;

.field private oauthUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "oauth_url"
    .end annotation
.end field

.field private redirectUrl:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetwork;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetwork;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageUrls()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/SocialNetwork;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetwork;->imageUrl:Ljava/lang/String;

    .line 12
    .line 13
    filled-new-array {p0}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    new-array p0, p0, [Ljava/lang/String;

    .line 20
    .line 21
    return-object p0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetwork;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOauthProtocol()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetwork;->oauthProtocol:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOauthUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetwork;->oauthUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRedirectUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetwork;->redirectUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetwork;->nameForDisplay:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isAuthenticated()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/SocialNetwork;->isAuthenticated:Z

    .line 2
    .line 3
    return p0
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialNetwork;->description:Ljava/lang/String;

    .line 2
    .line 3
    const/16 p1, 0x6c

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setIsAuthenticated(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/SocialNetwork;->isAuthenticated:Z

    .line 2
    .line 3
    const/16 p1, 0x22

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
