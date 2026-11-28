.class public Le6/E$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/E;->W1(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Le6/E;


# direct methods
.method public constructor <init>(Le6/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le6/E$a;->a:Le6/E;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 8
    .line 9
    invoke-static {v2}, Le6/E;->y1(Le6/E;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v3, "TRACKS"

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 22
    .line 23
    const-class v3, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;

    .line 24
    .line 25
    invoke-static {p1, v3}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 30
    .line 31
    invoke-static {v2, p1}, Le6/E;->B1(Le6/E;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 36
    .line 37
    invoke-static {v2}, Le6/E;->y1(Le6/E;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v3, "ALBUMS"

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 50
    .line 51
    const-class v3, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean;

    .line 52
    .line 53
    invoke-static {p1, v3}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 58
    .line 59
    invoke-static {v2, p1}, Le6/E;->B1(Le6/E;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 64
    .line 65
    invoke-static {v2}, Le6/E;->y1(Le6/E;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const-string v3, "ARTISTS"

    .line 70
    .line 71
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_2

    .line 76
    .line 77
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 78
    .line 79
    const-class v3, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean;

    .line 80
    .line 81
    invoke-static {p1, v3}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 86
    .line 87
    invoke-static {v2, p1}, Le6/E;->B1(Le6/E;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 92
    .line 93
    invoke-static {v2}, Le6/E;->y1(Le6/E;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    const-string v3, "PLAYLISTS"

    .line 98
    .line 99
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_3

    .line 104
    .line 105
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 106
    .line 107
    const-class v3, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;

    .line 108
    .line 109
    invoke-static {p1, v3}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 114
    .line 115
    invoke-static {v2, p1}, Le6/E;->B1(Le6/E;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 116
    .line 117
    .line 118
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 119
    :goto_1
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 120
    .line 121
    invoke-static {v2}, Le6/E;->z1(Le6/E;)Lcom/auraudio/music/online/onlinesource/b;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-interface {v2}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-ge p1, v2, :cond_4

    .line 130
    .line 131
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 132
    .line 133
    invoke-static {v2}, Le6/E;->z1(Le6/E;)Lcom/auraudio/music/online/onlinesource/b;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-interface {v2, p1}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    iget-object v3, p0, Le6/E$a;->a:Le6/E;

    .line 142
    .line 143
    invoke-static {v3}, Le6/E;->M1(Le6/E;)Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    add-int/2addr p1, v0

    .line 151
    goto :goto_1

    .line 152
    :cond_4
    iget-object p1, p0, Le6/E$a;->a:Le6/E;

    .line 153
    .line 154
    invoke-static {p1}, Le6/E;->N1(Le6/E;)Lf6/g;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 159
    .line 160
    invoke-static {v2}, Le6/E;->M1(Le6/E;)Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-virtual {p1, v2}, Lf6/g;->setData(Ljava/util/List;)V

    .line 165
    .line 166
    .line 167
    iget-object p1, p0, Le6/E$a;->a:Le6/E;

    .line 168
    .line 169
    const/4 v2, 0x0

    .line 170
    invoke-static {p1, v2}, Le6/E;->O1(Le6/E;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 171
    .line 172
    .line 173
    iget-object p1, p0, Le6/E$a;->a:Le6/E;

    .line 174
    .line 175
    invoke-static {p1, v1}, Le6/E;->Q1(Le6/E;Z)Z

    .line 176
    .line 177
    .line 178
    iget-object p1, p0, Le6/E$a;->a:Le6/E;

    .line 179
    .line 180
    invoke-static {p1}, Le6/E;->S1(Le6/E;)Landroid/widget/ProgressBar;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    const/16 v2, 0x8

    .line 185
    .line 186
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 187
    .line 188
    .line 189
    iget-object p1, p0, Le6/E$a;->a:Le6/E;

    .line 190
    .line 191
    invoke-static {p1}, Le6/E;->T1(Le6/E;)Landroid/widget/TextView;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    iget-object v2, p0, Le6/E$a;->a:Le6/E;

    .line 196
    .line 197
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    iget-object v3, p0, Le6/E$a;->a:Le6/E;

    .line 202
    .line 203
    invoke-static {v3}, Le6/E;->z1(Le6/E;)Lcom/auraudio/music/online/onlinesource/b;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    invoke-interface {v3}, Lcom/auraudio/music/online/onlinesource/b;->getTotalNumberOfItems()I

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    new-array v0, v0, [Ljava/lang/Object;

    .line 216
    .line 217
    aput-object v3, v0, v1

    .line 218
    .line 219
    const v1, 0x7f13055b

    .line 220
    .line 221
    .line 222
    invoke-virtual {v2, v1, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 227
    .line 228
    .line 229
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    iget-object p1, p0, Le6/E$a;->a:Le6/E;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Le6/E;->Q1(Le6/E;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Le6/E$a;->a:Le6/E;

    .line 8
    .line 9
    invoke-static {p1}, Le6/E;->S1(Le6/E;)Landroid/widget/ProgressBar;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Le6/E$a;->a:Le6/E;

    .line 19
    .line 20
    invoke-static {p1}, Le6/E;->T1(Le6/E;)Landroid/widget/TextView;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object v1, p0, Le6/E$a;->a:Le6/E;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const/4 v3, 0x1

    .line 35
    new-array v3, v3, [Ljava/lang/Object;

    .line 36
    .line 37
    aput-object v2, v3, v0

    .line 38
    .line 39
    const v0, 0x7f1306d3

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v0, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le6/E$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
