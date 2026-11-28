.class public Lcom/auraudio/music/dingfang/ClassifyActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;,
        Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;,
        Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;,
        Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;,
        Lcom/auraudio/music/dingfang/ClassifyActivity$mOnItemClickListener;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;

.field static mOption:LS7/c;


# instance fields
.field private ablumAllCount:I

.field private ablumCount:I

.field private album_id:J

.field private artistId:J

.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

.field private classifySingerInfoCopy:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

.field private classify_title_iv:Landroid/widget/ImageView;

.field private classifyacticity_lv:Landroid/widget/ListView;

.field private classifyactivity_mBar:Landroid/widget/ProgressBar;

.field endNum:I

.field private isGridView:Z

.field private isHasOver:Z

.field private listViewItemClickListener:Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;

.field private list_list_music:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;"
        }
    .end annotation
.end field

.field private mAlbumName:Ljava/lang/String;

.field private mArtists:Ljava/lang/String;

.field private mImgPath:Ljava/lang/String;

.field private mIntroduction:Ljava/lang/String;

.field private mIntroductionPicPath:Ljava/lang/String;

.field private mIntroductionTitle:Ljava/lang/String;

.field private mMusicCount:I

.field private mPlayerEventListener:Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;

.field private mResultDataList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private mResultData_Album:Ljava/lang/Object;

.field private mgridview:Landroid/widget/GridView;

.field private mode_iv:Landroid/widget/ImageView;

.field private myGridViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;

.field private myListViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

.field private navbar_back:Landroid/widget/ImageButton;

.field private navber_title:Landroid/widget/TextView;

.field private pay_alipsy_ib:Landroid/widget/ImageButton;

.field private pay_back_iv:Landroid/widget/ImageView;

.field private pay_checkBox_ib:Landroid/widget/ImageButton;

.field private pay_treaty_tv:Landroid/widget/TextView;

.field play_bar_layout:Landroid/widget/RelativeLayout;

.field private priceLsit:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field startNum:I

.field private switch_btn:Landroid/widget/ImageView;

.field private type_name:Landroid/widget/TextView;

.field private type_num:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/ClassifyActivity;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, LS7/c$b;

    .line 10
    .line 11
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 12
    .line 13
    .line 14
    const v1, 0x7f08048f

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, LS7/c$b;->U(I)LS7/c$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, LT7/d;->e:LT7/d;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 43
    .line 44
    const v2, 0x7f0800a8

    .line 45
    .line 46
    .line 47
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;-><init>(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, LS7/c$b;->H(Ljava/lang/Object;)LS7/c$b;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v1, Landroid/os/Handler;

    .line 55
    .line 56
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mOption:LS7/c;

    .line 68
    .line 69
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/ClassifySingerInfo;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;Lcom/auraudio/music/dingfang/ClassifyActivity$1;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mPlayerEventListener:Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->ablumCount:I

    .line 21
    .line 22
    iput v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->ablumAllCount:I

    .line 23
    .line 24
    iput v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->startNum:I

    .line 25
    .line 26
    iput v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->endNum:I

    .line 27
    .line 28
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->isHasOver:Z

    .line 29
    .line 30
    const-wide/16 v0, -0x1

    .line 31
    .line 32
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->album_id:J

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->isGridView:Z

    .line 36
    .line 37
    new-instance v0, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 43
    .line 44
    new-instance v0, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->list_list_music:Ljava/util/List;

    .line 50
    .line 51
    new-instance v0, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->priceLsit:Ljava/util/List;

    .line 57
    .line 58
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/ClassifyActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->updateMode()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/ClassifyActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getOrderAblumSong()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/dingfang/ClassifyActivity;)Landroid/widget/GridView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mgridview:Landroid/widget/GridView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myGridViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/dingfang/ClassifyActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->type_num:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1400()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/ClassifyActivity;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/dingfang/ClassifyActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->playSong(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/dingfang/ClassifyActivity;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/dingfang/ClassifyActivity;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->handleAlbumInfo(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/dingfang/ClassifyActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->updateInfo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1900(Lcom/auraudio/music/dingfang/ClassifyActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/ClassifyActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->isHasOver:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/dingfang/ClassifyActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->isHasOver:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$2100(Lcom/auraudio/music/dingfang/ClassifyActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->priceLsit:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2200(Lcom/auraudio/music/dingfang/ClassifyActivity;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->album_id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/ClassifyActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyactivity_mBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/ClassifyActivity;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->artistId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifySingerInfoCopy:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/dingfang/ClassifyActivity;Lcom/auraudio/music/dingfang/ClassifySingerInfo;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifySingerInfoCopy:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/ClassifyActivity;)Landroid/widget/ListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyacticity_lv:Landroid/widget/ListView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/dingfang/ClassifyActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->ablumAllCount:I

    .line 2
    .line 3
    return p1
.end method

.method private checkIsCurrentPlaylist(Ljava/lang/Object;I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getDiskPosition(I)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumDataTool;->getAlbumPlaylistName(Ljava/lang/Object;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    return v0

    .line 34
    :cond_1
    const/4 p1, 0x1

    .line 35
    return p1

    .line 36
    :cond_2
    return v0
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f08048f

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private getAblumSong(J)V
    .locals 3

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/dingfang/ClassifyActivity$4;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$4;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->searchAlubm(JLcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private getDataList(Ljava/lang/Object;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;"
        }
    .end annotation

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    const-string v1, "disks"

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-ge v2, v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-string v4, "musics"

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    :goto_1
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-ge v5, v6, :cond_0

    .line 43
    .line 44
    invoke-virtual {v3, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    add-int/lit8 v5, v5, 0x1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catch_0
    move-exception p1

    .line 55
    goto :goto_2

    .line 56
    :cond_0
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-object v0
.end method

.method private getDiskPosition(I)I
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_2

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lorg/json/JSONObject;

    .line 18
    .line 19
    new-instance v3, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    :try_start_0
    const-string v3, "disks"

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const/4 v3, 0x0

    .line 31
    :goto_1
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-ge v3, v4, :cond_1

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const-string v5, "musics"

    .line 42
    .line 43
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    add-int/lit8 p1, p1, -0x1

    .line 47
    .line 48
    if-gez p1, :cond_0

    .line 49
    .line 50
    return v3

    .line 51
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catch_0
    move-exception v2

    .line 55
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    const/4 p1, -0x1

    .line 62
    return p1
.end method

.method private getOrderAblumSong()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->ablumCount:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->ablumAllCount:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 8
    .line 9
    iget-object v1, v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 10
    .line 11
    add-int/lit8 v2, v0, 0x1

    .line 12
    .line 13
    iput v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->ablumCount:I

    .line 14
    .line 15
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getId()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getAblumSong(J)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    iput v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->ablumCount:I

    .line 31
    .line 32
    iput v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->ablumAllCount:I

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyactivity_mBar:Landroid/widget/ProgressBar;

    .line 35
    .line 36
    const/16 v1, 0x8

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method

.method private handleAlbumInfo(Ljava/lang/Object;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultData_Album:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Lorg/json/JSONObject;

    .line 13
    .line 14
    :try_start_0
    const-string v1, "name"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iput-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mAlbumName:Ljava/lang/String;

    .line 21
    .line 22
    const-string v1, "smallimg"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iput-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mImgPath:Ljava/lang/String;

    .line 29
    .line 30
    const-string v1, "introduction"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mIntroduction:Ljava/lang/String;

    .line 37
    .line 38
    const-string v1, "artists"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mArtists:Ljava/lang/String;

    .line 45
    .line 46
    const-string v1, "musiccount"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    iput v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mMusicCount:I

    .line 53
    .line 54
    const-string v1, "cn_name"

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iput-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mIntroductionTitle:Ljava/lang/String;

    .line 61
    .line 62
    const-string v1, "technology"

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iput-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mIntroductionPicPath:Ljava/lang/String;

    .line 69
    .line 70
    const-string v1, "price"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 73
    .line 74
    .line 75
    move-result-wide v0

    .line 76
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->priceLsit:Ljava/util/List;

    .line 77
    .line 78
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->list_list_music:Ljava/util/List;

    .line 86
    .line 87
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :catch_0
    move-exception p1

    .line 96
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    :goto_0
    return-void
.end method

.method private initBottomBar()V
    .locals 2

    .line 1
    const v0, 0x7f0a054e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initData()V
    .locals 5

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myGridViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mgridview:Landroid/widget/GridView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 14
    .line 15
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyacticity_lv:Landroid/widget/ListView;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mgridview:Landroid/widget/GridView;

    .line 32
    .line 33
    const/4 v1, 0x5

    .line 34
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mgridview:Landroid/widget/GridView;

    .line 39
    .line 40
    const/4 v1, 0x3

    .line 41
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 42
    .line 43
    .line 44
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const-wide/16 v2, -0x1

    .line 53
    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    const-string v4, "ArtistId"

    .line 57
    .line 58
    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    instance-of v4, v1, Ljava/lang/String;

    .line 63
    .line 64
    if-eqz v4, :cond_2

    .line 65
    .line 66
    check-cast v1, Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-nez v4, :cond_1

    .line 73
    .line 74
    invoke-static {v1}, Landroid/text/TextUtils;->isDigitsOnly(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_1

    .line 79
    .line 80
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v1

    .line 84
    iput-wide v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->artistId:J

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    iput-wide v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->artistId:J

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    check-cast v1, Ljava/lang/Long;

    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 93
    .line 94
    .line 95
    move-result-wide v1

    .line 96
    iput-wide v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->artistId:J

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    iput-wide v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->artistId:J

    .line 100
    .line 101
    :goto_1
    const-string v1, "name"

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    const-string v2, "URL"

    .line 108
    .line 109
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    const-string v3, "mClassifyName"

    .line 114
    .line 115
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iget-object v3, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->type_name:Landroid/widget/TextView;

    .line 120
    .line 121
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 122
    .line 123
    .line 124
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->navber_title:Landroid/widget/TextView;

    .line 125
    .line 126
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classify_title_iv:Landroid/widget/ImageView;

    .line 130
    .line 131
    invoke-direct {p0, v2, v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 132
    .line 133
    .line 134
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->artistId:J

    .line 135
    .line 136
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getAlbumListByArtistId(J)V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method private initListeren()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->listViewItemClickListener:Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->listViewItemClickListener:Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mgridview:Landroid/widget/GridView;

    .line 18
    .line 19
    new-instance v1, Lcom/auraudio/music/dingfang/ClassifyActivity$mOnItemClickListener;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$mOnItemClickListener;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mode_iv:Landroid/widget/ImageView;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->switch_btn:Landroid/widget/ImageView;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyacticity_lv:Landroid/widget/ListView;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->listViewItemClickListener:Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mgridview:Landroid/widget/GridView;

    .line 45
    .line 46
    new-instance v1, Lcom/auraudio/music/dingfang/ClassifyActivity$1;

    .line 47
    .line 48
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$1;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyacticity_lv:Landroid/widget/ListView;

    .line 55
    .line 56
    new-instance v1, Lcom/auraudio/music/dingfang/ClassifyActivity$2;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$2;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method private initView()V
    .locals 2

    .line 1
    const v0, 0x7f0d00fe

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a07d2

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 15
    .line 16
    new-instance v1, Lcom/auraudio/music/dingfang/b;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/b;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 22
    .line 23
    .line 24
    const v0, 0x7f0a055c

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/widget/GridView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mgridview:Landroid/widget/GridView;

    .line 34
    .line 35
    const v0, 0x7f0a0991

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/TextView;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->type_name:Landroid/widget/TextView;

    .line 45
    .line 46
    const v0, 0x7f0a03e9

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroid/widget/ImageButton;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 62
    .line 63
    const v1, 0x7f1300fa

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    const v0, 0x7f0a094a

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Landroid/widget/TextView;

    .line 81
    .line 82
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->navber_title:Landroid/widget/TextView;

    .line 83
    .line 84
    const v0, 0x7f0a0186

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Landroid/widget/ImageView;

    .line 92
    .line 93
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classify_title_iv:Landroid/widget/ImageView;

    .line 94
    .line 95
    const v0, 0x7f0a0189

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Landroid/widget/ProgressBar;

    .line 103
    .line 104
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyactivity_mBar:Landroid/widget/ProgressBar;

    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyactivity_mBar:Landroid/widget/ProgressBar;

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 113
    .line 114
    .line 115
    const v0, 0x7f0a0992

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Landroid/widget/TextView;

    .line 123
    .line 124
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->type_num:Landroid/widget/TextView;

    .line 125
    .line 126
    const v0, 0x7f0a0578

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Landroid/widget/ImageView;

    .line 134
    .line 135
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mode_iv:Landroid/widget/ImageView;

    .line 136
    .line 137
    const v0, 0x7f0a084a

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Landroid/widget/ImageView;

    .line 145
    .line 146
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->switch_btn:Landroid/widget/ImageView;

    .line 147
    .line 148
    const v0, 0x7f0a0188

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Landroid/widget/ListView;

    .line 156
    .line 157
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyacticity_lv:Landroid/widget/ListView;

    .line 158
    .line 159
    return-void
.end method

.method private synthetic lambda$initView$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private playSong(I)V
    .locals 7

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getDiskNum(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getAlbumPosition(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iput-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultData_Album:Ljava/lang/Object;

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getDiskPosition(I)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    :goto_0
    if-ge v3, v1, :cond_3

    .line 31
    .line 32
    iget-object v4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-static {v4}, Lcom/auraudio/music/dingfang/OnlineAlbumDataTool;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const/4 v5, 0x0

    .line 43
    :goto_1
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-ge v5, v6, :cond_2

    .line 48
    .line 49
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    check-cast v6, Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    add-int/lit8 v6, v6, 0x1

    .line 60
    .line 61
    sub-int/2addr p1, v6

    .line 62
    add-int/lit8 v5, v5, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultData_Album:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v2, Lorg/json/JSONObject;

    .line 75
    .line 76
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getMediaListForAlbum(Lorg/json/JSONObject;I)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultData_Album:Ljava/lang/Object;

    .line 81
    .line 82
    invoke-static {v1, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumDataTool;->getRealPosition(Ljava/lang/Object;I)I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz v0, :cond_4

    .line 87
    .line 88
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 93
    .line 94
    .line 95
    :cond_4
    return-void
.end method

.method public static setMargins(Landroid/view/View;IIII)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/dingfang/ClassifyActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method private updateInfo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->list_list_music:Ljava/util/List;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->setData(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private updateMode()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/dingfang/ClassifyActivity$5;->$SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_3

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq v0, v1, :cond_2

    .line 22
    .line 23
    const/4 v1, 0x3

    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    if-eq v0, v1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mode_iv:Landroid/widget/ImageView;

    .line 31
    .line 32
    const v1, 0x7f0801a8

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mode_iv:Landroid/widget/ImageView;

    .line 40
    .line 41
    const v1, 0x7f0801a7

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mode_iv:Landroid/widget/ImageView;

    .line 49
    .line 50
    const v1, 0x7f0801a5

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mode_iv:Landroid/widget/ImageView;

    .line 58
    .line 59
    const v1, 0x7f0801a9

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 63
    .line 64
    .line 65
    :goto_0
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x8

    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_1
    return-void
.end method


# virtual methods
.method public getAblumPositionOfID(J)I
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 4
    .line 5
    iget-object v2, v2, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 14
    .line 15
    iget-object v2, v2, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getId()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    cmp-long v4, p1, v2

    .line 28
    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    return v1

    .line 32
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return v0
.end method

.method public getAlbumInfoOfPosition(I)Lorg/json/JSONObject;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_2

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lorg/json/JSONObject;

    .line 20
    .line 21
    const-string v3, "disks"

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x0

    .line 28
    :goto_1
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-ge v4, v5, :cond_1

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    const-string v6, "musics"

    .line 39
    .line 40
    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-lez v6, :cond_0

    .line 49
    .line 50
    add-int/lit8 p1, p1, -0x1

    .line 51
    .line 52
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    sub-int/2addr p1, v5

    .line 57
    if-gtz p1, :cond_0

    .line 58
    .line 59
    return-object v2

    .line 60
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const/4 p1, 0x0

    .line 67
    return-object p1
.end method

.method public getAlbumListByArtistId(J)V
    .locals 4

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 p2, 0x1

    .line 6
    new-array p2, p2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    aput-object p1, p2, v0

    .line 10
    .line 11
    const-string p1, "hiby://hibymusic/content/artist/%d/album"

    .line 12
    .line 13
    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const-string v0, "www.dfim.com"

    .line 26
    .line 27
    invoke-virtual {p2, v0}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    new-instance v0, Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->startNum:I

    .line 39
    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-string v2, "startIndex"

    .line 45
    .line 46
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    const/16 v1, 0xf

    .line 50
    .line 51
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const-string v3, "maxCount"

    .line 56
    .line 57
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    iget v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->startNum:I

    .line 61
    .line 62
    add-int/2addr v2, v1

    .line 63
    iput v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->startNum:I

    .line 64
    .line 65
    new-instance v1, Lcom/auraudio/music/dingfang/ClassifyActivity$3;

    .line 66
    .line 67
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$3;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V

    .line 68
    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    invoke-interface {p2, p1, v0, v2, v1}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 72
    .line 73
    .line 74
    :cond_0
    return-void
.end method

.method public getAlbumListOfPosition(I)Lorg/json/JSONArray;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_2

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lorg/json/JSONObject;

    .line 20
    .line 21
    const-string v3, "disks"

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/4 v3, 0x0

    .line 28
    :goto_1
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-ge v3, v4, :cond_1

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    const-string v5, "musics"

    .line 39
    .line 40
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-lez v5, :cond_0

    .line 49
    .line 50
    add-int/lit8 p1, p1, -0x1

    .line 51
    .line 52
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    sub-int/2addr p1, v5

    .line 57
    if-gtz p1, :cond_0

    .line 58
    .line 59
    return-object v4

    .line 60
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const/4 p1, 0x0

    .line 67
    return-object p1
.end method

.method public getAlbumPosition(I)I
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_2

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lorg/json/JSONObject;

    .line 18
    .line 19
    :try_start_0
    const-string v3, "disks"

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_1
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 27
    .line 28
    .line 29
    move-result v4
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    if-ge v3, v4, :cond_1

    .line 31
    .line 32
    add-int/lit8 p1, p1, -0x1

    .line 33
    .line 34
    if-gez p1, :cond_0

    .line 35
    .line 36
    return v1

    .line 37
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catch_0
    move-exception v2

    .line 41
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p1, -0x1

    .line 48
    return p1
.end method

.method public getDiskNum(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getdata()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-ge v1, v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    sub-int/2addr p1, v2

    .line 27
    if-gtz p1, :cond_0

    .line 28
    .line 29
    return v1

    .line 30
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, -0x1

    .line 34
    return p1
.end method

.method public getDiskNumOfPosition(I)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_2

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mResultDataList:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lorg/json/JSONObject;

    .line 20
    .line 21
    const-string v3, "disks"

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/4 v3, 0x0

    .line 28
    :goto_1
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-ge v3, v4, :cond_1

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    const-string v5, "musics"

    .line 39
    .line 40
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-lez v6, :cond_0

    .line 49
    .line 50
    add-int/lit8 p1, p1, -0x1

    .line 51
    .line 52
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    sub-int/2addr p1, v5

    .line 57
    if-gtz p1, :cond_0

    .line 58
    .line 59
    const-string p1, "name"

    .line 60
    .line 61
    invoke-virtual {v4, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    return p1

    .line 66
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a03e9

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_8

    .line 9
    .line 10
    const v0, 0x7f0a0578

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_7

    .line 14
    .line 15
    const v0, 0x7f0a084a

    .line 16
    .line 17
    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    goto/16 :goto_1

    .line 21
    .line 22
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->isGridView:Z

    .line 23
    .line 24
    const/16 v0, 0x8

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    if-eqz p1, :cond_6

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyacticity_lv:Landroid/widget/ListView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mgridview:Landroid/widget/GridView;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget-object v2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->switch_btn:Landroid/widget/ImageView;

    .line 44
    .line 45
    const v3, 0x7f0804c2

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v2, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 49
    .line 50
    .line 51
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->isGridView:Z

    .line 52
    .line 53
    iget p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->ablumCount:I

    .line 54
    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyactivity_mBar:Landroid/widget/ProgressBar;

    .line 59
    .line 60
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 64
    .line 65
    if-nez p1, :cond_2

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 69
    .line 70
    if-nez p1, :cond_3

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-nez p1, :cond_4

    .line 78
    .line 79
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyactivity_mBar:Landroid/widget/ProgressBar;

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 82
    .line 83
    .line 84
    :cond_4
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 85
    .line 86
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 87
    .line 88
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-ge v1, p1, :cond_5

    .line 93
    .line 94
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->list_list_music:Ljava/util/List;

    .line 95
    .line 96
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 97
    .line 98
    .line 99
    add-int/lit8 v1, v1, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 103
    .line 104
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 105
    .line 106
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->ablumAllCount:I

    .line 111
    .line 112
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getOrderAblumSong()V

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->classifyacticity_lv:Landroid/widget/ListView;

    .line 117
    .line 118
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mgridview:Landroid/widget/GridView;

    .line 122
    .line 123
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 124
    .line 125
    .line 126
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->switch_btn:Landroid/widget/ImageView;

    .line 131
    .line 132
    const v1, 0x7f0804c1

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 136
    .line 137
    .line 138
    const/4 p1, 0x1

    .line 139
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->isGridView:Z

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_7
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setNextPlayMode(Landroid/content/Context;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_8
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 151
    .line 152
    .line 153
    :goto_1
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->updatePlayBar(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mgridview:Landroid/widget/GridView;

    .line 16
    .line 17
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 18
    .line 19
    if-ne p1, v1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 p1, 0x5

    .line 24
    :goto_1
    invoke-virtual {v0, p1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->initView()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->initData()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->initListeren()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->initBottomBar()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->mPlayerEventListener:Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    const p1, 0x7f0a08ac

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->removePlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myGridViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->removePlayStateListener()V

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->addPlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity;->myGridViewAdapter:Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->addPlayStateListener()V

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 16
    .line 17
    .line 18
    return-void
.end method
