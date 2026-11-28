.class public Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$GetA_P;,
        Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;,
        Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ExeTask;,
        Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$Response;
    }
.end annotation


# static fields
.field private static final TYPE_ITEM:I = 0x1

.field private static final TYPE_TITLE:I


# instance fields
.field private album_price:D

.field private canPayAlbum:Z

.field private diskCount:I

.field private isTitle:Z

.field private isreferChace:Z

.field private list_list_musics:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;"
        }
    .end annotation
.end field

.field private mAlbumJsonObject:Lorg/json/JSONObject;

.field private mContext:Landroid/content/Context;

.field public mCurrentPlayPosition:I

.field public mLoadPlayPosition:I

.field private mPlayAudioInfoId:J

.field private musicCount:I

.field private productId:J


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mCurrentPlayPosition:I

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mLoadPlayPosition:I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->isreferChace:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->isTitle:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->canPayAlbum:Z

    .line 22
    .line 23
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->album_price:D

    .line 26
    .line 27
    const-wide/16 v0, 0x0

    .line 28
    .line 29
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->productId:J

    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;)Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mAlbumJsonObject:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method private checkIsTitle(I)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    :goto_0
    iget-object v5, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    if-ge v2, v5, :cond_2

    .line 16
    .line 17
    add-int/2addr v3, v0

    .line 18
    iget-object v5, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    add-int/2addr v4, v5

    .line 31
    add-int v5, v3, v4

    .line 32
    .line 33
    if-ne v5, p1, :cond_1

    .line 34
    .line 35
    return v0

    .line 36
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    return v1
.end method

.method private getDiskListObject(I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/util/List;

    .line 8
    .line 9
    return-object p1
.end method

.method private getDiskNum(I)I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->musicCount:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ge p1, v0, :cond_3

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ge v0, v2, :cond_3

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-gt p1, v2, :cond_0

    .line 30
    .line 31
    return v0

    .line 32
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    :goto_1
    sub-int/2addr p1, v2

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    if-gt p1, v2, :cond_2

    .line 61
    .line 62
    return v0

    .line 63
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    add-int/lit8 v2, v2, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    return v1
.end method

.method private getListCount(Ljava/util/List;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;)I"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-int/2addr v0, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return v0
.end method

.method private getObjectForPosition(I)Lorg/json/JSONObject;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    iget-object v4, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    if-ge v0, v4, :cond_1

    .line 12
    .line 13
    add-int/lit8 v1, v1, 0x1

    .line 14
    .line 15
    iget-object v4, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    check-cast v4, Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    add-int/2addr v2, v4

    .line 28
    sub-int v4, p1, v1

    .line 29
    .line 30
    add-int/lit8 v5, v2, -0x1

    .line 31
    .line 32
    if-lt v5, v4, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Ljava/util/List;

    .line 41
    .line 42
    sub-int/2addr v4, v3

    .line 43
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Lorg/json/JSONObject;

    .line 48
    .line 49
    return-object p1

    .line 50
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    move v3, v2

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 p1, 0x0

    .line 55
    return-object p1
.end method


# virtual methods
.method public checkAblumPermissionToPay(ILcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ExeTask;)Z
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->album_price:D

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    const/4 v4, 0x1

    .line 6
    cmpl-double v5, v0, v2

    .line 7
    .line 8
    if-lez v5, :cond_0

    .line 9
    .line 10
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "albumid"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    new-instance p1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$3;

    .line 21
    .line 22
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$3;-><init>(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ExeTask;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v4, v0, v1, p1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->checkProductAlreadyBuy(IJLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p1

    .line 30
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    const/4 p1, 0x0

    .line 34
    return p1

    .line 35
    :cond_0
    return v4
.end method

.method public checkSongPermission(ILcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ExeTask;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "price"

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    const-wide/16 v3, 0x0

    .line 13
    .line 14
    cmpl-double v5, v1, v3

    .line 15
    .line 16
    if-lez v5, :cond_0

    .line 17
    .line 18
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "id"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    new-instance v3, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$1;

    .line 29
    .line 30
    invoke-direct {v3, p0, p2, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$1;-><init>(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ExeTask;I)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x5

    .line 34
    invoke-static {p1, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->checkProductAlreadyBuy(IJLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    return v0

    .line 38
    :catch_0
    move-exception p1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    const p2, 0x7f1301ce

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return v0
.end method

.method public checkSongPermissionToPay(ILcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ExeTask;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "price"

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    const-wide/16 v3, 0x0

    .line 13
    .line 14
    cmpl-double v5, v1, v3

    .line 15
    .line 16
    if-lez v5, :cond_0

    .line 17
    .line 18
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v1, "id"

    .line 23
    .line 24
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    new-instance p1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$2;

    .line 29
    .line 30
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$2;-><init>(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ExeTask;)V

    .line 31
    .line 32
    .line 33
    const/4 p2, 0x5

    .line 34
    invoke-static {p2, v1, v2, p1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->checkProductAlreadyBuy(IJLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    return v0

    .line 38
    :catch_0
    move-exception p1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    const p2, 0x7f1301ce

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return v0
.end method

.method public getCount()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->musicCount:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->diskCount:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getItemViewType(I)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->checkIsTitle(I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    xor-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    return p1
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x1

    .line 7
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getDiskNum(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual/range {p0 .. p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getItemViewType(I)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    const/4 v6, 0x0

    .line 16
    if-nez v5, :cond_1

    .line 17
    .line 18
    iput-boolean v4, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->isTitle:Z

    .line 19
    .line 20
    if-nez p2, :cond_0

    .line 21
    .line 22
    iget-object v2, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const v5, 0x7f0d0116

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v5, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object/from16 v2, p2

    .line 37
    .line 38
    :goto_0
    const v5, 0x7f0a05f4

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Landroid/widget/TextView;

    .line 46
    .line 47
    iget-object v6, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 48
    .line 49
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    add-int/2addr v0, v4

    .line 54
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-array v4, v4, [Ljava/lang/Object;

    .line 59
    .line 60
    aput-object v0, v4, v3

    .line 61
    .line 62
    const v0, 0x7f130201

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6, v0, v4}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_7

    .line 73
    .line 74
    :cond_1
    if-nez p2, :cond_2

    .line 75
    .line 76
    iget-object v0, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 77
    .line 78
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    const v5, 0x7f0d010a

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v5, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    move-object v5, v0

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    move-object/from16 v5, p2

    .line 92
    .line 93
    :goto_1
    iput-boolean v3, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->isTitle:Z

    .line 94
    .line 95
    const v0, 0x7f0a07dd

    .line 96
    .line 97
    .line 98
    invoke-static {v5, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    move-object v7, v0

    .line 103
    check-cast v7, Landroid/widget/ImageView;

    .line 104
    .line 105
    const v0, 0x7f0a06cc

    .line 106
    .line 107
    .line 108
    invoke-static {v5, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Landroid/widget/ImageView;

    .line 113
    .line 114
    new-instance v8, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$GetA_P;

    .line 115
    .line 116
    invoke-direct {v8, v1, v2}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$GetA_P;-><init>(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v8}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    const v8, 0x7f0a04b5

    .line 123
    .line 124
    .line 125
    invoke-static {v5, v8}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    check-cast v8, Landroid/widget/TextView;

    .line 130
    .line 131
    const v9, 0x7f0a04b7

    .line 132
    .line 133
    .line 134
    invoke-static {v5, v9}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    check-cast v9, Landroid/widget/TextView;

    .line 139
    .line 140
    const-wide/16 v10, -0x1

    .line 141
    .line 142
    :try_start_0
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    const-string v13, "name"

    .line 147
    .line 148
    invoke-virtual {v12, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v12
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    .line 152
    :try_start_1
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    const-string v14, "artist"

    .line 157
    .line 158
    invoke-virtual {v13, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v13
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 162
    :try_start_2
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 163
    .line 164
    .line 165
    move-result-object v14

    .line 166
    const-string v15, "id"

    .line 167
    .line 168
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 169
    .line 170
    .line 171
    move-result-wide v14
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 172
    :try_start_3
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 173
    .line 174
    new-instance v4, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    const-string v6, "  --  "

    .line 183
    .line 184
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    const-string v6, "      "

    .line 191
    .line 192
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    new-instance v3, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;

    .line 206
    .line 207
    invoke-direct {v3, v1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;-><init>(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 211
    .line 212
    .line 213
    iget-object v3, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 214
    .line 215
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    if-eqz v3, :cond_3

    .line 220
    .line 221
    iget-object v3, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 222
    .line 223
    const v4, 0x7f130135

    .line 224
    .line 225
    .line 226
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    invoke-virtual {v0, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 231
    .line 232
    .line 233
    goto :goto_4

    .line 234
    :catch_0
    move-exception v0

    .line 235
    goto :goto_3

    .line 236
    :catch_1
    move-exception v0

    .line 237
    move-wide v14, v10

    .line 238
    goto :goto_3

    .line 239
    :catch_2
    move-exception v0

    .line 240
    move-wide v14, v10

    .line 241
    :goto_2
    const/4 v13, 0x0

    .line 242
    goto :goto_3

    .line 243
    :catch_3
    move-exception v0

    .line 244
    move-wide v14, v10

    .line 245
    const/4 v12, 0x0

    .line 246
    goto :goto_2

    .line 247
    :goto_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 248
    .line 249
    .line 250
    :cond_3
    :goto_4
    iget v0, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mLoadPlayPosition:I

    .line 251
    .line 252
    if-ne v0, v2, :cond_4

    .line 253
    .line 254
    iget-object v0, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 255
    .line 256
    invoke-static {v0, v8}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 257
    .line 258
    .line 259
    :cond_4
    iget v0, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mCurrentPlayPosition:I

    .line 260
    .line 261
    if-eq v0, v2, :cond_5

    .line 262
    .line 263
    iget-wide v3, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mPlayAudioInfoId:J

    .line 264
    .line 265
    cmp-long v0, v3, v10

    .line 266
    .line 267
    if-eqz v0, :cond_6

    .line 268
    .line 269
    cmp-long v0, v3, v14

    .line 270
    .line 271
    if-nez v0, :cond_6

    .line 272
    .line 273
    :cond_5
    iget-object v0, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 274
    .line 275
    invoke-static {v0, v8}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 276
    .line 277
    .line 278
    iput v2, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mCurrentPlayPosition:I

    .line 279
    .line 280
    :cond_6
    iget-wide v3, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mPlayAudioInfoId:J

    .line 281
    .line 282
    cmp-long v0, v3, v10

    .line 283
    .line 284
    if-eqz v0, :cond_7

    .line 285
    .line 286
    cmp-long v0, v3, v14

    .line 287
    .line 288
    if-eqz v0, :cond_8

    .line 289
    .line 290
    :cond_7
    iget v0, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mLoadPlayPosition:I

    .line 291
    .line 292
    if-eq v0, v2, :cond_8

    .line 293
    .line 294
    const/4 v3, 0x0

    .line 295
    invoke-virtual {v8, v3, v3, v3, v3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 296
    .line 297
    .line 298
    :cond_8
    const/16 v3, 0x10

    .line 299
    .line 300
    :try_start_4
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    const-string v2, "audioFileList"

    .line 305
    .line 306
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    if-eqz v0, :cond_b

    .line 311
    .line 312
    const/4 v2, 0x0

    .line 313
    :goto_5
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 314
    .line 315
    .line 316
    move-result v4

    .line 317
    if-ge v2, v4, :cond_a

    .line 318
    .line 319
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    const-string v6, "bitDepth"

    .line 324
    .line 325
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 326
    .line 327
    .line 328
    move-result v4
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_4

    .line 329
    if-le v4, v3, :cond_9

    .line 330
    .line 331
    move v3, v4

    .line 332
    :cond_9
    const/4 v4, 0x1

    .line 333
    add-int/2addr v2, v4

    .line 334
    goto :goto_5

    .line 335
    :catch_4
    move-exception v0

    .line 336
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 337
    .line 338
    .line 339
    :cond_a
    const/16 v0, 0x18

    .line 340
    .line 341
    if-ne v3, v0, :cond_b

    .line 342
    .line 343
    const v0, 0x7f0801b6

    .line 344
    .line 345
    .line 346
    invoke-virtual {v7, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 347
    .line 348
    .line 349
    const/4 v2, 0x0

    .line 350
    invoke-virtual {v7, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 351
    .line 352
    .line 353
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    const v3, 0x7f0603d8

    .line 358
    .line 359
    .line 360
    invoke-virtual {v0, v7, v3}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 361
    .line 362
    .line 363
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    invoke-virtual {v0, v7, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 368
    .line 369
    .line 370
    goto :goto_6

    .line 371
    :cond_b
    const/16 v0, 0x8

    .line 372
    .line 373
    invoke-virtual {v7, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 374
    .line 375
    .line 376
    :goto_6
    const v0, 0x7f130737

    .line 377
    .line 378
    .line 379
    if-nez v12, :cond_c

    .line 380
    .line 381
    iget-object v2, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 382
    .line 383
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v12

    .line 387
    :cond_c
    if-nez v13, :cond_d

    .line 388
    .line 389
    iget-object v2, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 390
    .line 391
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v13

    .line 395
    :cond_d
    invoke-virtual {v8, v12}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v9, v13}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 399
    .line 400
    .line 401
    move-object v2, v5

    .line 402
    :goto_7
    return-object v2
.end method

.method public getViewTypeCount()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public isEnabled(I)Z
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->checkIsTitle(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/BaseAdapter;->isEnabled(I)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public setCurrentPlayPosition(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-wide/16 v0, -0x1

    .line 23
    .line 24
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mPlayAudioInfoId:J

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/Long;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mPlayAudioInfoId:J

    .line 40
    .line 41
    :goto_1
    iput p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mCurrentPlayPosition:I

    .line 42
    .line 43
    return-void
.end method

.method public setData(Ljava/util/List;Lorg/json/JSONObject;ZDJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;",
            "Lorg/json/JSONObject;",
            "ZDJ)V"
        }
    .end annotation

    .line 1
    iput-object p2, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mAlbumJsonObject:Lorg/json/JSONObject;

    .line 2
    .line 3
    iput-boolean p3, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->canPayAlbum:Z

    .line 4
    .line 5
    iput-wide p4, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->album_price:D

    .line 6
    .line 7
    iput-wide p6, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->productId:J

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 15
    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    if-ge p2, p3, :cond_1

    .line 23
    .line 24
    iget-object p3, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p4

    .line 30
    check-cast p4, Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    add-int/lit8 p2, p2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 39
    .line 40
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getListCount(Ljava/util/List;)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iput p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->musicCount:I

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->list_list_musics:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    iput p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->diskCount:I

    .line 53
    .line 54
    return-void
.end method

.method public setLoadPlayPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mLoadPlayPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public showPaySongDialog(I)V
    .locals 4

    .line 1
    new-instance p1, LP6/A;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    const v1, 0x7f140154

    .line 6
    .line 7
    .line 8
    invoke-direct {p1, v0, v1}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    const v2, 0x7f1304d3

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Landroid/widget/TextView;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mContext:Landroid/content/Context;

    .line 37
    .line 38
    const v2, 0x7f1306e2

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 49
    .line 50
    const/4 v2, -0x2

    .line 51
    invoke-direct {v1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 52
    .line 53
    .line 54
    const/16 v2, 0x14

    .line 55
    .line 56
    const/16 v3, 0x1e

    .line 57
    .line 58
    invoke-virtual {v1, v2, v3, v2, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 68
    .line 69
    new-instance v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$4;

    .line 70
    .line 71
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$4;-><init>(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;LP6/A;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 78
    .line 79
    new-instance v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$5;

    .line 80
    .line 81
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$5;-><init>(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;LP6/A;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, LP6/A;->show()V

    .line 88
    .line 89
    .line 90
    return-void
.end method
