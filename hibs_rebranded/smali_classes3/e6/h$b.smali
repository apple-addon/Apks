.class public Le6/h$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/h;->X1(ZZ)V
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
.field public final synthetic a:Le6/h;


# direct methods
.method public constructor <init>(Le6/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le6/h$b;->a:Le6/h;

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
    iget-object v0, p0, Le6/h$b;->a:Le6/h;

    .line 2
    .line 3
    invoke-static {v0}, Le6/h;->T1(Le6/h;)Ljava/lang/String;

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
    iget-object v0, p0, Le6/h$b;->a:Le6/h;

    .line 16
    .line 17
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean;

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
    invoke-static {v0, p1}, Le6/h;->z1(Le6/h;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, p0, Le6/h$b;->a:Le6/h;

    .line 34
    .line 35
    invoke-static {v0}, Le6/h;->T1(Le6/h;)Ljava/lang/String;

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
    iget-object v0, p0, Le6/h$b;->a:Le6/h;

    .line 48
    .line 49
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean;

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
    invoke-static {v0, p1}, Le6/h;->z1(Le6/h;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object v0, p0, Le6/h$b;->a:Le6/h;

    .line 66
    .line 67
    invoke-static {v0}, Le6/h;->T1(Le6/h;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const-string v1, "artists"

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
    iget-object v0, p0, Le6/h$b;->a:Le6/h;

    .line 80
    .line 81
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean;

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
    invoke-static {v0, p1}, Le6/h;->z1(Le6/h;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 94
    .line 95
    .line 96
    :cond_2
    :goto_0
    iget-object p1, p0, Le6/h$b;->a:Le6/h;

    .line 97
    .line 98
    invoke-static {p1}, Le6/h;->y1(Le6/h;)Lcom/auraudio/music/online/onlinesource/b;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const/4 v0, 0x0

    .line 103
    if-eqz p1, :cond_3

    .line 104
    .line 105
    const/4 p1, 0x0

    .line 106
    :goto_1
    iget-object v1, p0, Le6/h$b;->a:Le6/h;

    .line 107
    .line 108
    invoke-static {v1}, Le6/h;->y1(Le6/h;)Lcom/auraudio/music/online/onlinesource/b;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-interface {v1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-ge p1, v1, :cond_3

    .line 117
    .line 118
    iget-object v1, p0, Le6/h$b;->a:Le6/h;

    .line 119
    .line 120
    invoke-static {v1}, Le6/h;->A1(Le6/h;)I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    add-int/2addr v1, p1

    .line 125
    iget-object v2, p0, Le6/h$b;->a:Le6/h;

    .line 126
    .line 127
    invoke-static {v2}, Le6/h;->M1(Le6/h;)Ljava/util/Map;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    iget-object v3, p0, Le6/h$b;->a:Le6/h;

    .line 136
    .line 137
    invoke-static {v3}, Le6/h;->y1(Le6/h;)Lcom/auraudio/music/online/onlinesource/b;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-interface {v3, p1}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-interface {v2, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    add-int/lit8 p1, p1, 0x1

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_3
    iget-object p1, p0, Le6/h$b;->a:Le6/h;

    .line 152
    .line 153
    invoke-static {p1}, Le6/h;->N1(Le6/h;)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 158
    .line 159
    .line 160
    iget-object p1, p0, Le6/h$b;->a:Le6/h;

    .line 161
    .line 162
    invoke-static {p1}, Le6/h;->N1(Le6/h;)Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    iget-object v1, p0, Le6/h$b;->a:Le6/h;

    .line 167
    .line 168
    invoke-static {v1}, Le6/h;->M1(Le6/h;)Ljava/util/Map;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-interface {p1, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 177
    .line 178
    .line 179
    iget-object p1, p0, Le6/h$b;->a:Le6/h;

    .line 180
    .line 181
    invoke-static {p1}, Le6/h;->O1(Le6/h;)Lf6/c;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    iget-object v1, p0, Le6/h$b;->a:Le6/h;

    .line 186
    .line 187
    invoke-static {v1}, Le6/h;->N1(Le6/h;)Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {p1, v1}, Lf6/c;->setData(Ljava/util/List;)V

    .line 192
    .line 193
    .line 194
    iget-object p1, p0, Le6/h$b;->a:Le6/h;

    .line 195
    .line 196
    invoke-static {p1, v0}, Le6/h;->Q1(Le6/h;Z)Z

    .line 197
    .line 198
    .line 199
    iget-object p1, p0, Le6/h$b;->a:Le6/h;

    .line 200
    .line 201
    invoke-static {p1}, Le6/h;->S1(Le6/h;)Landroid/widget/ProgressBar;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    const/16 v0, 0x8

    .line 206
    .line 207
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 208
    .line 209
    .line 210
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Le6/h$b;->a:Le6/h;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Le6/h;->Q1(Le6/h;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Le6/h$b;->a:Le6/h;

    .line 8
    .line 9
    invoke-static {p1}, Le6/h;->S1(Le6/h;)Landroid/widget/ProgressBar;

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
    invoke-virtual {p0, p1}, Le6/h$b;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
