.class public Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;
.super Landroidx/fragment/app/x;
.source "SourceFile"


# instance fields
.field private customCoverFragment:LM6/W;

.field private customLrcContainerFragment:LM6/h0;

.field private fm:Landroidx/fragment/app/FragmentManager;

.field private musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field private uuid:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/fragment/app/x;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->fm:Landroidx/fragment/app/FragmentManager;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->uuid:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public getCustomCoverFragment()LM6/W;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->customCoverFragment:LM6/W;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCustomLrcContainerFragment()LM6/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->customLrcContainerFragment:LM6/h0;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFragmentByPosition(I)Landroidx/fragment/app/Fragment;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->fm:Landroidx/fragment/app/FragmentManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->G0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroidx/fragment/app/Fragment;

    .line 12
    .line 13
    return-object p1
.end method

.method public getItem(I)Landroidx/fragment/app/Fragment;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 4
    .line 5
    invoke-static {p1}, LM6/W;->T1(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LM6/W;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->customCoverFragment:LM6/W;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->uuid:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {p1, v0}, LM6/h0;->V1(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)LM6/h0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->customLrcContainerFragment:LM6/h0;

    .line 21
    .line 22
    return-object p1
.end method
