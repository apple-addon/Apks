.class public Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;
.super Lcom/auraudio/music/dingfang/bills/CommodityItemBase;
.source "SourceFile"


# instance fields
.field private album_artist:Landroid/widget/TextView;

.field private album_cover:Landroid/widget/ImageView;

.field private album_name:Landroid/widget/TextView;

.field private count:Landroid/widget/TextView;

.field private mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

.field private mContext:Landroid/content/Context;

.field private options:LS7/c;

.field private progBarDialog:LP6/s1;

.field private song_commodity_item:Landroid/view/View;

.field private song_count:Landroid/widget/TextView;

.field private unit_price:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/bills/CommodityItemBase;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LS7/c$b;

    .line 5
    .line 6
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 7
    .line 8
    .line 9
    const v1, 0x7f08048f

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, LS7/c$b;->U(I)LS7/c$b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v0, v2}, LS7/c$b;->y(Z)LS7/c$b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, v2}, LS7/c$b;->K(Z)LS7/c$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, v2}, LS7/c$b;->B(Z)LS7/c$b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v2, 0x2

    .line 34
    invoke-virtual {v0, v2}, LS7/c$b;->L(I)LS7/c$b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sget-object v2, LT7/d;->e:LT7/d;

    .line 39
    .line 40
    invoke-virtual {v0, v2}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 45
    .line 46
    invoke-virtual {v0, v2}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v2, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 51
    .line 52
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2}, LS7/c$b;->H(Ljava/lang/Object;)LS7/c$b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v1, LW7/e;

    .line 60
    .line 61
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Landroid/os/Handler;

    .line 69
    .line 70
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->options:LS7/c;

    .line 82
    .line 83
    iput-object p2, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 84
    .line 85
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mContext:Landroid/content/Context;

    .line 86
    .line 87
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->initLayout()V

    .line 88
    .line 89
    .line 90
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->getMusicInfo()V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->album_artist:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_count:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->album_cover:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LS7/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->options:LS7/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->setdefView()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->progBarDialog:LP6/s1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->album_name:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method private getMusicInfo()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getCid()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getWid()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "a2b3c4d5e6f7g8"

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const v2, 0x7f140154

    .line 20
    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const-string v1, ";"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    array-length v1, v0

    .line 31
    if-lez v1, :cond_3

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    aget-object v0, v0, v1

    .line 35
    .line 36
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_3

    .line 41
    .line 42
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    iget-object v3, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->progBarDialog:LP6/s1;

    .line 47
    .line 48
    if-nez v3, :cond_0

    .line 49
    .line 50
    new-instance v3, LP6/s1;

    .line 51
    .line 52
    iget-object v4, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mContext:Landroid/content/Context;

    .line 53
    .line 54
    invoke-direct {v3, v4, v2}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 55
    .line 56
    .line 57
    iput-object v3, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->progBarDialog:LP6/s1;

    .line 58
    .line 59
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->progBarDialog:LP6/s1;

    .line 60
    .line 61
    invoke-virtual {v2}, Landroid/app/Dialog;->show()V

    .line 62
    .line 63
    .line 64
    iget-object v2, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mContext:Landroid/content/Context;

    .line 65
    .line 66
    invoke-static {v2}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    new-instance v3, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;

    .line 71
    .line 72
    invoke-direct {v3, p0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;-><init>(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, v0, v1, v3}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->searchAlubm(JLcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 76
    .line 77
    .line 78
    iget-object v2, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_commodity_item:Landroid/view/View;

    .line 79
    .line 80
    new-instance v3, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$2;

    .line 81
    .line 82
    invoke-direct {v3, p0, v0, v1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$2;-><init>(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;J)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getWid()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const-string v1, "a3b4c5d6e7f8g9"

    .line 96
    .line 97
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_3

    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getCid()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-nez v1, :cond_3

    .line 114
    .line 115
    iget-object v1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->progBarDialog:LP6/s1;

    .line 116
    .line 117
    if-nez v1, :cond_2

    .line 118
    .line 119
    new-instance v1, LP6/s1;

    .line 120
    .line 121
    iget-object v3, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mContext:Landroid/content/Context;

    .line 122
    .line 123
    invoke-direct {v1, v3, v2}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 124
    .line 125
    .line 126
    iput-object v1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->progBarDialog:LP6/s1;

    .line 127
    .line 128
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    new-instance v2, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;

    .line 133
    .line 134
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;-><init>(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)V

    .line 135
    .line 136
    .line 137
    const-string v3, "album"

    .line 138
    .line 139
    invoke-virtual {v1, v3, v0, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;)V

    .line 140
    .line 141
    .line 142
    :cond_3
    :goto_0
    return-void
.end method

.method private initLayout()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f0d0109

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_commodity_item:Landroid/view/View;

    .line 12
    .line 13
    const v1, 0x7f0a008f

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/widget/TextView;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->album_name:Landroid/widget/TextView;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_commodity_item:Landroid/view/View;

    .line 25
    .line 26
    const v1, 0x7f0a0080

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/TextView;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->album_artist:Landroid/widget/TextView;

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_commodity_item:Landroid/view/View;

    .line 38
    .line 39
    const v1, 0x7f0a07e1

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Landroid/widget/TextView;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_count:Landroid/widget/TextView;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_commodity_item:Landroid/view/View;

    .line 51
    .line 52
    const v1, 0x7f0a099c

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Landroid/widget/TextView;

    .line 60
    .line 61
    iput-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->unit_price:Landroid/widget/TextView;

    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_commodity_item:Landroid/view/View;

    .line 64
    .line 65
    const v1, 0x7f0a0210

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Landroid/widget/TextView;

    .line 73
    .line 74
    iput-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->count:Landroid/widget/TextView;

    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_commodity_item:Landroid/view/View;

    .line 77
    .line 78
    const v1, 0x7f0a0084

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Landroid/widget/ImageView;

    .line 86
    .line 87
    iput-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->album_cover:Landroid/widget/ImageView;

    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->album_name:Landroid/widget/TextView;

    .line 90
    .line 91
    iget-object v1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 92
    .line 93
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 101
    .line 102
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getMoney()D

    .line 103
    .line 104
    .line 105
    move-result-wide v0

    .line 106
    const-wide/16 v2, 0x0

    .line 107
    .line 108
    cmpl-double v4, v0, v2

    .line 109
    .line 110
    if-nez v4, :cond_0

    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->unit_price:Landroid/widget/TextView;

    .line 113
    .line 114
    const/16 v1, 0x8

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->unit_price:Landroid/widget/TextView;

    .line 121
    .line 122
    new-instance v1, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    iget-object v2, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mContext:Landroid/content/Context;

    .line 128
    .line 129
    const v3, 0x7f130735

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v2, ":\uffe5"

    .line 140
    .line 141
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    iget-object v2, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 145
    .line 146
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getMoney()D

    .line 147
    .line 148
    .line 149
    move-result-wide v2

    .line 150
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->unit_price:Landroid/widget/TextView;

    .line 161
    .line 162
    const/4 v1, 0x0

    .line 163
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 164
    .line 165
    .line 166
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->count:Landroid/widget/TextView;

    .line 167
    .line 168
    new-instance v1, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    iget-object v2, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mContext:Landroid/content/Context;

    .line 174
    .line 175
    const v3, 0x7f13018c

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    const-string v2, ":"

    .line 186
    .line 187
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    iget-object v2, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 191
    .line 192
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getNumber()I

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 204
    .line 205
    .line 206
    return-void
.end method

.method private setdefView()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->album_artist:Landroid/widget/TextView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f130737

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_count:Landroid/widget/TextView;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public getView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->song_commodity_item:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method
