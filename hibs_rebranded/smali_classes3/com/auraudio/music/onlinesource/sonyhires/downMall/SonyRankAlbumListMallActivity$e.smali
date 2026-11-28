.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->S3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->P3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoad()V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/alibaba/fastjson/JSON;->parseArray(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 8
    .line 9
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 16
    .line 17
    new-instance p3, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {p2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;Ljava/util/List;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 26
    .line 27
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    :goto_0
    invoke-virtual {p1}, Lcom/alibaba/fastjson/JSONArray;->size()I

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    if-ge p2, p3, :cond_1

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Lcom/alibaba/fastjson/JSONArray;->getJSONObject(I)Lcom/alibaba/fastjson/JSONObject;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$h;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 48
    .line 49
    const-string v2, "id"

    .line 50
    .line 51
    invoke-virtual {p3, v2}, Lcom/alibaba/fastjson/JSONObject;->getInteger(Ljava/lang/String;)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    const-string v3, "name"

    .line 60
    .line 61
    invoke-virtual {p3, v3}, Lcom/alibaba/fastjson/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    invoke-direct {v0, v1, v2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$h;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;ILjava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 69
    .line 70
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    add-int/lit8 p2, p2, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 81
    .line 82
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->M3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$j;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 87
    .line 88
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$j;->c(Ljava/util/List;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method
