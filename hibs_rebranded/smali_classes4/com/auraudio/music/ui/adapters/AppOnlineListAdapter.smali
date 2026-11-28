.class public Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;,
        Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;,
        Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AppInstalledListAdapter"


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mContext:Landroid/content/Context;

.field private mData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/AppOnlineInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mInflater:Landroid/view/LayoutInflater;

.field private final mListener:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;

.field private model:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/app/Activity;)V
    .locals 1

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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mData:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->model:I

    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mActivity:Landroid/app/Activity;

    .line 17
    .line 18
    const-string p2, "layout_inflater"

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/view/LayoutInflater;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 27
    .line 28
    new-instance p1, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;

    .line 29
    .line 30
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;-><init>(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mListener:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;

    .line 34
    .line 35
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;Ljava/io/File;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->installApk(Ljava/io/File;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getPositionForPackage(Ljava/lang/String;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mData:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mData:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/auraudio/music/tools/AppOnlineInfo;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/auraudio/music/tools/AppOnlineInfo;->getPackage_name()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    return v0

    .line 29
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p1, -0x1

    .line 33
    return p1
.end method

.method private installApk(Ljava/io/File;Ljava/lang/String;)V
    .locals 5

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.intent.action.VIEW"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->getPositionForPackage(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v3, 0x18

    .line 15
    .line 16
    const-string v4, "application/vnd.android.package-archive"

    .line 17
    .line 18
    if-lt v2, v3, :cond_0

    .line 19
    .line 20
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    const-string v3, "com.auraudio.music.fileProvider"

    .line 23
    .line 24
    invoke-static {v2, v3, p1}, Landroidx/core/content/FileProvider;->h(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;)Landroid/net/Uri;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v2, 0x1

    .line 29
    invoke-virtual {v0, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p1, v4}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/high16 v2, 0x10000000

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    invoke-static {p1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v0, p1, v4}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mActivity:Landroid/app/Activity;

    .line 49
    .line 50
    add-int/lit8 v1, v1, 0x66

    .line 51
    .line 52
    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 53
    .line 54
    .line 55
    const-string p1, "com.aspiro.tidal"

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_1

    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mContext:Landroid/content/Context;

    .line 64
    .line 65
    const/16 p2, 0x118

    .line 66
    .line 67
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/Util;->setDensity(Landroid/content/Context;I)V

    .line 68
    .line 69
    .line 70
    :cond_1
    return-void
.end method


# virtual methods
.method public downloadAppPosition(Landroid/view/View;I)V
    .locals 2

    .line 1
    const v0, 0x7f0a041c

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    const v1, 0x7f0a0011

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroid/widget/ProgressBar;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mListener:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;

    .line 22
    .line 23
    invoke-static {v1, p1, v0, p2}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->access$000(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;Landroid/widget/ProgressBar;Landroid/widget/TextView;I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public getAppSavePath(Lcom/auraudio/music/tools/AppOnlineInfo;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    const-string v2, "appDownload"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "/"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppOnlineInfo;->getApp_label()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppOnlineInfo;->getVersion()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p1, ".apk"

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mData:Ljava/util/List;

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

.method public getData()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/AppOnlineInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mData:Ljava/util/List;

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

.method public getMd5String(Ljava/io/InputStream;)Ljava/lang/String;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    :try_start_0
    const-string v1, "MD5"

    .line 5
    .line 6
    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/16 v2, 0x800

    .line 11
    .line 12
    new-array v3, v2, [B

    .line 13
    .line 14
    :goto_0
    const/4 v4, 0x0

    .line 15
    invoke-virtual {p1, v3, v4, v2}, Ljava/io/InputStream;->read([BII)I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    const/4 v6, -0x1

    .line 20
    if-eq v5, v6, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1, v3, v4, v5}, Ljava/security/MessageDigest;->update([BII)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto :goto_2

    .line 28
    :cond_0
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    array-length v3, v1

    .line 38
    :goto_1
    if-ge v4, v3, :cond_2

    .line 39
    .line 40
    aget-byte v5, v1, v4

    .line 41
    .line 42
    and-int/lit16 v5, v5, 0xff

    .line 43
    .line 44
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    const/4 v7, 0x1

    .line 53
    if-ne v6, v7, :cond_1

    .line 54
    .line 55
    new-instance v6, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v7, "0"

    .line 61
    .line 62
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    :cond_1
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    add-int/lit8 v4, v4, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    .line 84
    .line 85
    move-object v0, v1

    .line 86
    goto :goto_3

    .line 87
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    :goto_3
    return-object v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 4
    .line 5
    const v0, 0x7f0d007f

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p2, v0, p3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    new-instance p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;

    .line 14
    .line 15
    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a00ab

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->appName:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a00a6

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/ImageView;

    .line 37
    .line 38
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->Icon:Landroid/widget/ImageView;

    .line 39
    .line 40
    const v0, 0x7f0a041c

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/TextView;

    .line 48
    .line 49
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->installed:Landroid/widget/TextView;

    .line 50
    .line 51
    const v0, 0x7f0a0011

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Landroid/widget/ProgressBar;

    .line 59
    .line 60
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->mProgres:Landroid/widget/ProgressBar;

    .line 61
    .line 62
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->installed:Landroid/widget/TextView;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mListener:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-object v1, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->installed:Landroid/widget/TextView;

    .line 74
    .line 75
    const v2, 0x7f08048c

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 79
    .line 80
    .line 81
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iget-object v1, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->mProgres:Landroid/widget/ProgressBar;

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->k0(Landroid/widget/ProgressBar;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    check-cast p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;

    .line 99
    .line 100
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mData:Ljava/util/List;

    .line 101
    .line 102
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Lcom/auraudio/music/tools/AppOnlineInfo;

    .line 107
    .line 108
    iget-object v1, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->installed:Landroid/widget/TextView;

    .line 109
    .line 110
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    const v2, 0x7f0a00a7

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v2, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->installed:Landroid/widget/TextView;

    .line 121
    .line 122
    const v1, 0x7f0a00a8

    .line 123
    .line 124
    .line 125
    iget-object v2, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->mProgres:Landroid/widget/ProgressBar;

    .line 126
    .line 127
    invoke-virtual {p1, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mContext:Landroid/content/Context;

    .line 131
    .line 132
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AppOnlineInfo;->getIconUrl()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {p1, v1}, LI2/q;->r(Landroid/net/Uri;)LI2/g;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    iget-object v1, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->Icon:Landroid/widget/ImageView;

    .line 149
    .line 150
    invoke-virtual {p1, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 151
    .line 152
    .line 153
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->appName:Landroid/widget/TextView;

    .line 154
    .line 155
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AppOnlineInfo;->getApp_label()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 160
    .line 161
    .line 162
    new-instance p1, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 165
    .line 166
    .line 167
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mContext:Landroid/content/Context;

    .line 168
    .line 169
    const-string v2, "appDownload"

    .line 170
    .line 171
    invoke-virtual {v1, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    const-string v1, "/"

    .line 183
    .line 184
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AppOnlineInfo;->getApp_label()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AppOnlineInfo;->getVersion()I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    const-string v1, ".apk"

    .line 202
    .line 203
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    new-instance v1, Ljava/io/File;

    .line 211
    .line 212
    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AppOnlineInfo;->getPackage_name()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-virtual {p1, v2}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->isContainsReq(Ljava/lang/String;)Z

    .line 224
    .line 225
    .line 226
    move-result p1

    .line 227
    if-eqz p1, :cond_1

    .line 228
    .line 229
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->installed:Landroid/widget/TextView;

    .line 230
    .line 231
    const p3, 0x7f1300ec

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(I)V

    .line 235
    .line 236
    .line 237
    goto :goto_1

    .line 238
    :cond_1
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    if-eqz p1, :cond_2

    .line 243
    .line 244
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->installed:Landroid/widget/TextView;

    .line 245
    .line 246
    const p3, 0x7f13033a

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(I)V

    .line 250
    .line 251
    .line 252
    goto :goto_1

    .line 253
    :cond_2
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AppOnlineInfo;->isUpgradge()Z

    .line 254
    .line 255
    .line 256
    move-result p1

    .line 257
    if-eqz p1, :cond_3

    .line 258
    .line 259
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->installed:Landroid/widget/TextView;

    .line 260
    .line 261
    const p3, 0x7f130165

    .line 262
    .line 263
    .line 264
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(I)V

    .line 265
    .line 266
    .line 267
    goto :goto_1

    .line 268
    :cond_3
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$ViewHolder;->installed:Landroid/widget/TextView;

    .line 269
    .line 270
    const p3, 0x7f13020c

    .line 271
    .line 272
    .line 273
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(I)V

    .line 274
    .line 275
    .line 276
    :goto_1
    return-object p2
.end method

.method public setData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/AppOnlineInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->mData:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->model:I

    .line 2
    .line 3
    return-void
.end method
