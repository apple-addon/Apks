.class public Lcom/auraudio/music/ui/adapters/DownloadingAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;,
        Lcom/auraudio/music/ui/adapters/DownloadingAdapter$CancleDownloadListener;,
        Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;
    }
.end annotation


# static fields
.field public static DOWNLOAD_LIST:Ljava/lang/String; = "DOWNLOAD_LIST"


# instance fields
.field private final ALL_PAUSE_DOWNLOAD:I

.field private final ALL_START_DOWNLOAD:I

.field private final DOWNLOAD_CLEAN:I

.field private downloadingFragment:Lcom/auraudio/music/ui/fragment/DownloadingFragment;

.field handler_clean_stop:Landroid/os/Handler;

.field public historyPath:Ljava/lang/String;

.field public itemsList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;

.field private mDownloadDBInfo:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lh5/b;",
            ">;"
        }
    .end annotation
.end field

.field private mDownloadSonginInfos:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh5/b;",
            ">;"
        }
    .end annotation
.end field

.field private mInflater:Landroid/view/LayoutInflater;

.field private mItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private map:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lh5/g;",
            ">;"
        }
    .end annotation
.end field

.field public tempPath:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/ui/fragment/DownloadingFragment;)V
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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->itemsList:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mDownloadDBInfo:Ljava/util/HashMap;

    .line 24
    .line 25
    const/4 v0, -0x1

    .line 26
    iput v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->DOWNLOAD_CLEAN:I

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->ALL_PAUSE_DOWNLOAD:I

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    iput v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->ALL_START_DOWNLOAD:I

    .line 33
    .line 34
    new-instance v0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->handler_clean_stop:Landroid/os/Handler;

    .line 40
    .line 41
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->downloadingFragment:Lcom/auraudio/music/ui/fragment/DownloadingFragment;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 58
    .line 59
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p1, p1, Lh5/i;->a:Ljava/util/HashMap;

    .line 64
    .line 65
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->map:Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_0

    .line 80
    .line 81
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->map:Ljava/util/HashMap;

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Lh5/g;

    .line 92
    .line 93
    new-instance v1, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;

    .line 94
    .line 95
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;-><init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Lh5/g;->z(Lh5/g$e;)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->read_DB_process()V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method private SetFoucsMove(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mDownloadDBInfo:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method private read_DB_process()V
    .locals 4

    .line 1
    invoke-static {}, Lh5/d;->GetSonginfo()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mDownloadSonginInfos:Ljava/util/List;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mDownloadSonginInfos:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_2

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mDownloadSonginInfos:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lh5/b;

    .line 23
    .line 24
    iget-object v1, v1, Lh5/b;->b:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mDownloadDBInfo:Ljava/util/HashMap;

    .line 42
    .line 43
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mDownloadSonginInfos:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Lh5/b;

    .line 50
    .line 51
    invoke-virtual {v2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    return-void
.end method


# virtual methods
.method public clearAllItem()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->handler_clean_stop:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public continueDownloading()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->handler_clean_stop:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getCount()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->downloadingFragment:Lcom/auraudio/music/ui/fragment/DownloadingFragment;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->d:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->downloadingFragment:Lcom/auraudio/music/ui/fragment/DownloadingFragment;

    .line 22
    .line 23
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->d:Landroid/widget/TextView;

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 7

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 4
    .line 5
    const p3, 0x7f0d0124

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    :cond_0
    const p3, 0x7f0a0208

    .line 14
    .line 15
    .line 16
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    check-cast p3, Landroid/widget/TextView;

    .line 21
    .line 22
    const v0, 0x7f0a0207

    .line 23
    .line 24
    .line 25
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/widget/TextView;

    .line 30
    .line 31
    const v1, 0x7f0a0209

    .line 32
    .line 33
    .line 34
    invoke-static {p2, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroid/widget/TextView;

    .line 39
    .line 40
    const v2, 0x7f0a0206

    .line 41
    .line 42
    .line 43
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Landroid/widget/ProgressBar;

    .line 48
    .line 49
    const v3, 0x7f0a013a

    .line 50
    .line 51
    .line 52
    invoke-static {p2, v3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Landroid/widget/ImageButton;

    .line 57
    .line 58
    const v4, 0x7f0a065b

    .line 59
    .line 60
    .line 61
    invoke-static {p2, v4}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    check-cast v4, Landroid/widget/ImageButton;

    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-eqz v5, :cond_1

    .line 72
    .line 73
    invoke-direct {p0, v4}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->SetFoucsMove(Landroid/view/View;)V

    .line 74
    .line 75
    .line 76
    invoke-direct {p0, v3}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->SetFoucsMove(Landroid/view/View;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-ge p1, v5, :cond_5

    .line 86
    .line 87
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mDownloadDBInfo:Ljava/util/HashMap;

    .line 88
    .line 89
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 90
    .line 91
    invoke-interface {v6, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    check-cast v5, Lh5/b;

    .line 100
    .line 101
    if-eqz v5, :cond_2

    .line 102
    .line 103
    iget v6, v5, Lh5/b;->d:I

    .line 104
    .line 105
    invoke-virtual {v2, v6}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 106
    .line 107
    .line 108
    iget v6, v5, Lh5/b;->c:I

    .line 109
    .line 110
    invoke-virtual {v2, v6}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 111
    .line 112
    .line 113
    const/4 v6, 0x0

    .line 114
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 115
    .line 116
    .line 117
    const/16 v2, 0x8

    .line 118
    .line 119
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5}, Lh5/b;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, v5, Lh5/b;->a:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 132
    .line 133
    .line 134
    :cond_2
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->map:Ljava/util/HashMap;

    .line 135
    .line 136
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 137
    .line 138
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {p3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p3

    .line 146
    check-cast p3, Lh5/g;

    .line 147
    .line 148
    if-eqz p3, :cond_4

    .line 149
    .line 150
    iget-object p3, p3, Lh5/g;->f:Lh5/e;

    .line 151
    .line 152
    if-eqz p3, :cond_3

    .line 153
    .line 154
    iget-boolean p3, p3, Lh5/e;->e:Z

    .line 155
    .line 156
    if-nez p3, :cond_3

    .line 157
    .line 158
    const p3, 0x7f0804a8

    .line 159
    .line 160
    .line 161
    invoke-virtual {v4, p3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 162
    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_3
    const p3, 0x7f0804a6

    .line 166
    .line 167
    .line 168
    invoke-virtual {v4, p3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 169
    .line 170
    .line 171
    :cond_4
    :goto_0
    new-instance p3, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$CancleDownloadListener;

    .line 172
    .line 173
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 174
    .line 175
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    check-cast v0, Ljava/lang/String;

    .line 180
    .line 181
    invoke-direct {p3, p0, v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$CancleDownloadListener;-><init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v3, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 185
    .line 186
    .line 187
    new-instance p3, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;

    .line 188
    .line 189
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mItems:Ljava/util/List;

    .line 190
    .line 191
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    check-cast p1, Ljava/lang/String;

    .line 196
    .line 197
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;-><init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v4, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 201
    .line 202
    .line 203
    :cond_5
    return-object p2
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public stopRefresh()V
    .locals 0

    return-void
.end method

.method public suspendAllDownloading()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->handler_clean_stop:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method
