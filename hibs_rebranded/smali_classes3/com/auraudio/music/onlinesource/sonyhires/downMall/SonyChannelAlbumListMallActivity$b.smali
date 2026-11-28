.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->N3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 2
    .line 3
    invoke-static {p3, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 7
    .line 8
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->K3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p1, Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p3, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->K3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Ljava/util/Map;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-eqz p2, :cond_0

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Ljava/util/List;

    .line 59
    .line 60
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 61
    .line 62
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    invoke-interface {p3, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->M3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;Ljava/util/List;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 80
    .line 81
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 90
    .line 91
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)I

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    mul-int/lit8 p2, p2, 0x3

    .line 96
    .line 97
    if-ge p1, p2, :cond_1

    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 100
    .line 101
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 110
    .line 111
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    if-ge p1, p2, :cond_1

    .line 120
    .line 121
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 122
    .line 123
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    add-int/lit8 p2, p2, 0x1

    .line 132
    .line 133
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;I)I

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 137
    .line 138
    const/4 p2, 0x0

    .line 139
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;Z)V

    .line 140
    .line 141
    .line 142
    :cond_1
    return-void
.end method
