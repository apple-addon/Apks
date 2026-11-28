.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->T3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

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
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 8
    .line 9
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 16
    .line 17
    new-instance p3, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {p2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/util/List;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 26
    .line 27
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 35
    .line 36
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    new-instance p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 43
    .line 44
    const-string v1, ""

    .line 45
    .line 46
    const-string v2, "\u5168\u90e8"

    .line 47
    .line 48
    invoke-direct {p3, v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    const/4 p2, 0x0

    .line 55
    :goto_0
    invoke-virtual {p1}, Lcom/alibaba/fastjson/JSONArray;->size()I

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    if-ge p2, p3, :cond_1

    .line 60
    .line 61
    invoke-virtual {p1, p2}, Lcom/alibaba/fastjson/JSONArray;->getJSONObject(I)Lcom/alibaba/fastjson/JSONObject;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;

    .line 66
    .line 67
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 68
    .line 69
    const-string v2, "id"

    .line 70
    .line 71
    invoke-virtual {p3, v2}, Lcom/alibaba/fastjson/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const-string v3, "name"

    .line 76
    .line 77
    invoke-virtual {p3, v3}, Lcom/alibaba/fastjson/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    invoke-direct {v0, v1, v2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 85
    .line 86
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    add-int/lit8 p2, p2, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 97
    .line 98
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->P3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 103
    .line 104
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->c(Ljava/util/List;)V

    .line 109
    .line 110
    .line 111
    return-void
.end method
