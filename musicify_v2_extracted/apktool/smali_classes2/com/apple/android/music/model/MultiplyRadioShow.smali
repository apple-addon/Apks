.class public Lcom/apple/android/music/model/MultiplyRadioShow;
.super Lcom/apple/android/music/model/RadioShow;
.source "MusicApp"


# instance fields
.field public heroArtwork:Lcom/apple/android/music/model/Artwork;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "heroArtwork"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/RadioShow;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getHeroArtworkUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/RadioShow;->heroArtworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/model/MultiplyRadioShow;->heroArtwork:Lcom/apple/android/music/model/Artwork;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, v0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/model/RadioShow;->getHeroArtworkUrl()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
