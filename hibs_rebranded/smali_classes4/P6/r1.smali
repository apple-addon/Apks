.class public LP6/r1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/r1$b;,
        LP6/r1$c;,
        LP6/r1$d;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:LP6/A;

.field public c:Landroid/view/View;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/ListView;

.field public g:LP6/r1$b;

.field public h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

.field public i:Ljava/lang/String;

.field public j:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field public k:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public m:Z

.field public n:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public o:LP6/r1$c;

.field public p:LP6/r1$d;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LP6/r1;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, LP6/r1;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 4
    invoke-virtual {p0}, LP6/r1;->n()V

    .line 5
    invoke-virtual {p0}, LP6/r1;->m()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;Z)V
    .locals 0

    .line 6
    invoke-direct {p0, p1, p2}, LP6/r1;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;)V

    .line 7
    iput-boolean p3, p0, LP6/r1;->m:Z

    return-void
.end method

.method public static synthetic a(LP6/r1;Ljava/lang/String;LP6/n$d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LP6/r1;->u(Ljava/lang/String;LP6/n$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/r1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/r1;->s(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LP6/r1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/r1;->q()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LP6/r1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/r1;->r()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LP6/r1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/r1;->t(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LP6/r1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/r1;->p(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(LP6/r1;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LP6/r1;->k(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic h(LP6/r1;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/r1;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static l()I
    .locals 3
    .annotation build Lf/G;
        from = 0x0L
        to = 0x1L
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "tracksUIStyle"

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public static o()Z
    .locals 1

    .line 1
    invoke-static {}, LP6/r1;->l()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public static y(I)V
    .locals 2
    .param p0    # I
        .annotation build Lf/G;
            from = 0x0L
            to = 0x1L
        .end annotation
    .end param

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "tracksUIStyle"

    .line 14
    .line 15
    invoke-interface {v0, v1, p0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iput-object p1, p0, LP6/r1;->i:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, LP6/r1;->d:Landroid/widget/TextView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p1, p0, LP6/r1;->j:Landroid/util/SparseArray;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, LP6/r1;->j:Landroid/util/SparseArray;

    .line 19
    .line 20
    :cond_1
    iput-object p2, p0, LP6/r1;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, LP6/r1;->D(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Landroid/util/SparseArray;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, LP6/r1;->k:Landroid/util/SparseArray;

    .line 27
    .line 28
    iget-object p2, p0, LP6/r1;->g:LP6/r1$b;

    .line 29
    .line 30
    invoke-virtual {p2, p1}, LP6/r1$b;->b(Landroid/util/SparseArray;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public B()V
    .locals 6

    .line 1
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, LP6/r1;->c:Landroid/view/View;

    .line 12
    .line 13
    const v1, 0x7f0a01d3

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, v0}, LP6/r1;->i(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 24
    .line 25
    invoke-virtual {v0}, LP6/A;->show()V

    .line 26
    .line 27
    .line 28
    :try_start_0
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 29
    .line 30
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v1, 0x7f0a091b

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/TextView;

    .line 42
    .line 43
    iget-boolean v1, p0, LP6/r1;->m:Z

    .line 44
    .line 45
    const/16 v2, 0x8

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/16 v1, 0x8

    .line 53
    .line 54
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setFlags(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const/4 v4, 0x1

    .line 69
    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 70
    .line 71
    .line 72
    new-instance v1, LP6/l1;

    .line 73
    .line 74
    invoke-direct {v1, p0}, LP6/l1;-><init>(LP6/r1;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 81
    .line 82
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const v1, 0x7f0a0930

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Landroid/widget/TextView;

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, LP6/r1;->j:Landroid/util/SparseArray;

    .line 99
    .line 100
    if-eqz v1, :cond_2

    .line 101
    .line 102
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_2

    .line 107
    .line 108
    iget-object v1, p0, LP6/r1;->j:Landroid/util/SparseArray;

    .line 109
    .line 110
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 115
    .line 116
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mainFile()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    if-eqz v1, :cond_2

    .line 121
    .line 122
    iget-object v1, p0, LP6/r1;->j:Landroid/util/SparseArray;

    .line 123
    .line 124
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 129
    .line 130
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mainFile()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    const-string v5, ".cue"

    .line 139
    .line 140
    invoke-virtual {v1, v5}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-eqz v1, :cond_2

    .line 145
    .line 146
    iget-object v1, p0, LP6/r1;->j:Landroid/util/SparseArray;

    .line 147
    .line 148
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 153
    .line 154
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    const-string v5, "[common]"

    .line 159
    .line 160
    invoke-virtual {v1, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-eqz v1, :cond_1

    .line 165
    .line 166
    return-void

    .line 167
    :cond_1
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setFlags(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 182
    .line 183
    .line 184
    new-instance v1, LP6/m1;

    .line 185
    .line 186
    invoke-direct {v1, p0}, LP6/m1;-><init>(LP6/r1;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 190
    .line 191
    .line 192
    goto :goto_1

    .line 193
    :catch_0
    move-exception v0

    .line 194
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 195
    .line 196
    .line 197
    :cond_2
    :goto_1
    return-void
.end method

.method public final C(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, LX4/a;->d()LX4/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, LX4/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LP6/n;

    .line 10
    .line 11
    invoke-direct {v1, p1}, LP6/n;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, LP6/q1;

    .line 15
    .line 16
    invoke-direct {v2, p0, p2}, LP6/q1;-><init>(LP6/r1;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, LP6/n;->setOnSelectedListener(LP6/n$e;)V

    .line 20
    .line 21
    .line 22
    const p2, 0x7f13015c

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v1, p1, v0}, LP6/n;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final D(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Landroid/util/SparseArray;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;)",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    new-instance v0, Landroid/util/SparseArray;

    .line 4
    .line 5
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 20
    .line 21
    instance-of v4, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 22
    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 26
    .line 27
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-object v0

    .line 34
    :cond_2
    const/4 p1, 0x0

    .line 35
    return-object p1
.end method

.method public final i(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LP6/r1;->k:Landroid/util/SparseArray;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    iget-object v2, p0, LP6/r1;->j:Landroid/util/SparseArray;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    :cond_1
    const/high16 v2, 0x42380000    # 46.0f

    .line 24
    .line 25
    const/4 v3, 0x5

    .line 26
    if-le v1, v3, :cond_2

    .line 27
    .line 28
    iget-object v1, p0, LP6/r1;->a:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    mul-int/lit8 v1, v1, 0x5

    .line 35
    .line 36
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    if-lez v1, :cond_3

    .line 40
    .line 41
    iget-object v3, p0, LP6/r1;->a:Landroid/content/Context;

    .line 42
    .line 43
    invoke-static {v3, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    mul-int v2, v2, v1

    .line 48
    .line 49
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    iget-object v1, p0, LP6/r1;->a:Landroid/content/Context;

    .line 53
    .line 54
    const/high16 v2, 0x41a00000    # 20.0f

    .line 55
    .line 56
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 61
    .line 62
    :goto_1
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public j()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final k(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 7

    .line 1
    const-string v0, "UTF-8"

    .line 2
    .line 3
    iget-object v1, p0, LP6/r1;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 4
    .line 5
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->findPlayingPosition(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->findPlayingPosition(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_1
    instance-of p2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 24
    .line 25
    if-eqz p2, :cond_2

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->findPlayingPosition(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 41
    .line 42
    .line 43
    move-result-object p3

    .line 44
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    const/4 v1, 0x0

    .line 49
    if-eqz p1, :cond_c

    .line 50
    .line 51
    if-nez p2, :cond_3

    .line 52
    .line 53
    if-nez p3, :cond_3

    .line 54
    .line 55
    goto/16 :goto_8

    .line 56
    .line 57
    :cond_3
    if-eqz p2, :cond_4

    .line 58
    .line 59
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 60
    .line 61
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_4
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 65
    .line 66
    invoke-virtual {p3, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    move-object v2, p2

    .line 71
    check-cast v2, Ljava/lang/String;

    .line 72
    .line 73
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 74
    .line 75
    invoke-virtual {p3, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    check-cast p2, Ljava/lang/String;

    .line 80
    .line 81
    :goto_0
    :try_start_0
    invoke-static {p2, v0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 85
    goto :goto_1

    .line 86
    :catch_0
    move-exception v3

    .line 87
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :goto_1
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    const/4 v4, 0x1

    .line 95
    if-eqz v3, :cond_5

    .line 96
    .line 97
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 102
    .line 103
    if-ne v3, v5, :cond_5

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_5
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    if-eqz v3, :cond_6

    .line 111
    .line 112
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 117
    .line 118
    if-ne v3, v5, :cond_6

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_6
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    if-eqz v3, :cond_7

    .line 126
    .line 127
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 132
    .line 133
    if-ne p3, v3, :cond_7

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_7
    const/4 v4, 0x0

    .line 137
    :goto_2
    const/4 p3, 0x0

    .line 138
    :goto_3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-ge p3, v3, :cond_c

    .line 143
    .line 144
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    if-nez v3, :cond_8

    .line 149
    .line 150
    goto :goto_7

    .line 151
    :cond_8
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 152
    .line 153
    invoke-interface {v3, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    check-cast v5, Ljava/lang/String;

    .line 158
    .line 159
    :try_start_1
    const-string v6, "[common]"

    .line 160
    .line 161
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 162
    .line 163
    .line 164
    move-result v6

    .line 165
    if-eqz v6, :cond_9

    .line 166
    .line 167
    const/16 v6, 0x8

    .line 168
    .line 169
    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    goto :goto_4

    .line 174
    :catch_1
    move-exception v6

    .line 175
    goto :goto_5

    .line 176
    :cond_9
    :goto_4
    invoke-static {v5, v0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 180
    goto :goto_6

    .line 181
    :goto_5
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 182
    .line 183
    .line 184
    :goto_6
    if-eqz v4, :cond_a

    .line 185
    .line 186
    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 187
    .line 188
    invoke-interface {v3, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    check-cast v3, Ljava/lang/String;

    .line 193
    .line 194
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v3

    .line 198
    if-eqz v3, :cond_b

    .line 199
    .line 200
    invoke-virtual {p2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-eqz v3, :cond_b

    .line 205
    .line 206
    return p3

    .line 207
    :cond_a
    invoke-virtual {p2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    if-eqz v3, :cond_b

    .line 212
    .line 213
    return p3

    .line 214
    :cond_b
    :goto_7
    add-int/lit8 p3, p3, 0x1

    .line 215
    .line 216
    goto :goto_3

    .line 217
    :cond_c
    :goto_8
    return v1
.end method

.method public final m()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/r1;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    const v1, 0x7f1300b1

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LP6/r1;->e:Landroid/widget/TextView;

    .line 10
    .line 11
    new-instance v1, LP6/p1;

    .line 12
    .line 13
    invoke-direct {v1, p0}, LP6/p1;-><init>(LP6/r1;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LP6/r1;->c:Landroid/view/View;

    .line 20
    .line 21
    const v1, 0x7f0a0258

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/ListView;

    .line 29
    .line 30
    iput-object v0, p0, LP6/r1;->f:Landroid/widget/ListView;

    .line 31
    .line 32
    new-instance v0, LP6/r1$b;

    .line 33
    .line 34
    iget-object v1, p0, LP6/r1;->a:Landroid/content/Context;

    .line 35
    .line 36
    invoke-direct {v0, p0, v1}, LP6/r1$b;-><init>(LP6/r1;Landroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, LP6/r1;->g:LP6/r1$b;

    .line 40
    .line 41
    iget-object v1, p0, LP6/r1;->f:Landroid/widget/ListView;

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, LP6/r1;->f:Landroid/widget/ListView;

    .line 47
    .line 48
    invoke-virtual {v0, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final n()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LP6/r1;->a:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f14016a

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x5d

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LP6/r1;->b:LP6/A;

    .line 14
    .line 15
    new-instance v1, LP6/n1;

    .line 16
    .line 17
    invoke-direct {v1, p0}, LP6/n1;-><init>(LP6/r1;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LP6/A;->setOnDialogShowListener(LP6/A$f;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 24
    .line 25
    new-instance v1, LP6/o1;

    .line 26
    .line 27
    invoke-direct {v1, p0}, LP6/o1;-><init>(LP6/r1;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, LP6/A;->P(LP6/A$g;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 40
    .line 41
    const v1, 0x7f0d00e6

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 48
    .line 49
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const v1, 0x7f0a0930

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const/16 v1, 0x8

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 66
    .line 67
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, LP6/r1;->c:Landroid/view/View;

    .line 72
    .line 73
    iget-object v0, p0, LP6/r1;->b:LP6/A;

    .line 74
    .line 75
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 76
    .line 77
    iput-object v1, p0, LP6/r1;->d:Landroid/widget/TextView;

    .line 78
    .line 79
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 80
    .line 81
    iput-object v0, p0, LP6/r1;->e:Landroid/widget/TextView;

    .line 82
    .line 83
    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LP6/r1;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, LP6/r1;->k:Landroid/util/SparseArray;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, p3}, LP6/r1;->x(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    iget-object p1, p0, LP6/r1;->j:Landroid/util/SparseArray;

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1, p3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    move-object p1, p2

    .line 27
    :goto_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 32
    .line 33
    .line 34
    move-result p4

    .line 35
    if-eqz p4, :cond_3

    .line 36
    .line 37
    new-instance p4, Landroid/content/Intent;

    .line 38
    .line 39
    iget-object p5, p0, LP6/r1;->a:Landroid/content/Context;

    .line 40
    .line 41
    const-class v0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 42
    .line 43
    invoke-direct {p4, p5, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    iget-object p5, p0, LP6/r1;->a:Landroid/content/Context;

    .line 47
    .line 48
    invoke-virtual {p5, p4}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    iget-object p4, p0, LP6/r1;->a:Landroid/content/Context;

    .line 53
    .line 54
    invoke-static {p4}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    :goto_1
    iget-object p4, p0, LP6/r1;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 58
    .line 59
    instance-of p5, p4, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 60
    .line 61
    if-eqz p5, :cond_4

    .line 62
    .line 63
    check-cast p4, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 64
    .line 65
    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->getOrderBy()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p4

    .line 69
    iget-object p5, p0, LP6/r1;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 70
    .line 71
    check-cast p5, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 72
    .line 73
    invoke-virtual {p5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->getContainSubDir()Z

    .line 74
    .line 75
    .line 76
    move-result p5

    .line 77
    move-object v3, p4

    .line 78
    move v4, p5

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    const/4 p5, 0x0

    .line 81
    move-object v3, p2

    .line 82
    const/4 v4, 0x0

    .line 83
    :goto_2
    iget-object p4, p0, LP6/r1;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 84
    .line 85
    instance-of p5, p4, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;

    .line 86
    .line 87
    if-eqz p5, :cond_5

    .line 88
    .line 89
    move-object p2, p4

    .line 90
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;

    .line 91
    .line 92
    :cond_5
    move-object v5, p2

    .line 93
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    new-instance p4, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 98
    .line 99
    iget-object p5, p0, LP6/r1;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 100
    .line 101
    invoke-virtual {p5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    iget-object p5, p0, LP6/r1;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 106
    .line 107
    invoke-virtual {p5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    new-instance v6, LP6/r1$a;

    .line 112
    .line 113
    invoke-direct {v6, p0, p3, p1}, LP6/r1$a;-><init>(LP6/r1;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 114
    .line 115
    .line 116
    move-object v0, p4

    .line 117
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2, p4}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public final synthetic p(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/r1;->b:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic q()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/r1;->w()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic r()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/r1;->v()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic s(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-static {p1}, LP6/r1;->y(I)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, LP6/r1;->p:LP6/r1$d;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, LP6/r1$d;->a()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, LP6/r1;->j()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public setOnEncodingListener(LP6/r1$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/r1;->o:LP6/r1$c;

    .line 2
    .line 3
    return-void
.end method

.method public setOnTracksUIStyleListener(LP6/r1$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/r1;->p:LP6/r1$d;

    .line 2
    .line 3
    return-void
.end method

.method public final synthetic t(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, LP6/r1;->a:Landroid/content/Context;

    .line 2
    .line 3
    check-cast p1, Landroid/app/Activity;

    .line 4
    .line 5
    iget-object v0, p0, LP6/r1;->j:Landroid/util/SparseArray;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mainFile()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, p1, v0}, LP6/r1;->C(Landroid/app/Activity;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final synthetic u(Ljava/lang/String;LP6/n$d;)V
    .locals 1

    .line 1
    iget-object v0, p2, LP6/n$d;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 11
    .line 12
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AudioModel;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->uri:Ljava/lang/String;

    .line 16
    .line 17
    iget-object p1, p2, LP6/n$d;->b:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->metaEncoding:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {}, La5/d;->c()La5/d;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1, v0}, La5/d;->e(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LP6/r1;->o:LP6/r1$c;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iget-object p2, p2, LP6/n$d;->b:Ljava/lang/String;

    .line 33
    .line 34
    invoke-interface {p1, p2}, LP6/r1$c;->onSelected(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final v()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/r1;->g:LP6/r1$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->removePlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final w()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/r1;->g:LP6/r1$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->addPlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final x(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/r1;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    iget-object v1, p0, LP6/r1;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->playTrack(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public z(Ljava/lang/String;Landroid/util/SparseArray;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/r1;->i:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, LP6/r1;->d:Landroid/widget/TextView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p1, p0, LP6/r1;->k:Landroid/util/SparseArray;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, LP6/r1;->k:Landroid/util/SparseArray;

    .line 19
    .line 20
    :cond_1
    iput-object p2, p0, LP6/r1;->j:Landroid/util/SparseArray;

    .line 21
    .line 22
    iget-object p1, p0, LP6/r1;->g:LP6/r1$b;

    .line 23
    .line 24
    invoke-virtual {p1, p2}, LP6/r1$b;->b(Landroid/util/SparseArray;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
