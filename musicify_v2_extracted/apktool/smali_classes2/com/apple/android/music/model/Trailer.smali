.class public Lcom/apple/android/music/model/Trailer;
.super Lcom/apple/android/music/model/BasePlaybackItem;
.source "MusicApp"


# static fields
.field private static final IMAGE_ASPECT_RATIO:F = 1.7777778f


# instance fields
.field private assetUrl:Ljava/lang/String;

.field private duration:J
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "duration"
    .end annotation
.end field

.field public flavor:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x1f

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getAssetUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Trailer;->assetUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFlavor()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Trailer;->flavor:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageAspectRatio()F
    .locals 0

    .line 1
    const p0, 0x3fe38e39

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public getPlaybackDuration()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/Trailer;->duration:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public hasVideo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public setAssetUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Trailer;->assetUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFlavor(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Trailer;->flavor:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPlaybackDuration(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/Trailer;->duration:J

    .line 2
    .line 3
    return-void
.end method
