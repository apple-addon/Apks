.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->N3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 2
    .line 3
    invoke-static {p3, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 7
    .line 8
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;)Ljava/util/Map;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->e:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;)Ljava/util/Map;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_0

    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    check-cast p2, Ljava/util/List;

    .line 57
    .line 58
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 59
    .line 60
    iget-object p3, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->e:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {p3, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 67
    .line 68
    iget-object p2, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->e:Ljava/util/List;

    .line 69
    .line 70
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->M3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;Ljava/util/List;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 74
    .line 75
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->e:Ljava/util/List;

    .line 76
    .line 77
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 82
    .line 83
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;)I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    mul-int/lit8 p2, p2, 0x3

    .line 88
    .line 89
    if-ge p1, p2, :cond_1

    .line 90
    .line 91
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 92
    .line 93
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 102
    .line 103
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    if-ge p1, p2, :cond_1

    .line 112
    .line 113
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 114
    .line 115
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    add-int/lit8 p2, p2, 0x1

    .line 124
    .line 125
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;I)I

    .line 126
    .line 127
    .line 128
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 129
    .line 130
    const/4 p2, 0x0

    .line 131
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;Z)V

    .line 132
    .line 133
    .line 134
    :cond_1
    return-void
.end method
