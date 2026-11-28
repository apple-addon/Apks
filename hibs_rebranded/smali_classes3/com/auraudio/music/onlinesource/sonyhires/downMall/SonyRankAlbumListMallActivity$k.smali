.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->a:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->b(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->a:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->a:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const p3, 0x7f0d0287

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;

    .line 22
    .line 23
    invoke-direct {p3, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f0a04b4

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;->c:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v0, 0x7f0a04b5

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;->b:Landroid/widget/TextView;

    .line 47
    .line 48
    const v0, 0x7f0a04b7

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;->a:Landroid/widget/TextView;

    .line 58
    .line 59
    const v0, 0x7f0a06cc

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/ImageView;

    .line 67
    .line 68
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;->d:Landroid/widget/ImageView;

    .line 69
    .line 70
    const v0, 0x7f0a01fb

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/LinearLayout;

    .line 78
    .line 79
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;->e:Landroid/widget/LinearLayout;

    .line 80
    .line 81
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    check-cast p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;

    .line 90
    .line 91
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 92
    .line 93
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->a:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 100
    .line 101
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    iget-object v2, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;->c:Landroid/widget/ImageView;

    .line 106
    .line 107
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;->b:Landroid/widget/TextView;

    .line 111
    .line 112
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->a:Ljava/util/List;

    .line 113
    .line 114
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 119
    .line 120
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;->a:Landroid/widget/TextView;

    .line 128
    .line 129
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->a:Ljava/util/List;

    .line 130
    .line 131
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 136
    .line 137
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getArtist()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;->e:Landroid/widget/LinearLayout;

    .line 145
    .line 146
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 147
    .line 148
    .line 149
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->a:Ljava/util/List;

    .line 150
    .line 151
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getLabelList()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_1

    .line 166
    .line 167
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 168
    .line 169
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    if-eqz p1, :cond_1

    .line 174
    .line 175
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-lez v0, :cond_1

    .line 180
    .line 181
    const/4 v0, 0x0

    .line 182
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    if-ge v0, v1, :cond_1

    .line 187
    .line 188
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 189
    .line 190
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 195
    .line 196
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;->getUrl()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-static {v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;Ljava/lang/String;)Landroid/widget/ImageView;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    iget-object v2, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$k$a;->e:Landroid/widget/LinearLayout;

    .line 205
    .line 206
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 207
    .line 208
    .line 209
    add-int/lit8 v0, v0, 0x1

    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_1
    return-object p2
.end method
