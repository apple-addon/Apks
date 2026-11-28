.class public Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;
.super Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SectionIndexer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$ShowContextMenu;,
        Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$GetA_P;
    }
.end annotation


# instance fields
.field private isFinishGetItems:Z

.field private mContext:Landroid/content/Context;

.field private mFootView:Landroid/view/View;

.field private mIFragmentView:Lt5/o;

.field private mIsLoadImage:Z

.field private mMap_ItemModel:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field private mOpenItemModelCache:Z

.field private mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field private mSections:Ljava/lang/String;

.field private mUpdataList:Lcom/auraudio/music/tools/UpdataList;

.field private sContextMenuClickListener:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$ShowContextMenu;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lt5/o;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$ShowContextMenu;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$ShowContextMenu;-><init>(Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->sContextMenuClickListener:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$ShowContextMenu;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mIsLoadImage:Z

    .line 13
    .line 14
    new-instance v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mOpenItemModelCache:Z

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->isFinishGetItems:Z

    .line 25
    .line 26
    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZ#"

    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mSections:Ljava/lang/String;

    .line 29
    .line 30
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mContext:Landroid/content/Context;

    .line 31
    .line 32
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 33
    .line 34
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mIFragmentView:Lt5/o;

    .line 35
    .line 36
    return-void
.end method

.method private changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;Landroid/widget/ImageView;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mIFragmentView:Lt5/o;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/o;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$GetA_P;

    .line 23
    .line 24
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$GetA_P;-><init>(Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p3, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->sContextMenuClickListener:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$ShowContextMenu;

    .line 31
    .line 32
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p3, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    const/16 p3, 0x8

    .line 39
    .line 40
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    :goto_0
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mIFragmentView:Lt5/o;

    .line 44
    .line 45
    invoke-interface {p3}, Lt5/o;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    invoke-virtual {p3, p1}, Lcom/auraudio/music/tools/BatchModeTool;->checkIsSelected(I)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    const/4 p1, 0x1

    .line 56
    invoke-virtual {p2, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    invoke-virtual {p2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 61
    .line 62
    .line 63
    :goto_1
    return-void
.end method

.method private getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 35
    .line 36
    .line 37
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mOpenItemModelCache:Z

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 42
    .line 43
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    :cond_1
    move-object p1, v0

    .line 51
    :goto_0
    return-object p1
.end method

.method private initCurrentPlayViewIv(Lcom/auraudio/music/ui/widgets/BlockingImageView;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initSongNameTv(Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const-string v0, ""

    .line 15
    .line 16
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    const v0, 0x7f130737

    .line 25
    .line 26
    .line 27
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    sget-object p2, Landroid/text/TextUtils$TruncateAt;->MIDDLE:Landroid/text/TextUtils$TruncateAt;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 44
    .line 45
    .line 46
    const/4 p2, 0x0

    .line 47
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private initSongQualityAndFormatIv(Landroid/widget/ImageView;III)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne p2, v1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 v2, 0x2

    .line 10
    if-ne p2, v2, :cond_1

    .line 11
    .line 12
    const p2, 0x7f08030b

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    const/4 v2, 0x3

    .line 20
    if-lt p2, v2, :cond_5

    .line 21
    .line 22
    if-ne p3, v1, :cond_2

    .line 23
    .line 24
    const p2, 0x7f080308

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    const p2, 0x56220

    .line 32
    .line 33
    .line 34
    if-eq p4, p2, :cond_4

    .line 35
    .line 36
    const p2, 0x5dc00

    .line 37
    .line 38
    .line 39
    if-ne p4, p2, :cond_3

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    const p2, 0x7f08030a

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_4
    :goto_0
    const p2, 0x7f080309

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_5
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 57
    .line 58
    .line 59
    :goto_1
    return-void
.end method


# virtual methods
.method public addPlayStateListener()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->addPlayStateListener()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public getIsLoadImage()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mIsLoadImage:Z

    .line 2
    .line 3
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getPositionForSection(I)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getSectionForPosition(I)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getSections()[Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mSections:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-array v0, v0, [Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mSections:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mSections:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    aput-object v2, v0, v1

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-object v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 12

    .line 1
    if-nez p2, :cond_1

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const v0, 0x7f0d01a2

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p2, v0, p3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    new-instance p3, Lcom/auraudio/music/tools/ViewHolderList;

    .line 27
    .line 28
    invoke-direct {p3, p2}, Lcom/auraudio/music/tools/ViewHolderList;-><init>(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    check-cast p3, Lcom/auraudio/music/tools/ViewHolderList;

    .line 40
    .line 41
    :goto_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-object v1, p3, Lcom/auraudio/music/tools/ViewHolderList;->mQuality:Landroid/widget/ImageView;

    .line 46
    .line 47
    iget-object v2, p3, Lcom/auraudio/music/tools/ViewHolderList;->moption:Landroid/widget/ImageView;

    .line 48
    .line 49
    iget-object v3, p3, Lcom/auraudio/music/tools/ViewHolderList;->mCheckBox:Landroid/widget/CheckBox;

    .line 50
    .line 51
    iget-object v6, p3, Lcom/auraudio/music/tools/ViewHolderList;->songName:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 52
    .line 53
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-direct {p0, p1, v3, v2}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;Landroid/widget/ImageView;)V

    .line 61
    .line 62
    .line 63
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 64
    .line 65
    invoke-direct {p0, v6, v2, p1}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->initSongNameTv(Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;I)V

    .line 66
    .line 67
    .line 68
    iget-object v5, p3, Lcom/auraudio/music/tools/ViewHolderList;->imageViewAnimation:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 69
    .line 70
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    iget-object v9, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 77
    .line 78
    iget-object v10, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 79
    .line 80
    iget v11, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mLength:I

    .line 81
    .line 82
    move-object v4, p0

    .line 83
    move v8, p1

    .line 84
    invoke-direct/range {v4 .. v11}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->initCurrentPlayViewIv(Lcom/auraudio/music/ui/widgets/BlockingImageView;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    iget p1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 88
    .line 89
    iget v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 90
    .line 91
    iget-wide v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 92
    .line 93
    long-to-int v4, v3

    .line 94
    invoke-direct {p0, v1, p1, v2, v4}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->initSongQualityAndFormatIv(Landroid/widget/ImageView;III)V

    .line 95
    .line 96
    .line 97
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 98
    .line 99
    iget-object v1, p3, Lcom/auraudio/music/tools/ViewHolderList;->artrsitView:Landroid/widget/TextView;

    .line 100
    .line 101
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    const-string v1, ""

    .line 105
    .line 106
    if-eqz p1, :cond_2

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-nez v2, :cond_2

    .line 117
    .line 118
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mContext:Landroid/content/Context;

    .line 119
    .line 120
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 121
    .line 122
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_3

    .line 131
    .line 132
    :cond_2
    iget-object p1, p3, Lcom/auraudio/music/tools/ViewHolderList;->artrsitView:Landroid/widget/TextView;

    .line 133
    .line 134
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mContext:Landroid/content/Context;

    .line 135
    .line 136
    const v3, 0x7f130737

    .line 137
    .line 138
    .line 139
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    :cond_3
    iget-object p1, p3, Lcom/auraudio/music/tools/ViewHolderList;->mRelativeLayout:Landroid/widget/RelativeLayout;

    .line 147
    .line 148
    const-string v2, "#00000000"

    .line 149
    .line 150
    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    invoke-virtual {p1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 155
    .line 156
    .line 157
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 158
    .line 159
    if-eqz p1, :cond_4

    .line 160
    .line 161
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    if-nez p1, :cond_4

    .line 166
    .line 167
    new-instance p1, Ljava/io/File;

    .line 168
    .line 169
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 170
    .line 171
    invoke-direct {p1, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    if-nez p1, :cond_4

    .line 179
    .line 180
    iget-object p1, p3, Lcom/auraudio/music/tools/ViewHolderList;->mRelativeLayout:Landroid/widget/RelativeLayout;

    .line 181
    .line 182
    const-string v1, "#11000000"

    .line 183
    .line 184
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    invoke-virtual {p1, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 189
    .line 190
    .line 191
    :cond_4
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mIsLoadImage:Z

    .line 192
    .line 193
    if-eqz p1, :cond_6

    .line 194
    .line 195
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 196
    .line 197
    if-nez p1, :cond_5

    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_5
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    new-instance v1, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 207
    .line 208
    .line 209
    const-string v2, "audio-meta-file://"

    .line 210
    .line 211
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    iget-object p3, p3, Lcom/auraudio/music/tools/ViewHolderList;->mViewHolderImage:Landroid/widget/ImageView;

    .line 224
    .line 225
    invoke-virtual {p1, v0, p3}, LS7/e;->r(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 226
    .line 227
    .line 228
    goto :goto_2

    .line 229
    :cond_6
    :goto_1
    iget-object p1, p3, Lcom/auraudio/music/tools/ViewHolderList;->mViewHolderImage:Landroid/widget/ImageView;

    .line 230
    .line 231
    const p3, 0x7f080492

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1, p3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 235
    .line 236
    .line 237
    :goto_2
    return-object p2
.end method

.method public isFinishGetItems()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->isFinishGetItems:Z

    .line 2
    .line 3
    return v0
.end method

.method public notifyDataSetChanged()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->setIsLoadImage(Z)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public removePlayStateListener()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->removePlayStateListener()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setIsLoadImage(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mIsLoadImage:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->notifyDataSetChanged()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setUpdateList(Lcom/auraudio/music/tools/UpdataList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->mUpdataList:Lcom/auraudio/music/tools/UpdataList;

    .line 2
    .line 3
    return-void
.end method
