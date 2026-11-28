.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 2
    .line 3
    invoke-static {p3, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 7
    .line 8
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaListBean;

    .line 21
    .line 22
    invoke-interface {p3, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Ljava/util/Map;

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
    move-result p3

    .line 52
    if-eqz p3, :cond_0

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    check-cast p3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaListBean;

    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaListBean;->getAreaResourceList()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-interface {v0, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 75
    .line 76
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    invoke-static {p1, p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->K3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;Ljava/util/List;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 84
    .line 85
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 94
    .line 95
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)I

    .line 96
    .line 97
    .line 98
    move-result p3

    .line 99
    mul-int/lit8 p3, p3, 0x3

    .line 100
    .line 101
    if-ge p1, p3, :cond_1

    .line 102
    .line 103
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 108
    .line 109
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    if-ge p1, p2, :cond_1

    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 120
    .line 121
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    add-int/lit8 p2, p2, 0x1

    .line 130
    .line 131
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;I)I

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 135
    .line 136
    const/4 p2, 0x0

    .line 137
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;Z)V

    .line 138
    .line 139
    .line 140
    :cond_1
    return-void
.end method
