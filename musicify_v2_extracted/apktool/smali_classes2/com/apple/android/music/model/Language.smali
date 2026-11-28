.class public Lcom/apple/android/music/model/Language;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# instance fields
.field private hasAudioDescription:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasAudioDescription"
    .end annotation
.end field

.field private hasClosedCaptioning:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasClosedCaptioning"
    .end annotation
.end field

.field private hasDolby:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasDolby"
    .end annotation
.end field

.field private hasDolby71:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasDolby71"
    .end annotation
.end field

.field private hasSDH:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasSDH"
    .end annotation
.end field

.field private hasStereo:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasStereo"
    .end annotation
.end field

.field private hasSubtitles:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasSubtitles"
    .end annotation
.end field

.field private isPrimary:Z

.field private tag:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "tag"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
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
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getTag()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Language;->tag:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasAudioDescription()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Language;->hasAudioDescription:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasClosedCaptioning()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Language;->hasClosedCaptioning:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasDolby()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Language;->hasDolby:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasDolby71()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Language;->hasDolby71:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasSDH()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Language;->hasSDH:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasStereo()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Language;->hasStereo:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasSubtitles()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Language;->hasSubtitles:Z

    .line 2
    .line 3
    return p0
.end method

.method public isExplicit()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isPrimary()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Language;->isPrimary:Z

    .line 2
    .line 3
    return p0
.end method
