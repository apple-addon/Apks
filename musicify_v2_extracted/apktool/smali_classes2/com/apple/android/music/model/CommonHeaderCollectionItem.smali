.class public Lcom/apple/android/music/model/CommonHeaderCollectionItem;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# instance fields
.field private enabled:Z

.field private iconDrawable:Landroid/graphics/drawable/Drawable;

.field private inLibrary:Z

.field private isSubmenuExpanded:Z

.field private showArrowUpForward:Z

.field private showCheckMark:Z

.field private showChevronIcon:Z

.field private showPlayShuffle:Z

.field private subMenuSubtitle:Ljava/lang/String;

.field private subTitle:Ljava/lang/String;

.field private title:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V
    .locals 1

    const/16 v0, 0x11

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showCheckMark:Z

    .line 4
    iput-boolean v0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showArrowUpForward:Z

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showChevronIcon:Z

    .line 6
    iput-boolean v0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isSubmenuExpanded:Z

    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->enabled:Z

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showPlayShuffle:Z

    .line 9
    iput-object p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->title:Ljava/lang/String;

    .line 10
    iput-object p2, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->iconDrawable:Landroid/graphics/drawable/Drawable;

    return-void
.end method


# virtual methods
.method public getIconDrawable()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->iconDrawable:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubmenuItemSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->subMenuSubtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->enabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public isInLibrary()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->inLibrary:Z

    .line 2
    .line 3
    return p0
.end method

.method public isShowArrowUpForward()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showArrowUpForward:Z

    .line 2
    .line 3
    return p0
.end method

.method public isShowCheckMark()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showCheckMark:Z

    .line 2
    .line 3
    return p0
.end method

.method public isShowChevronIcon()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showChevronIcon:Z

    .line 2
    .line 3
    return p0
.end method

.method public isShowPlayShuffle()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showPlayShuffle:Z

    .line 2
    .line 3
    return p0
.end method

.method public isSubMenuExpanded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isSubmenuExpanded:Z

    .line 2
    .line 3
    return p0
.end method

.method public setEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->enabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setInLibrary(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->inLibrary:Z

    .line 2
    .line 3
    const/16 p1, 0xc3

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setShowArrowUpForward(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showArrowUpForward:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowCheckmark(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showCheckMark:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowChevronIcon(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showChevronIcon:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowPlayShuffle(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->showPlayShuffle:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    const/16 p1, 0x1a7

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setSubmenuExpanded(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isSubmenuExpanded:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSubmenuItemSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->subMenuSubtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
