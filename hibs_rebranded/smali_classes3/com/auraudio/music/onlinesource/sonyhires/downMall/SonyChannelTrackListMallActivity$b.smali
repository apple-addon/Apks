.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 7
    .line 8
    const v0, 0x7f130158

    .line 9
    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 2
    .line 3
    invoke-static {p3, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 7
    .line 8
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 13
    .line 14
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Ljava/util/Map;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_0

    .line 59
    .line 60
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Ljava/util/List;

    .line 65
    .line 66
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 67
    .line 68
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    invoke-interface {p3, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 77
    .line 78
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;Ljava/util/List;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 86
    .line 87
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 96
    .line 97
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)I

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    mul-int/lit8 p2, p2, 0x3

    .line 102
    .line 103
    if-ge p1, p2, :cond_1

    .line 104
    .line 105
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 116
    .line 117
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    if-ge p1, p2, :cond_1

    .line 126
    .line 127
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 128
    .line 129
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    add-int/lit8 p2, p2, 0x1

    .line 138
    .line 139
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;I)I

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 143
    .line 144
    const/4 p2, 0x0

    .line 145
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;Z)V

    .line 146
    .line 147
    .line 148
    :cond_1
    return-void
.end method
