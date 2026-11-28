.class Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$GetA_P;,
        Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ShowContextMenu;,
        Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;,
        Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$Response;
    }
.end annotation


# static fields
.field private static final DEFAULT_ITEM:I = 0x0

.field public static final TITLE_ITEM:I = 0x1


# instance fields
.field private currentDiskPosition:I

.field private diskCount:I

.field private list_list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;

.field private mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

.field private musicCount:I

.field final synthetic this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->diskCount:I

    .line 15
    .line 16
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->musicCount:I

    .line 17
    .line 18
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->currentDiskPosition:I

    .line 19
    .line 20
    iput-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    return-void
.end method

.method public static synthetic access$2000(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method private addAllSongMethod(I)V
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 7
    .line 8
    invoke-virtual {v1, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getAlbumListOfPosition(I)Lorg/json/JSONArray;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-ge v1, v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 26
    .line 27
    invoke-direct {v3, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 39
    .line 40
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/AudioOption;->showPlaylist(Ljava/util/List;Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 45
    .line 46
    const v0, 0x7f1301ce

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :goto_2
    return-void
.end method

.method private addSongMethod(I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 6
    .line 7
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AudioOption;->showPlaylist(Ljava/util/List;Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private downLoadAllMethod(IZ)V
    .locals 0

    .line 1
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getAlbumListOfPosition(I)Lorg/json/JSONArray;

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getDiskNumOfPosition(I)I
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception p1

    .line 13
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method private downLoadSongMethod(IZ)V
    .locals 2

    .line 1
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getDiskNumOfPosition(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v1, "ClassifyActivity disknum = "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception p1

    .line 31
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const v0, 0x7f130210

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method private getCurrentDiskPosition(I)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    sub-int/2addr p1, v2

    .line 24
    add-int/lit8 p1, p1, -0x1

    .line 25
    .line 26
    if-gez p1, :cond_0

    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    return v1

    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return v0
.end method

.method private getInnerItemViewType(I)I
    .locals 0

    const/4 p1, 0x0

    return p1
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
    iget-object v4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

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
    iget-object v4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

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
    sub-int/2addr v4, v3

    .line 35
    if-ltz v4, :cond_0

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lorg/json/JSONObject;

    .line 50
    .line 51
    return-object p1

    .line 52
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    move v3, v2

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const/4 p1, 0x0

    .line 57
    return-object p1
.end method


# virtual methods
.method public addPlayStateListener()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/R1;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, p0, v2}, Lcom/auraudio/music/ui/fragment/R1;-><init>(Landroid/content/Context;Landroid/widget/BaseAdapter;Lcom/auraudio/music/ui/fragment/R1$c;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public checkAblumPermission(ILcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;)Z
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "albumid"

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    iget-object v3, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 13
    .line 14
    invoke-virtual {v3, v1, v2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getAblumPositionOfID(J)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    iget-object v4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 19
    .line 20
    invoke-static {v4}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$2100(Lcom/auraudio/music/dingfang/ClassifyActivity;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-le v4, v3, :cond_1

    .line 29
    .line 30
    iget-object v4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 31
    .line 32
    invoke-static {v4}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$2100(Lcom/auraudio/music/dingfang/ClassifyActivity;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Ljava/lang/Double;

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 43
    .line 44
    .line 45
    move-result-wide v4

    .line 46
    const-wide/16 v6, 0x0

    .line 47
    .line 48
    const/4 v8, 0x1

    .line 49
    cmpl-double v9, v4, v6

    .line 50
    .line 51
    if-lez v9, :cond_0

    .line 52
    .line 53
    new-instance v4, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;

    .line 54
    .line 55
    invoke-direct {v4, p0, p2, p1, v3}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;ILjava/lang/Double;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v8, v1, v2, v4}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->checkProductAlreadyBuy(IJLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    return v0

    .line 62
    :catch_0
    move-exception p1

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    return v8

    .line 65
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 69
    .line 70
    const p2, 0x7f1301ce

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return v0
.end method

.method public checkAblumPermissionToPay(ILcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;)Z
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "albumid"

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    iget-object v3, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 13
    .line 14
    invoke-virtual {v3, v1, v2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getAblumPositionOfID(J)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    iget-object v4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 19
    .line 20
    invoke-static {v4}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$2100(Lcom/auraudio/music/dingfang/ClassifyActivity;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-le v4, v3, :cond_1

    .line 29
    .line 30
    iget-object v4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 31
    .line 32
    invoke-static {v4}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$2100(Lcom/auraudio/music/dingfang/ClassifyActivity;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Ljava/lang/Double;

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 43
    .line 44
    .line 45
    move-result-wide v4

    .line 46
    const-wide/16 v6, 0x0

    .line 47
    .line 48
    const/4 v8, 0x1

    .line 49
    cmpl-double v9, v4, v6

    .line 50
    .line 51
    if-lez v9, :cond_0

    .line 52
    .line 53
    new-instance v4, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$4;

    .line 54
    .line 55
    invoke-direct {v4, p0, p2, p1, v3}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$4;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;ILjava/lang/Double;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v8, v1, v2, v4}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->checkProductAlreadyBuy(IJLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    return v0

    .line 62
    :catch_0
    move-exception p1

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    return v8

    .line 65
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 69
    .line 70
    const p2, 0x7f1301ce

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return v0
.end method

.method public checkIsSameMusic(ILjava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v0, v0, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 29
    .line 30
    invoke-static {v2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v2, v2, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getArtist()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_0

    .line 63
    .line 64
    const/4 p1, 0x1

    .line 65
    return p1

    .line 66
    :cond_0
    return v1
.end method

.method public checkSongPermission(ILcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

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
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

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
    new-instance v3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$1;

    .line 29
    .line 30
    invoke-direct {v3, p0, p2, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$1;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;I)V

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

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

.method public checkSongPermissionToPay(ILcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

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
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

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
    new-instance v3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$2;

    .line 29
    .line 30
    invoke-direct {v3, p0, p2, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$2;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;I)V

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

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
    iget v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->diskCount:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->musicCount:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getItemViewType(I)I
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_5

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_2

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    iget-object v4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-ge v0, v4, :cond_4

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    return v1

    .line 29
    :cond_1
    if-nez v0, :cond_2

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    iget-object v4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 33
    .line 34
    add-int/lit8 v5, v0, -0x1

    .line 35
    .line 36
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    add-int/2addr v2, v4

    .line 47
    add-int v4, v2, v3

    .line 48
    .line 49
    add-int/2addr v4, v1

    .line 50
    if-ne p1, v4, :cond_3

    .line 51
    .line 52
    return v1

    .line 53
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    invoke-super {p0, p1}, Landroid/widget/BaseAdapter;->getItemViewType(I)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    return p1

    .line 63
    :cond_5
    :goto_2
    return v1
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 12

    .line 1
    const/4 p3, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getItemViewType(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_4

    .line 13
    .line 14
    :cond_0
    if-nez p2, :cond_1

    .line 15
    .line 16
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 17
    .line 18
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const v1, 0x7f0d0116

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    :cond_1
    const v1, 0x7f0a05f4

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Landroid/widget/TextView;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getCurrentDiskPosition(I)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-array v0, v0, [Ljava/lang/Object;

    .line 53
    .line 54
    aput-object p1, v0, p3

    .line 55
    .line 56
    const p1, 0x7f130201

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, p1, v0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    goto/16 :goto_4

    .line 67
    .line 68
    :cond_2
    if-nez p2, :cond_3

    .line 69
    .line 70
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 71
    .line 72
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    const v0, 0x7f0d01ac

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, v0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const/16 v1, 0xa

    .line 90
    .line 91
    invoke-static {v0, v1}, LI6/b;->a(Landroid/content/res/Resources;I)I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    invoke-virtual {p2, v0, p3, p3, p3}, Landroid/view/View;->setPadding(IIII)V

    .line 96
    .line 97
    .line 98
    const v0, 0x7f0a04b5

    .line 99
    .line 100
    .line 101
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Landroid/widget/TextView;

    .line 106
    .line 107
    const v1, 0x7f0a04b7

    .line 108
    .line 109
    .line 110
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Landroid/widget/TextView;

    .line 115
    .line 116
    const v3, 0x7f0a04b4

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    check-cast v3, Landroid/widget/ImageView;

    .line 124
    .line 125
    const v4, 0x7f0a07dd

    .line 126
    .line 127
    .line 128
    invoke-virtual {p2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    check-cast v4, Landroid/widget/ImageView;

    .line 133
    .line 134
    const-string v5, ""

    .line 135
    .line 136
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    if-eqz v6, :cond_5

    .line 141
    .line 142
    const-string v7, "name"

    .line 143
    .line 144
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v7
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    .line 148
    :try_start_1
    const-string v8, "artist"

    .line 149
    .line 150
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    const-string v8, "albumimg"

    .line 155
    .line 156
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    const-string v8, "price"

    .line 161
    .line 162
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 163
    .line 164
    .line 165
    move-result-wide v8

    .line 166
    const-wide/16 v10, 0x0

    .line 167
    .line 168
    cmpl-double v6, v8, v10

    .line 169
    .line 170
    if-lez v6, :cond_4

    .line 171
    .line 172
    if-eqz v4, :cond_4

    .line 173
    .line 174
    invoke-virtual {v4, p3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    const v8, 0x7f0603d8

    .line 182
    .line 183
    .line 184
    invoke-virtual {v6, v4, v8}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 185
    .line 186
    .line 187
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-virtual {v6, v4, p3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :catch_0
    move-exception p3

    .line 196
    move-object v4, v2

    .line 197
    move-object v2, v7

    .line 198
    goto :goto_1

    .line 199
    :cond_4
    :goto_0
    move-object p3, v2

    .line 200
    move-object v2, v7

    .line 201
    goto :goto_2

    .line 202
    :catch_1
    move-exception p3

    .line 203
    move-object v4, v2

    .line 204
    goto :goto_1

    .line 205
    :cond_5
    move-object p3, v2

    .line 206
    goto :goto_2

    .line 207
    :goto_1
    invoke-static {p3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 208
    .line 209
    .line 210
    move-object p3, v4

    .line 211
    :goto_2
    const v4, 0x7f130737

    .line 212
    .line 213
    .line 214
    if-nez v2, :cond_6

    .line 215
    .line 216
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 217
    .line 218
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    :cond_6
    if-nez p3, :cond_7

    .line 223
    .line 224
    iget-object p3, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 225
    .line 226
    invoke-virtual {p3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p3

    .line 230
    :cond_7
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 231
    .line 232
    .line 233
    const/16 v4, 0x136

    .line 234
    .line 235
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setMaxWidth(I)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 239
    .line 240
    .line 241
    const p3, 0x7f0a06cc

    .line 242
    .line 243
    .line 244
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 245
    .line 246
    .line 247
    move-result-object p3

    .line 248
    check-cast p3, Landroid/widget/ImageView;

    .line 249
    .line 250
    invoke-virtual {p0, p1, v2}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->checkIsSameMusic(ILjava/lang/String;)Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-eqz v1, :cond_8

    .line 255
    .line 256
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 257
    .line 258
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 259
    .line 260
    .line 261
    goto :goto_3

    .line 262
    :cond_8
    invoke-static {v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    .line 263
    .line 264
    .line 265
    :goto_3
    new-instance v1, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$GetA_P;

    .line 266
    .line 267
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$GetA_P;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;I)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    new-instance p1, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ShowContextMenu;

    .line 274
    .line 275
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ShowContextMenu;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;)V

    .line 276
    .line 277
    .line 278
    const/high16 v1, 0x3f800000    # 1.0f

    .line 279
    .line 280
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 284
    .line 285
    .line 286
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 287
    .line 288
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    invoke-virtual {p1, v5}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    const p3, 0x7f080492

    .line 297
    .line 298
    .line 299
    invoke-virtual {p1, p3}, LI2/f;->x0(I)LI2/f;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    invoke-virtual {p1, v3}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 304
    .line 305
    .line 306
    :goto_4
    return-object p2
.end method

.method public getViewTypeCount()I
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/BaseAdapter;->getViewTypeCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    return v0
.end method

.method public getdata()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public payAlbum(ID)V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getAlbumInfoOfPosition(I)Lorg/json/JSONObject;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "productid"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getObjectForPosition(I)Lorg/json/JSONObject;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v2, "albumname"

    .line 18
    .line 19
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance v2, Landroid/content/Intent;

    .line 24
    .line 25
    iget-object v3, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 26
    .line 27
    const-class v4, Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 28
    .line 29
    invoke-direct {v2, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 30
    .line 31
    .line 32
    const-string v3, "payment_mode"

    .line 33
    .line 34
    const/4 v4, 0x2

    .line 35
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    sget-object v3, Lcom/auraudio/music/dingfang/PaymentActivity;->SONG_NAME:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v2, v3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    sget-object p1, Lcom/auraudio/music/dingfang/PaymentActivity;->PRODUCTID:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v2, p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    sget-object p1, Lcom/auraudio/music/dingfang/PaymentActivity;->PRICE:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v2, p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;D)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    sget-object p1, Lcom/auraudio/music/dingfang/PaymentActivity;->MODLE_SONG_TYPE:Ljava/lang/String;

    .line 54
    .line 55
    sget p2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAY_ALBUM:I

    .line 56
    .line 57
    invoke-virtual {v2, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    sget-object p1, Lcom/auraudio/music/dingfang/PaymentActivity;->SONG_ID:Ljava/lang/String;

    .line 61
    .line 62
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 63
    .line 64
    invoke-static {p2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$2200(Lcom/auraudio/music/dingfang/ClassifyActivity;)J

    .line 65
    .line 66
    .line 67
    move-result-wide p2

    .line 68
    invoke-virtual {v2, p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 72
    .line 73
    invoke-virtual {p1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :catch_0
    move-exception p1

    .line 78
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    :goto_0
    return-void
.end method

.method public paysong(I)V
    .locals 0

    return-void
.end method

.method public removePlayStateListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/R1;->e()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setData(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 31
    .line 32
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getListCount(Ljava/util/List;)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->musicCount:I

    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->list_list:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->diskCount:I

    .line 45
    .line 46
    return-void
.end method

.method public showPayAlbumDialog(ID)V
    .locals 9

    .line 1
    new-instance v6, LP6/A;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    const v1, 0x7f140154

    .line 6
    .line 7
    .line 8
    invoke-direct {v6, v0, v1}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {v6, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, v6, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    const v2, 0x7f1304cb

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 37
    .line 38
    const v2, 0x7f1306e1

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
    invoke-virtual {v6, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    iget-object v7, v6, LP6/A;->c:Landroid/widget/TextView;

    .line 68
    .line 69
    new-instance v8, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;

    .line 70
    .line 71
    move-object v0, v8

    .line 72
    move-object v1, p0

    .line 73
    move-object v2, v6

    .line 74
    move v3, p1

    .line 75
    move-wide v4, p2

    .line 76
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;LP6/A;ID)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v7, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, v6, LP6/A;->d:Landroid/widget/TextView;

    .line 83
    .line 84
    new-instance p2, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$8;

    .line 85
    .line 86
    invoke-direct {p2, p0, v6}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$8;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;LP6/A;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v6}, LP6/A;->show()V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public showPaySongDialog(I)V
    .locals 5

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    const v3, 0x7f1304d3

    .line 20
    .line 21
    .line 22
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    new-instance v1, Landroid/widget/TextView;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-direct {v1, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->mContext:Landroid/content/Context;

    .line 37
    .line 38
    const v3, 0x7f1306e2

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 49
    .line 50
    const/4 v3, -0x2

    .line 51
    invoke-direct {v2, v3, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 52
    .line 53
    .line 54
    const/16 v3, 0x14

    .line 55
    .line 56
    const/16 v4, 0x1e

    .line 57
    .line 58
    invoke-virtual {v2, v3, v4, v3, v4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 68
    .line 69
    new-instance v2, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$5;

    .line 70
    .line 71
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$5;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;LP6/A;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 78
    .line 79
    new-instance v1, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$6;

    .line 80
    .line 81
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$6;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;LP6/A;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, LP6/A;->show()V

    .line 88
    .line 89
    .line 90
    return-void
.end method
