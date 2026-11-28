.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a05f1

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 13
    .line 14
    .line 15
    goto/16 :goto_1

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const v1, 0x7f0a05ff

    .line 22
    .line 23
    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    new-instance p1, Landroid/content/Intent;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 29
    .line 30
    const-class v1, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 31
    .line 32
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_1

    .line 46
    .line 47
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    const v1, 0x7f0a05fa

    .line 52
    .line 53
    .line 54
    if-ne v0, v1, :cond_4

    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getTrackList()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 77
    .line 78
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getTrackList()Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_3

    .line 91
    .line 92
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 93
    .line 94
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-eqz p1, :cond_3

    .line 99
    .line 100
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 101
    .line 102
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-nez p1, :cond_2

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 114
    .line 115
    const/4 v0, 0x0

    .line 116
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;I)V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 120
    .line 121
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 130
    .line 131
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h$a;

    .line 142
    .line 143
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->J(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_3
    :goto_0
    return-void

    .line 151
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    const v1, 0x7f0a07ff

    .line 156
    .line 157
    .line 158
    if-ne v0, v1, :cond_5

    .line 159
    .line 160
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 161
    .line 162
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/d;->M(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V

    .line 167
    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_5
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    const v0, 0x7f0a0600

    .line 175
    .line 176
    .line 177
    if-ne p1, v0, :cond_7

    .line 178
    .line 179
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 180
    .line 181
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    if-nez p1, :cond_6

    .line 186
    .line 187
    return-void

    .line 188
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 193
    .line 194
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getId()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    new-instance v5, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h$b;

    .line 203
    .line 204
    invoke-direct {v5, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;)V

    .line 205
    .line 206
    .line 207
    const-string v2, "album"

    .line 208
    .line 209
    const/4 v3, 0x1

    .line 210
    const-string v4, "SONY"

    .line 211
    .line 212
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getSonyShareInfo(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 213
    .line 214
    .line 215
    :cond_7
    :goto_1
    return-void
.end method
