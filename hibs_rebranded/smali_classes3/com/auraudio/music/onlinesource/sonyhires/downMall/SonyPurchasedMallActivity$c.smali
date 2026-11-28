.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onFail: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "getPaidMusics"

    .line 19
    .line 20
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->K3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 2
    .line 3
    invoke-static {p3, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 7
    .line 8
    iget-object p3, p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->q:Ljava/util/Map;

    .line 9
    .line 10
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p1, Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {p3, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 37
    .line 38
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->q:Ljava/util/Map;

    .line 39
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
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 61
    .line 62
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Ljava/util/List;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Ljava/util/List;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 80
    .line 81
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Ljava/util/List;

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
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 90
    .line 91
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)I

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 100
    .line 101
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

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
    add-int/lit8 p1, p1, 0x1

    .line 110
    .line 111
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 112
    .line 113
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    if-ge p1, p2, :cond_1

    .line 122
    .line 123
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 124
    .line 125
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    add-int/lit8 p2, p2, 0x1

    .line 134
    .line 135
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;I)I

    .line 136
    .line 137
    .line 138
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 139
    .line 140
    const/4 p2, 0x0

    .line 141
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Z)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->a:Ljava/lang/String;

    .line 150
    .line 151
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 152
    .line 153
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object p3

    .line 157
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->savePaidMusic(Ljava/lang/String;Ljava/util/List;)V

    .line 158
    .line 159
    .line 160
    :goto_1
    return-void
.end method
