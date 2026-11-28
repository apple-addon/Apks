.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;,
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;,
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;,
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;,
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;,
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;"
    }
.end annotation


# static fields
.field public static final n:Ljava/util/logging/Logger;


# instance fields
.field public a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public c:Landroid/app/Activity;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public i:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;",
            ">;"
        }
    .end annotation
.end field

.field public k:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;

.field public l:Ljava/text/SimpleDateFormat;

.field public m:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->n:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->d:Ljava/util/List;

    .line 10
    .line 11
    const-string v0, "not_download"

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->e:Ljava/lang/String;

    .line 14
    .line 15
    const-string v0, "wait_download"

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->f:Ljava/lang/String;

    .line 18
    .line 19
    const-string v0, "downloading"

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->g:Ljava/lang/String;

    .line 22
    .line 23
    const-string v0, "downloaded"

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->h:Ljava/lang/String;

    .line 26
    .line 27
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->i:Ljava/util/Map;

    .line 33
    .line 34
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->j:Ljava/util/Map;

    .line 40
    .line 41
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 42
    .line 43
    const-string v1, "yyyy-MM-dd"

    .line 44
    .line 45
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->l:Ljava/text/SimpleDateFormat;

    .line 49
    .line 50
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->c:Landroid/app/Activity;

    .line 51
    .line 52
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->j:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->i:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(Ljava/util/List;Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->r(Ljava/util/List;Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic l(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic m(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->m:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic n(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->w(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->c:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic p(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic q(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static r(Ljava/util/List;Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;",
            "Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroid/os/StatFs;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {v1, v0}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/os/StatFs;->getFreeBlocks()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    int-to-long v2, v0

    .line 19
    invoke-virtual {v1}, Landroid/os/StatFs;->getBlockSize()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    int-to-long v0, v0

    .line 24
    mul-long v2, v2, v0

    .line 25
    .line 26
    const-wide/32 v0, 0x100000

    .line 27
    .line 28
    .line 29
    div-long/2addr v2, v0

    .line 30
    const-wide/16 v0, 0x0

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-ge v5, v6, :cond_0

    .line 39
    .line 40
    :try_start_0
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    check-cast v6, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 45
    .line 46
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getSize()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    invoke-static {v6}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 51
    .line 52
    .line 53
    move-result v6
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    float-to-long v6, v6

    .line 55
    add-long/2addr v0, v6

    .line 56
    goto :goto_1

    .line 57
    :catch_0
    move-exception v6

    .line 58
    invoke-virtual {v6}, Ljava/lang/Throwable;->printStackTrace()V

    .line 59
    .line 60
    .line 61
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const-wide/16 v5, 0x2

    .line 65
    .line 66
    mul-long v0, v0, v5

    .line 67
    .line 68
    cmp-long p0, v2, v0

    .line 69
    .line 70
    if-ltz p0, :cond_1

    .line 71
    .line 72
    const/4 p0, 0x1

    .line 73
    invoke-interface {p1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;->a(Z)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_1
    invoke-interface {p1, v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;->a(Z)V

    .line 78
    .line 79
    .line 80
    :goto_2
    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->b:Ljava/util/List;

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

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;ILjava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$E;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 2
    .line 3
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    check-cast p3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 10
    .line 11
    iget-object v0, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->a:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->b:Landroid/widget/TextView;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getSize()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, "M "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getCreateTime()J

    .line 40
    .line 41
    .line 42
    move-result-wide v2

    .line 43
    invoke-virtual {p0, v2, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->t(J)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->d:Landroid/widget/CheckBox;

    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->i:Ljava/util/Map;

    .line 60
    .line 61
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->j:Ljava/util/Map;

    .line 79
    .line 80
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 89
    .line 90
    if-nez v0, :cond_0

    .line 91
    .line 92
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 93
    .line 94
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;I)V

    .line 95
    .line 96
    .line 97
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    sget-object v2, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->LOADING:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getDownloadingTask(Ljava/lang/String;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    const/4 v2, 0x0

    .line 108
    const/4 v3, 0x0

    .line 109
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-ge v3, v4, :cond_2

    .line 114
    .line 115
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    check-cast v4, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 120
    .line 121
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->getSonyAudioInfoBean()Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-eqz v5, :cond_1

    .line 138
    .line 139
    new-instance p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;

    .line 140
    .line 141
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v4, p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->setDownloadListener(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->h(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V

    .line 148
    .line 149
    .line 150
    iget-object p3, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->c:Landroid/widget/RelativeLayout;

    .line 151
    .line 152
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {p3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iget-object p3, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->i:Landroid/widget/RelativeLayout;

    .line 160
    .line 161
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {p3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->k(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;)V

    .line 169
    .line 170
    .line 171
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->j:Ljava/util/Map;

    .line 172
    .line 173
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object p3

    .line 177
    invoke-interface {p1, p3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    const-string p1, "downloading"

    .line 181
    .line 182
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->w(Ljava/lang/String;I)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 187
    .line 188
    goto :goto_0

    .line 189
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    sget-object v3, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->WAITING:Ljava/lang/String;

    .line 194
    .line 195
    invoke-virtual {v1, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getDownloadingTask(Ljava/lang/String;)Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    const/4 v3, 0x0

    .line 200
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 201
    .line 202
    .line 203
    move-result v4

    .line 204
    if-ge v3, v4, :cond_4

    .line 205
    .line 206
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    check-cast v4, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 211
    .line 212
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->getSonyAudioInfoBean()Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_3

    .line 229
    .line 230
    new-instance p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;

    .line 231
    .line 232
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;I)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v4, p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->setDownloadListener(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->h(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V

    .line 239
    .line 240
    .line 241
    iget-object p3, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->c:Landroid/widget/RelativeLayout;

    .line 242
    .line 243
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {p3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    iget-object p3, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->i:Landroid/widget/RelativeLayout;

    .line 251
    .line 252
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    invoke-virtual {p3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->k(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;)V

    .line 260
    .line 261
    .line 262
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->j:Ljava/util/Map;

    .line 263
    .line 264
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 265
    .line 266
    .line 267
    move-result-object p3

    .line 268
    invoke-interface {p1, p3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    const-string p1, "wait_download"

    .line 272
    .line 273
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->w(Ljava/lang/String;I)V

    .line 274
    .line 275
    .line 276
    return-void

    .line 277
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 278
    .line 279
    goto :goto_1

    .line 280
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getCacheDownloadList()Ljava/util/List;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    :goto_2
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    if-ge v2, v3, :cond_8

    .line 293
    .line 294
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 299
    .line 300
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v5

    .line 308
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v4

    .line 312
    if-eqz v4, :cond_7

    .line 313
    .line 314
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getLocalPath()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object p3

    .line 318
    if-eqz p3, :cond_6

    .line 319
    .line 320
    new-instance v3, Ljava/io/File;

    .line 321
    .line 322
    invoke-direct {v3, p3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 326
    .line 327
    .line 328
    move-result p3

    .line 329
    if-nez p3, :cond_5

    .line 330
    .line 331
    goto :goto_3

    .line 332
    :cond_5
    iget-object p3, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->c:Landroid/widget/RelativeLayout;

    .line 333
    .line 334
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-virtual {p3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    iget-object p3, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->i:Landroid/widget/RelativeLayout;

    .line 342
    .line 343
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    invoke-virtual {p3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->k(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;)V

    .line 351
    .line 352
    .line 353
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->j:Ljava/util/Map;

    .line 354
    .line 355
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    .line 358
    move-result-object p3

    .line 359
    invoke-interface {p1, p3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    const-string p1, "downloaded"

    .line 363
    .line 364
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->w(Ljava/lang/String;I)V

    .line 365
    .line 366
    .line 367
    return-void

    .line 368
    :cond_6
    :goto_3
    invoke-interface {v1, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    goto :goto_4

    .line 372
    :cond_7
    add-int/lit8 v2, v2, 0x1

    .line 373
    .line 374
    goto :goto_2

    .line 375
    :cond_8
    :goto_4
    iget-object p3, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->c:Landroid/widget/RelativeLayout;

    .line 376
    .line 377
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 378
    .line 379
    .line 380
    move-result-object v1

    .line 381
    invoke-virtual {p3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    iget-object p3, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->i:Landroid/widget/RelativeLayout;

    .line 385
    .line 386
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    invoke-virtual {p3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->k(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;)V

    .line 394
    .line 395
    .line 396
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->j:Ljava/util/Map;

    .line 397
    .line 398
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 399
    .line 400
    .line 401
    move-result-object p3

    .line 402
    invoke-interface {p1, p3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    const-string p1, "not_download"

    .line 406
    .line 407
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->w(Ljava/lang/String;I)V

    .line 408
    .line 409
    .line 410
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const v0, 0x7f0d0288

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    new-instance p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

    .line 20
    .line 21
    invoke-direct {p2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

    .line 25
    .line 26
    :cond_0
    const p2, 0x7f0a04b0

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

    .line 34
    .line 35
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    const p2, 0x7f0a06cc

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

    .line 46
    .line 47
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    new-instance p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 51
    .line 52
    invoke-direct {p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;-><init>(Landroid/view/View;)V

    .line 53
    .line 54
    .line 55
    return-object p2
.end method

.method public final s(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Z
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getCacheDownloadList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x1

    .line 16
    if-ge v2, v3, :cond_1

    .line 17
    .line 18
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 23
    .line 24
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    return v4

    .line 39
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget-object v2, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->ALL:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getDownloadingTask(Ljava/lang/String;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/4 v2, 0x0

    .line 53
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-ge v2, v3, :cond_3

    .line 58
    .line 59
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 64
    .line 65
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->getSonyAudioInfoBean()Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_2

    .line 82
    .line 83
    return v4

    .line 84
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    return v1
.end method

.method public setOnAudioItemClickListener(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->m:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;

    .line 2
    .line 3
    return-void
.end method

.method public final t(J)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->l:Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    new-instance v1, Ljava/util/Date;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Ljava/util/Date;-><init>(J)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public u(Z)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->b:Ljava/util/List;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->filterCanAddPost(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/lang/Integer;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->i:Ljava/util/Map;

    .line 28
    .line 29
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-interface {v3, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->j:Ljava/util/Map;

    .line 37
    .line 38
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 43
    .line 44
    if-eqz v2, :cond_0

    .line 45
    .line 46
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    iget-object v2, v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->d:Landroid/widget/CheckBox;

    .line 53
    .line 54
    invoke-virtual {v2, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 55
    .line 56
    .line 57
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->d:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 63
    .line 64
    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->d:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 70
    .line 71
    .line 72
    :cond_2
    return-void
.end method

.method public v(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->b:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->b:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->i:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ge v0, v1, :cond_1

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->i:Ljava/util/Map;

    .line 25
    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->b:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->b:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final w(Ljava/lang/String;I)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->c:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public x()V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->d:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ge v2, v3, :cond_1

    .line 19
    .line 20
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->d:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->b:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    check-cast v4, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 39
    .line 40
    invoke-virtual {p0, v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->s(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-nez v5, :cond_0

    .line 45
    .line 46
    invoke-interface {v1, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 59
    .line 60
    .line 61
    new-instance v3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;

    .line 62
    .line 63
    invoke-direct {v3, p0, v1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/util/Map;Ljava/util/List;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v2, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->r(Ljava/util/List;Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method
