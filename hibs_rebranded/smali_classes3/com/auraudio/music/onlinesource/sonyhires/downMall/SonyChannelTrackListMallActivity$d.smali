.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public c:I

.field public d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

.field public final synthetic e:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, -0x1

    .line 14
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->b:I

    .line 15
    .line 16
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->c:I

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->c(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->b:I

    .line 18
    .line 19
    return-void
.end method

.method public final c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->a:Ljava/util/List;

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

.method public d(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->c:I

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->a:Ljava/util/List;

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
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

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
    const p3, 0x7f0d02a2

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
    new-instance p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;

    .line 22
    .line 23
    invoke-direct {p3, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;)V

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
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->c:Landroid/widget/ImageView;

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
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->b:Landroid/widget/TextView;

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
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->a:Landroid/widget/TextView;

    .line 58
    .line 59
    const v0, 0x7f0a04bd

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/TextView;

    .line 67
    .line 68
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->d:Landroid/widget/TextView;

    .line 69
    .line 70
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->b:Landroid/widget/TextView;

    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/widget/TextView;->setSingleLine()V

    .line 73
    .line 74
    .line 75
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->a:Landroid/widget/TextView;

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->a:Landroid/widget/TextView;

    .line 82
    .line 83
    const/4 v1, 0x2

    .line 84
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    check-cast p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;

    .line 96
    .line 97
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 98
    .line 99
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->a:Ljava/util/List;

    .line 100
    .line 101
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 106
    .line 107
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iget-object v2, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->c:Landroid/widget/ImageView;

    .line 112
    .line 113
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->b:Landroid/widget/TextView;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->a:Ljava/util/List;

    .line 119
    .line 120
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 125
    .line 126
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->a:Landroid/widget/TextView;

    .line 134
    .line 135
    new-instance v1, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    const-string v2, "\u6240\u5c5e\u4e13\u8f91\uff1a"

    .line 141
    .line 142
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->a:Ljava/util/List;

    .line 146
    .line 147
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 152
    .line 153
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAlbum()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 165
    .line 166
    .line 167
    iget-object p3, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d$a;->d:Landroid/widget/TextView;

    .line 168
    .line 169
    new-instance v0, Ljava/lang/StringBuilder;

    .line 170
    .line 171
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 172
    .line 173
    .line 174
    const-string v1, "\u00a5"

    .line 175
    .line 176
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$d;->a:Ljava/util/List;

    .line 180
    .line 181
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 186
    .line 187
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getPrice()F

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 199
    .line 200
    .line 201
    return-object p2
.end method
