.class public Le6/e$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/e;->V1(Z)V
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
.field public final synthetic a:Z

.field public final synthetic b:Le6/e;


# direct methods
.method public constructor <init>(Le6/e;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Le6/e$b;->b:Le6/e;

    .line 2
    .line 3
    iput-boolean p2, p0, Le6/e$b;->a:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 3

    .line 1
    iget-object v0, p0, Le6/e$b;->b:Le6/e;

    .line 2
    .line 3
    invoke-static {v0}, Le6/e;->Q1(Le6/e;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "tracks"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Le6/e$b;->b:Le6/e;

    .line 16
    .line 17
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;

    .line 22
    .line 23
    invoke-static {p1, v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 28
    .line 29
    invoke-static {v0, p1}, Le6/e;->z1(Le6/e;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, p0, Le6/e$b;->b:Le6/e;

    .line 34
    .line 35
    invoke-static {v0}, Le6/e;->Q1(Le6/e;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "albums"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    iget-object v0, p0, Le6/e$b;->b:Le6/e;

    .line 48
    .line 49
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean;

    .line 54
    .line 55
    invoke-static {p1, v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 60
    .line 61
    invoke-static {v0, p1}, Le6/e;->z1(Le6/e;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object v0, p0, Le6/e$b;->b:Le6/e;

    .line 66
    .line 67
    invoke-static {v0}, Le6/e;->Q1(Le6/e;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const-string v1, "playlists"

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    iget-object v0, p0, Le6/e$b;->b:Le6/e;

    .line 80
    .line 81
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;

    .line 86
    .line 87
    invoke-static {p1, v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 92
    .line 93
    invoke-static {v0, p1}, Le6/e;->z1(Le6/e;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 94
    .line 95
    .line 96
    :cond_2
    :goto_0
    iget-boolean p1, p0, Le6/e$b;->a:Z

    .line 97
    .line 98
    if-nez p1, :cond_3

    .line 99
    .line 100
    iget-object p1, p0, Le6/e$b;->b:Le6/e;

    .line 101
    .line 102
    invoke-static {p1}, Le6/e;->A1(Le6/e;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-lez p1, :cond_3

    .line 111
    .line 112
    iget-object p1, p0, Le6/e$b;->b:Le6/e;

    .line 113
    .line 114
    invoke-static {p1}, Le6/e;->A1(Le6/e;)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 119
    .line 120
    .line 121
    :cond_3
    iget-object p1, p0, Le6/e$b;->b:Le6/e;

    .line 122
    .line 123
    invoke-static {p1}, Le6/e;->y1(Le6/e;)Lcom/auraudio/music/online/onlinesource/b;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    if-nez p1, :cond_4

    .line 128
    .line 129
    new-instance p1, Ljava/lang/Exception;

    .line 130
    .line 131
    const-string v0, "bean=null"

    .line 132
    .line 133
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, p1}, Le6/e$b;->onError(Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_4
    const/4 p1, 0x0

    .line 141
    const/4 v0, 0x0

    .line 142
    :goto_1
    iget-object v1, p0, Le6/e$b;->b:Le6/e;

    .line 143
    .line 144
    invoke-static {v1}, Le6/e;->y1(Le6/e;)Lcom/auraudio/music/online/onlinesource/b;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-interface {v1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-ge v0, v1, :cond_5

    .line 153
    .line 154
    iget-object v1, p0, Le6/e$b;->b:Le6/e;

    .line 155
    .line 156
    invoke-static {v1}, Le6/e;->A1(Le6/e;)Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    iget-object v2, p0, Le6/e$b;->b:Le6/e;

    .line 161
    .line 162
    invoke-static {v2}, Le6/e;->y1(Le6/e;)Lcom/auraudio/music/online/onlinesource/b;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-interface {v2, v0}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    add-int/lit8 v0, v0, 0x1

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_5
    iget-object v0, p0, Le6/e$b;->b:Le6/e;

    .line 177
    .line 178
    invoke-static {v0}, Le6/e;->H1(Le6/e;)Lf6/b;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    iget-object v1, p0, Le6/e$b;->b:Le6/e;

    .line 183
    .line 184
    invoke-static {v1}, Le6/e;->A1(Le6/e;)Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v0, v1}, Lf6/b;->setData(Ljava/util/List;)V

    .line 189
    .line 190
    .line 191
    iget-object v0, p0, Le6/e$b;->b:Le6/e;

    .line 192
    .line 193
    const/4 v1, 0x0

    .line 194
    invoke-static {v0, v1}, Le6/e;->M1(Le6/e;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 195
    .line 196
    .line 197
    iget-object v0, p0, Le6/e$b;->b:Le6/e;

    .line 198
    .line 199
    invoke-static {v0, p1}, Le6/e;->O1(Le6/e;Z)Z

    .line 200
    .line 201
    .line 202
    iget-object p1, p0, Le6/e$b;->b:Le6/e;

    .line 203
    .line 204
    invoke-static {p1}, Le6/e;->P1(Le6/e;)Landroid/widget/ProgressBar;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    const/16 v0, 0x8

    .line 209
    .line 210
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 211
    .line 212
    .line 213
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Le6/e$b;->b:Le6/e;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Le6/e;->O1(Le6/e;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Le6/e$b;->b:Le6/e;

    .line 8
    .line 9
    invoke-static {p1}, Le6/e;->P1(Le6/e;)Landroid/widget/ProgressBar;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le6/e$b;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
