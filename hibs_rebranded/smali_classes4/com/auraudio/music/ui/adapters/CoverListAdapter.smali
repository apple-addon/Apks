.class public Lcom/auraudio/music/ui/adapters/CoverListAdapter;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;,
        Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;,
        Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;",
        ">;"
    }
.end annotation


# instance fields
.field private context:Landroid/content/Context;

.field private datas:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;",
            ">;"
        }
    .end annotation
.end field

.field private defaultInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field private final inflater:Landroid/view/LayoutInflater;

.field private itemClickListener:Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->inflater:Landroid/view/LayoutInflater;

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->context:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    .line 7
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->inflater:Landroid/view/LayoutInflater;

    .line 8
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->context:Landroid/content/Context;

    .line 9
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->copyOf()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->onlyLocal()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->defaultInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->itemClickListener:Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->lambda$findCoverFile$0(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static fetchFromEmbedded(Ljava/lang/String;)Ljava/io/InputStream;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getArtwork(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaArtworkData;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget v1, v0, Lcom/hiby/music/sdk/MediaArtworkData;->size:I

    .line 12
    .line 13
    if-lez v1, :cond_0

    .line 14
    .line 15
    :try_start_0
    new-instance v1, LJ5/a;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0}, LJ5/a;-><init>(Ljava/lang/String;Lcom/hiby/music/sdk/MediaArtworkData;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 21
    .line 22
    const/16 v2, 0x400

    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/io/InputStream;->available()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    int-to-long v1, v1

    .line 32
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;->g(Ljava/io/InputStream;J)Ljava/io/InputStream;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;->k(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :catch_0
    move-exception p0

    .line 43
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    const/4 p0, 0x0

    .line 47
    return-object p0
.end method

.method private static findCoverFile(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v0, Lcom/auraudio/music/ui/adapters/g;

    .line 14
    .line 15
    invoke-direct {v0, p1, p2}, Lcom/auraudio/music/ui/adapters/g;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-nez p0, :cond_1

    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_1
    array-length p1, p0

    .line 26
    const/4 p2, 0x0

    .line 27
    const/4 v0, 0x0

    .line 28
    :goto_0
    if-ge v0, p1, :cond_4

    .line 29
    .line 30
    aget-object v2, p0, v0

    .line 31
    .line 32
    sget-object v3, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i:[Ljava/lang/String;

    .line 33
    .line 34
    array-length v4, v3

    .line 35
    const/4 v5, 0x0

    .line 36
    :goto_1
    if-ge v5, v4, :cond_3

    .line 37
    .line 38
    aget-object v6, v3, v5

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_2

    .line 53
    .line 54
    return-object v2

    .line 55
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_4
    return-object v1
.end method

.method private static findCoverFileFromLocal(Ljava/lang/String;)Ljava/io/File;
    .locals 4

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    const-string v0, "audio-meta-file://"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/16 v0, 0x12

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :cond_1
    new-instance v0, Ljava/io/File;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string v2, "/"

    .line 39
    .line 40
    invoke-virtual {p0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    array-length v2, p0

    .line 45
    const/4 v3, 0x1

    .line 46
    sub-int/2addr v2, v3

    .line 47
    aget-object p0, p0, v2

    .line 48
    .line 49
    const-string v2, "\\."

    .line 50
    .line 51
    invoke-virtual {p0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    array-length v2, p0

    .line 56
    if-le v2, v3, :cond_2

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    aget-object v1, p0, v1

    .line 60
    .line 61
    aget-object p0, p0, v3

    .line 62
    .line 63
    invoke-static {v0, v1, p0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->findCoverFile(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    :cond_2
    return-object v1
.end method

.method public static hasCoverFile(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->findCoverFileFromLocal(Ljava/lang/String;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    :goto_0
    return p0
.end method

.method public static hasEmbeddedCover(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getArtwork(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaArtworkData;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget p0, p0, Lcom/hiby/music/sdk/MediaArtworkData;->size:I

    .line 12
    .line 13
    if-lez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    :goto_0
    return p0
.end method

.method private static synthetic lambda$findCoverFile$0(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p2, p0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p3, p1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_2

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string p1, "back"

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-nez p0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string p1, "cover"

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string p1, "front"

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_2

    .line 56
    .line 57
    invoke-virtual {p3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    const-string p1, "folder"

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    const/4 p0, 0x0

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 73
    :goto_1
    return p0
.end method


# virtual methods
.method public addData(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public clearData()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public getDatas()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->onBindViewHolder(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;I)V

    return-void
.end method

.method public onBindViewHolder(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;I)V
    .locals 7

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 2
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 3
    iget-object v3, v2, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;->url:Ljava/lang/String;

    .line 4
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;->belong:Ljava/lang/String;

    .line 5
    const-string v5, "defaultImg"

    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 6
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->context:Landroid/content/Context;

    invoke-static {p2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    move-result-object p2

    const v3, 0x7f08048d

    .line 7
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {p2, v3}, LI2/q;->t(Ljava/lang/Integer;)LI2/g;

    move-result-object p2

    .line 8
    invoke-virtual {p2}, LI2/f;->g0()LI2/f;

    move-result-object p2

    sget-object v3, LO2/c;->d:LO2/c;

    .line 9
    invoke-virtual {p2, v3}, LI2/f;->l0(LO2/c;)LI2/f;

    move-result-object p2

    new-instance v3, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;

    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->context:Landroid/content/Context;

    invoke-direct {v3, v5, v4}, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    new-array v0, v0, [LX2/e;

    aput-object v3, v0, v1

    .line 10
    invoke-virtual {p2, v0}, LI2/f;->J0([LX2/e;)LI2/f;

    move-result-object p2

    .line 11
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->access$000(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;)Landroid/widget/ImageView;

    move-result-object v0

    invoke-virtual {p2, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    goto/16 :goto_0

    .line 12
    :cond_0
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->defaultInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    if-eqz v5, :cond_3

    const-string v5, "http"

    invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_3

    .line 13
    const-string v5, "embedded"

    invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_1

    const-string v6, "coverFile"

    invoke-virtual {v3, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_4

    .line 14
    :cond_1
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->defaultInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual {v6}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->copyOf()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    move-result-object v6

    .line 15
    invoke-virtual {v6, v3}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setImgUrl(Ljava/lang/String;)V

    .line 16
    invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 17
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->context:Landroid/content/Context;

    invoke-static {p2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    move-result-object p2

    .line 18
    invoke-virtual {v6}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->fetchFromEmbedded(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    invoke-virtual {p2, v0}, LI2/q;->u(Ljava/lang/Object;)LI2/g;

    move-result-object p2

    .line 19
    invoke-virtual {p2}, LI2/f;->g0()LI2/f;

    move-result-object p2

    sget-object v0, LO2/c;->d:LO2/c;

    .line 20
    invoke-virtual {p2, v0}, LI2/f;->l0(LO2/c;)LI2/f;

    move-result-object p2

    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$1;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)V

    .line 21
    invoke-virtual {p2, v0}, LI2/f;->u0(Lh3/f;)LI2/f;

    move-result-object p2

    .line 22
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->access$000(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;)Landroid/widget/ImageView;

    move-result-object v0

    invoke-virtual {p2, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    goto :goto_0

    .line 23
    :cond_2
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->context:Landroid/content/Context;

    invoke-static {v3}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    move-result-object v3

    const-class v5, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 24
    invoke-virtual {v3, v5}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    move-result-object v3

    .line 25
    invoke-virtual {v3}, LI2/f;->g0()LI2/f;

    move-result-object v3

    sget-object v5, LO2/c;->d:LO2/c;

    .line 26
    invoke-virtual {v3, v5}, LI2/f;->l0(LO2/c;)LI2/f;

    move-result-object v3

    new-instance v5, Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;

    invoke-direct {v5, p0, p2}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter;I)V

    .line 27
    invoke-virtual {v3, v5}, LI2/f;->u0(Lh3/f;)LI2/f;

    move-result-object p2

    .line 28
    invoke-virtual {p2, v6}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    move-result-object p2

    new-instance v3, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;

    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->context:Landroid/content/Context;

    invoke-direct {v3, v5, v4}, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    new-array v0, v0, [LX2/e;

    aput-object v3, v0, v1

    .line 29
    invoke-virtual {p2, v0}, LI2/f;->J0([LX2/e;)LI2/f;

    move-result-object p2

    .line 30
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->access$000(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;)Landroid/widget/ImageView;

    move-result-object v0

    invoke-virtual {p2, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    goto :goto_0

    .line 31
    :cond_3
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->context:Landroid/content/Context;

    invoke-static {p2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    move-result-object p2

    .line 32
    invoke-virtual {p2, v3}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    move-result-object p2

    const v3, 0x7f080492

    .line 33
    invoke-virtual {p2, v3}, LI2/f;->x0(I)LI2/f;

    move-result-object p2

    .line 34
    invoke-virtual {p2}, LI2/f;->g0()LI2/f;

    move-result-object p2

    sget-object v3, LO2/c;->d:LO2/c;

    .line 35
    invoke-virtual {p2, v3}, LI2/f;->l0(LO2/c;)LI2/f;

    move-result-object p2

    new-instance v3, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;

    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;-><init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)V

    .line 36
    invoke-virtual {p2, v3}, LI2/f;->u0(Lh3/f;)LI2/f;

    move-result-object p2

    new-instance v3, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;

    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->context:Landroid/content/Context;

    invoke-direct {v3, v5, v4}, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    new-array v0, v0, [LX2/e;

    aput-object v3, v0, v1

    .line 37
    invoke-virtual {p2, v0}, LI2/f;->J0([LX2/e;)LI2/f;

    move-result-object p2

    .line 38
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->access$000(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;)Landroid/widget/ImageView;

    move-result-object v0

    invoke-virtual {p2, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 39
    :cond_4
    :goto_0
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->access$200(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;)Landroid/view/View;

    move-result-object p1

    iget-boolean p2, v2, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;->check:Z

    if-eqz p2, :cond_5

    goto :goto_1

    :cond_5
    const/16 v1, 0x8

    :goto_1
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;

    move-result-object p1

    return-object p1
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;
    .locals 2

    .line 2
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->inflater:Landroid/view/LayoutInflater;

    const v0, 0x7f0d01bf

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    .line 3
    new-instance p2, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;

    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;-><init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter;Landroid/view/View;)V

    return-object p2
.end method

.method public replaceData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->datas:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->itemClickListener:Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;

    .line 2
    .line 3
    return-void
.end method
