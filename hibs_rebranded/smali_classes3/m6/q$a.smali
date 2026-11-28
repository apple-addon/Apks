.class public Lm6/q$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/q;->V1(Z)V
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
.field public final synthetic a:Lm6/q;


# direct methods
.method public constructor <init>(Lm6/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/q$a;->a:Lm6/q;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lm6/q$a;->a:Lm6/q;

    .line 2
    .line 3
    invoke-static {v0}, Lm6/q;->y1(Lm6/q;)Ljava/lang/String;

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
    iget-object v0, p0, Lm6/q$a;->a:Lm6/q;

    .line 16
    .line 17
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTrackListBean;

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
    invoke-static {v0, p1}, Lm6/q;->B1(Lm6/q;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, p0, Lm6/q$a;->a:Lm6/q;

    .line 34
    .line 35
    invoke-static {v0}, Lm6/q;->y1(Lm6/q;)Ljava/lang/String;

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
    iget-object v0, p0, Lm6/q$a;->a:Lm6/q;

    .line 48
    .line 49
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;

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
    invoke-static {v0, p1}, Lm6/q;->B1(Lm6/q;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object v0, p0, Lm6/q$a;->a:Lm6/q;

    .line 66
    .line 67
    invoke-static {v0}, Lm6/q;->y1(Lm6/q;)Ljava/lang/String;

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
    iget-object v0, p0, Lm6/q$a;->a:Lm6/q;

    .line 80
    .line 81
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalArtistListBean;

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
    invoke-static {v0, p1}, Lm6/q;->B1(Lm6/q;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    iget-object v0, p0, Lm6/q$a;->a:Lm6/q;

    .line 98
    .line 99
    invoke-static {v0}, Lm6/q;->y1(Lm6/q;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    const-string v1, "playlists"

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_3

    .line 110
    .line 111
    iget-object v0, p0, Lm6/q$a;->a:Lm6/q;

    .line 112
    .line 113
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;

    .line 118
    .line 119
    invoke-static {p1, v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 124
    .line 125
    invoke-static {v0, p1}, Lm6/q;->B1(Lm6/q;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 126
    .line 127
    .line 128
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 129
    const/4 v0, 0x0

    .line 130
    :goto_1
    iget-object v1, p0, Lm6/q$a;->a:Lm6/q;

    .line 131
    .line 132
    invoke-static {v1}, Lm6/q;->z1(Lm6/q;)Lcom/auraudio/music/online/onlinesource/b;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-ge v0, v1, :cond_4

    .line 141
    .line 142
    iget-object v1, p0, Lm6/q$a;->a:Lm6/q;

    .line 143
    .line 144
    invoke-static {v1}, Lm6/q;->H1(Lm6/q;)Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    iget-object v2, p0, Lm6/q$a;->a:Lm6/q;

    .line 149
    .line 150
    invoke-static {v2}, Lm6/q;->z1(Lm6/q;)Lcom/auraudio/music/online/onlinesource/b;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-interface {v2, v0}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    add-int/lit8 v0, v0, 0x1

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_4
    iget-object v0, p0, Lm6/q$a;->a:Lm6/q;

    .line 165
    .line 166
    invoke-static {v0}, Lm6/q;->M1(Lm6/q;)Lo6/f;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    iget-object v1, p0, Lm6/q$a;->a:Lm6/q;

    .line 171
    .line 172
    invoke-static {v1}, Lm6/q;->H1(Lm6/q;)Ljava/util/List;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v0, v1}, Lo6/f;->setData(Ljava/util/List;)V

    .line 177
    .line 178
    .line 179
    iget-object v0, p0, Lm6/q$a;->a:Lm6/q;

    .line 180
    .line 181
    invoke-static {v0, p1}, Lm6/q;->O1(Lm6/q;Z)Z

    .line 182
    .line 183
    .line 184
    iget-object p1, p0, Lm6/q$a;->a:Lm6/q;

    .line 185
    .line 186
    invoke-static {p1}, Lm6/q;->P1(Lm6/q;)Landroid/widget/ProgressBar;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    const/16 v0, 0x8

    .line 191
    .line 192
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 193
    .line 194
    .line 195
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lm6/q$a;->a:Lm6/q;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lm6/q;->O1(Lm6/q;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lm6/q$a;->a:Lm6/q;

    .line 8
    .line 9
    invoke-static {p1}, Lm6/q;->P1(Lm6/q;)Landroid/widget/ProgressBar;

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
    invoke-virtual {p0, p1}, Lm6/q$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
