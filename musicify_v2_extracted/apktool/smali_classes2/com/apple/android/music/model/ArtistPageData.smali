.class public Lcom/apple/android/music/model/ArtistPageData;
.super Lcom/apple/android/music/model/PageData;
.source "MusicApp"


# instance fields
.field private artistContainerUrl:Ljava/lang/String;

.field private featuredRelease:Ljava/lang/String;

.field private featuredReleaseContentType:I

.field private heroImage:Lcom/apple/android/music/model/HeroImage;

.field private rootPageModule:Lcom/apple/android/music/model/PageModule;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/PageData;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/model/ArtistPageData;->featuredReleaseContentType:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getArtistContainerUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistPageData;->artistContainerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFeaturedRelease()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistPageData;->featuredRelease:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFeaturedReleaseContentType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/ArtistPageData;->featuredReleaseContentType:I

    .line 2
    .line 3
    return p0
.end method

.method public getHeroImage()Lcom/apple/android/music/model/HeroImage;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistPageData;->heroImage:Lcom/apple/android/music/model/HeroImage;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistPageData;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    return-object p0
.end method

.method public setArtistContainerUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ArtistPageData;->artistContainerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFeaturedRelease(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ArtistPageData;->featuredRelease:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFeaturedReleaseContentType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/ArtistPageData;->featuredReleaseContentType:I

    .line 2
    .line 3
    return-void
.end method

.method public setHeroImage(Lcom/apple/android/music/model/HeroImage;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ArtistPageData;->heroImage:Lcom/apple/android/music/model/HeroImage;

    .line 2
    .line 3
    return-void
.end method

.method public setRootPageModule(Lcom/apple/android/music/model/PageModule;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ArtistPageData;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    return-void
.end method
