.class Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->saveAd_Info(Landroid/content/Context;Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$currentPictureName:Ljava/lang/String;

.field final synthetic val$newAd_info:Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;

.field final synthetic val$responsejson:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;->val$newAd_info:Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;->val$responsejson:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;->val$currentPictureName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a(LG2/t;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;->lambda$run$1(LG2/t;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LG2/t;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;->lambda$run$0(LG2/t;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$run$0(LG2/t;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$202(Z)Z

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$1100()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->getImageError()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->onError()V

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 42
    .line 43
    const-string v0, "get bitmap error -----"

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private static synthetic lambda$run$1(LG2/t;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$202(Z)Z

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$1100()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->getImageError()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->onError()V

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 42
    .line 43
    const-string v0, "get bitmap error -----"

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public run()V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;->val$newAd_info:Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getImageList()Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    new-instance v1, LH2/k;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;

    .line 26
    .line 27
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;->getUrl()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    new-instance v5, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$1;

    .line 32
    .line 33
    invoke-direct {v5, p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$1;-><init>(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;)V

    .line 34
    .line 35
    .line 36
    sget-object v11, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 37
    .line 38
    new-instance v9, Lcom/auraudio/music/smartplayer/utils/a;

    .line 39
    .line 40
    invoke-direct {v9}, Lcom/auraudio/music/smartplayer/utils/a;-><init>()V

    .line 41
    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    const/4 v7, 0x0

    .line 45
    move-object v3, v1

    .line 46
    move-object v8, v11

    .line 47
    invoke-direct/range {v3 .. v9}, LH2/k;-><init>(Ljava/lang/String;LG2/o$b;IILandroid/graphics/Bitmap$Config;LG2/o$a;)V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getRequestQueue()LG2/n;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3, v1}, LG2/n;->a(LG2/m;)LG2/m;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;->getWideScreenUrl()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_1

    .line 72
    .line 73
    new-instance v0, LH2/k;

    .line 74
    .line 75
    new-instance v8, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$2;

    .line 76
    .line 77
    invoke-direct {v8, p0, v7}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$2;-><init>(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    new-instance v12, Lcom/auraudio/music/smartplayer/utils/b;

    .line 81
    .line 82
    invoke-direct {v12}, Lcom/auraudio/music/smartplayer/utils/b;-><init>()V

    .line 83
    .line 84
    .line 85
    const/4 v9, 0x0

    .line 86
    const/4 v10, 0x0

    .line 87
    move-object v6, v0

    .line 88
    invoke-direct/range {v6 .. v12}, LH2/k;-><init>(Ljava/lang/String;LG2/o$b;IILandroid/graphics/Bitmap$Config;LG2/o$a;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, v0}, LG2/n;->a(LG2/m;)LG2/m;

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 96
    .line 97
    const-string v1, "the number of picture is not one !!!!!!!-----"

    .line 98
    .line 99
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_1
    :goto_0
    return-void
.end method
