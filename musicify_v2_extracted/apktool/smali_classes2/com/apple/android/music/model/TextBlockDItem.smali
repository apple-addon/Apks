.class public Lcom/apple/android/music/model/TextBlockDItem;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# instance fields
.field private isAccessibilityItem:Z

.field private subTitle:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x22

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
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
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
    iget-object p0, p0, Lcom/apple/android/music/model/TextBlockDItem;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isAccessibilityItem()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/TextBlockDItem;->isAccessibilityItem:Z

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

.method public setAccessibilityItem(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/TextBlockDItem;->isAccessibilityItem:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/TextBlockDItem;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
