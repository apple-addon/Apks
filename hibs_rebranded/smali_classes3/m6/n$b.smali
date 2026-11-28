.class public Lm6/n$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/n;->V1(Z)V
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

.field public final synthetic b:Lm6/n;


# direct methods
.method public constructor <init>(Lm6/n;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm6/n$b;->b:Lm6/n;

    .line 2
    .line 3
    iput-boolean p2, p0, Lm6/n$b;->a:Z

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
    iget-object v0, p0, Lm6/n$b;->b:Lm6/n;

    .line 2
    .line 3
    invoke-static {v0}, Lm6/n;->P1(Lm6/n;)Ljava/lang/String;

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
    iget-object v0, p0, Lm6/n$b;->b:Lm6/n;

    .line 16
    .line 17
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean;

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
    invoke-static {v0, p1}, Lm6/n;->z1(Lm6/n;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, p0, Lm6/n$b;->b:Lm6/n;

    .line 34
    .line 35
    invoke-static {v0}, Lm6/n;->P1(Lm6/n;)Ljava/lang/String;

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
    iget-object v0, p0, Lm6/n$b;->b:Lm6/n;

    .line 48
    .line 49
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean;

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
    invoke-static {v0, p1}, Lm6/n;->z1(Lm6/n;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object v0, p0, Lm6/n$b;->b:Lm6/n;

    .line 66
    .line 67
    invoke-static {v0}, Lm6/n;->P1(Lm6/n;)Ljava/lang/String;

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
    iget-object v0, p0, Lm6/n$b;->b:Lm6/n;

    .line 80
    .line 81
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean;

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
    invoke-static {v0, p1}, Lm6/n;->z1(Lm6/n;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 94
    .line 95
    .line 96
    :cond_2
    :goto_0
    iget-object p1, p0, Lm6/n$b;->b:Lm6/n;

    .line 97
    .line 98
    invoke-static {p1}, Lm6/n;->y1(Lm6/n;)Lcom/auraudio/music/online/onlinesource/b;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const/4 v0, 0x0

    .line 103
    if-eqz p1, :cond_5

    .line 104
    .line 105
    iget-boolean p1, p0, Lm6/n$b;->a:Z

    .line 106
    .line 107
    if-nez p1, :cond_3

    .line 108
    .line 109
    iget-object p1, p0, Lm6/n$b;->b:Lm6/n;

    .line 110
    .line 111
    invoke-static {p1}, Lm6/n;->A1(Lm6/n;)Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-lez p1, :cond_3

    .line 120
    .line 121
    iget-object p1, p0, Lm6/n$b;->b:Lm6/n;

    .line 122
    .line 123
    invoke-static {p1}, Lm6/n;->A1(Lm6/n;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 128
    .line 129
    .line 130
    :cond_3
    const/4 p1, 0x0

    .line 131
    :goto_1
    iget-object v1, p0, Lm6/n$b;->b:Lm6/n;

    .line 132
    .line 133
    invoke-static {v1}, Lm6/n;->y1(Lm6/n;)Lcom/auraudio/music/online/onlinesource/b;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-interface {v1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-ge p1, v1, :cond_4

    .line 142
    .line 143
    iget-object v1, p0, Lm6/n$b;->b:Lm6/n;

    .line 144
    .line 145
    invoke-static {v1}, Lm6/n;->A1(Lm6/n;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iget-object v2, p0, Lm6/n$b;->b:Lm6/n;

    .line 150
    .line 151
    invoke-static {v2}, Lm6/n;->y1(Lm6/n;)Lcom/auraudio/music/online/onlinesource/b;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-interface {v2, p1}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    add-int/lit8 p1, p1, 0x1

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_4
    iget-object p1, p0, Lm6/n$b;->b:Lm6/n;

    .line 166
    .line 167
    invoke-static {p1}, Lm6/n;->H1(Lm6/n;)Lo6/e;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    iget-object v1, p0, Lm6/n$b;->b:Lm6/n;

    .line 172
    .line 173
    invoke-static {v1}, Lm6/n;->A1(Lm6/n;)Ljava/util/List;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {p1, v1}, Lo6/e;->setData(Ljava/util/List;)V

    .line 178
    .line 179
    .line 180
    :cond_5
    iget-object p1, p0, Lm6/n$b;->b:Lm6/n;

    .line 181
    .line 182
    invoke-static {p1, v0}, Lm6/n;->N1(Lm6/n;Z)Z

    .line 183
    .line 184
    .line 185
    iget-object p1, p0, Lm6/n$b;->b:Lm6/n;

    .line 186
    .line 187
    invoke-static {p1}, Lm6/n;->O1(Lm6/n;)Landroid/widget/ProgressBar;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    const/16 v0, 0x8

    .line 192
    .line 193
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 194
    .line 195
    .line 196
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lm6/n$b;->b:Lm6/n;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lm6/n;->N1(Lm6/n;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lm6/n$b;->b:Lm6/n;

    .line 8
    .line 9
    invoke-static {p1}, Lm6/n;->O1(Lm6/n;)Landroid/widget/ProgressBar;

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
    invoke-virtual {p0, p1}, Lm6/n$b;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
