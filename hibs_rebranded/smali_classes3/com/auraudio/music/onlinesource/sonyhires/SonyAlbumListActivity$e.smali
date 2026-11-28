.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 2
    .line 3
    invoke-static {p3, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 7
    .line 8
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 13
    .line 14
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    check-cast p1, Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p2, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->e:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Ljava/util/Map;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-eqz p2, :cond_0

    .line 57
    .line 58
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    check-cast p2, Ljava/util/List;

    .line 63
    .line 64
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 65
    .line 66
    iget-object p3, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->e:Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {p3, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 73
    .line 74
    iget-object p2, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->e:Ljava/util/List;

    .line 75
    .line 76
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Ljava/util/List;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 80
    .line 81
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->e:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 88
    .line 89
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    mul-int/lit8 p2, p2, 0x3

    .line 94
    .line 95
    if-ge p1, p2, :cond_1

    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 108
    .line 109
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 120
    .line 121
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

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
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;I)I

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 135
    .line 136
    const/4 p2, 0x0

    .line 137
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Z)V

    .line 138
    .line 139
    .line 140
    :cond_1
    return-void
.end method
