.class public Lcom/auraudio/music/ui/fragment/E0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/E0;->Q2(III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Lcom/auraudio/music/ui/fragment/E0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/E0;Lcom/auraudio/music/smartplayer/medialist/MediaList;III)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/E0$a;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/ui/fragment/E0$a;->b:I

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/ui/fragment/E0$a;->c:I

    .line 8
    .line 9
    iput p5, p0, Lcom/auraudio/music/ui/fragment/E0$a;->d:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/fragment/E0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/E0$a;->h()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/fragment/E0$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0$a;->j()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/fragment/E0$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0$a;->i()V

    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/fragment/E0$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0$a;->n()V

    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/fragment/E0$a;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0$a;->k(I)V

    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/fragment/E0$a;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0$a;->l(I)V

    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/fragment/E0$a;Lcom/auraudio/music/smartplayer/medialist/MediaList;III)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/fragment/E0$a;->m(Lcom/auraudio/music/smartplayer/medialist/MediaList;III)V

    return-void
.end method

.method private synthetic h()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final synthetic i()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic j()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/E0;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 24
    .line 25
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/E0;->Z1(Lcom/auraudio/music/ui/fragment/E0;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/BatchModeTool;->resetBatchSelected(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/E0;->Z1(Lcom/auraudio/music/ui/fragment/E0;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->f(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 51
    .line 52
    invoke-static {v1, v0}, Lcom/auraudio/music/ui/fragment/E0;->b2(Lcom/auraudio/music/ui/fragment/E0;I)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final synthetic k(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/ui/fragment/E0;->c2(Lcom/auraudio/music/ui/fragment/E0;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic l(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/ui/fragment/E0;->b2(Lcom/auraudio/music/ui/fragment/E0;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic m(Lcom/auraudio/music/smartplayer/medialist/MediaList;III)V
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
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->f(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 14
    .line 15
    .line 16
    const/4 p1, -0x1

    .line 17
    const/4 v1, 0x0

    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    if-ge p2, p3, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 23
    .line 24
    add-int/lit8 p2, p2, 0x1

    .line 25
    .line 26
    invoke-static {p1, p2, p3, p4}, Lcom/auraudio/music/ui/fragment/E0;->X1(Lcom/auraudio/music/ui/fragment/E0;III)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->k2(Lcom/auraudio/music/ui/fragment/E0;)Lcom/auraudio/music/tools/SafeBool;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1, v1}, Lcom/auraudio/music/tools/SafeBool;->set(Z)V

    .line 37
    .line 38
    .line 39
    new-instance p1, Lcom/auraudio/music/ui/fragment/z0;

    .line 40
    .line 41
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/z0;-><init>(Lcom/auraudio/music/ui/fragment/E0$a;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string p3, "############ moveToPlaySelection position:"

    .line 54
    .line 55
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->k2(Lcom/auraudio/music/ui/fragment/E0;)Lcom/auraudio/music/tools/SafeBool;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1, v1}, Lcom/auraudio/music/tools/SafeBool;->set(Z)V

    .line 75
    .line 76
    .line 77
    add-int/lit8 p2, p2, -0x1

    .line 78
    .line 79
    mul-int p2, p2, p4

    .line 80
    .line 81
    add-int/2addr v0, p2

    .line 82
    new-instance p1, Lcom/auraudio/music/ui/fragment/A0;

    .line 83
    .line 84
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/A0;-><init>(Lcom/auraudio/music/ui/fragment/E0$a;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 88
    .line 89
    .line 90
    invoke-static {}, Lcom/auraudio/music/smartplayer/Config;->isSlidingWindowEnabled()Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_3

    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 97
    .line 98
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getPageSize()I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    div-int p2, v0, p1

    .line 109
    .line 110
    rem-int/2addr v0, p1

    .line 111
    new-instance p3, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string p4, "############ moveToPlaySelection targetPage = "

    .line 117
    .line 118
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string p4, ", inPageIndex = "

    .line 125
    .line 126
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    invoke-static {p3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    add-int/lit8 p2, p2, 0x1

    .line 140
    .line 141
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 142
    .line 143
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/E0;->Z1(Lcom/auraudio/music/ui/fragment/E0;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 144
    .line 145
    .line 146
    move-result-object p3

    .line 147
    if-eqz p3, :cond_2

    .line 148
    .line 149
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 150
    .line 151
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/E0;->Z1(Lcom/auraudio/music/ui/fragment/E0;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 152
    .line 153
    .line 154
    move-result-object p3

    .line 155
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->clearAudioItems()V

    .line 156
    .line 157
    .line 158
    :cond_2
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 159
    .line 160
    new-instance p4, Lcom/auraudio/music/ui/fragment/B0;

    .line 161
    .line 162
    invoke-direct {p4, p0}, Lcom/auraudio/music/ui/fragment/B0;-><init>(Lcom/auraudio/music/ui/fragment/E0$a;)V

    .line 163
    .line 164
    .line 165
    invoke-static {p3, p4}, Lcom/auraudio/music/ui/fragment/E0;->a2(Lcom/auraudio/music/ui/fragment/E0;Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 166
    .line 167
    .line 168
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 169
    .line 170
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    check-cast p3, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 175
    .line 176
    invoke-virtual {p3, p2, p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->loadAudios(II)V

    .line 177
    .line 178
    .line 179
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 184
    .line 185
    .line 186
    new-instance p1, Lcom/auraudio/music/ui/fragment/C0;

    .line 187
    .line 188
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/ui/fragment/C0;-><init>(Lcom/auraudio/music/ui/fragment/E0$a;I)V

    .line 189
    .line 190
    .line 191
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 192
    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_3
    new-instance p1, Lcom/auraudio/music/ui/fragment/D0;

    .line 196
    .line 197
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/ui/fragment/D0;-><init>(Lcom/auraudio/music/ui/fragment/E0$a;I)V

    .line 198
    .line 199
    .line 200
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 201
    .line 202
    .line 203
    :goto_1
    return-void
.end method

.method public final synthetic n()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onChangeStart(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0$a;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget v4, p0, Lcom/auraudio/music/ui/fragment/E0$a;->b:I

    .line 19
    .line 20
    iget v5, p0, Lcom/auraudio/music/ui/fragment/E0$a;->c:I

    .line 21
    .line 22
    iget v6, p0, Lcom/auraudio/music/ui/fragment/E0$a;->d:I

    .line 23
    .line 24
    new-instance v7, Lcom/auraudio/music/ui/fragment/x0;

    .line 25
    .line 26
    move-object v1, v7

    .line 27
    move-object v2, p0

    .line 28
    move-object v3, p1

    .line 29
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/ui/fragment/x0;-><init>(Lcom/auraudio/music/ui/fragment/E0$a;Lcom/auraudio/music/smartplayer/medialist/MediaList;III)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0, v7}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$a;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$a;->e:Lcom/auraudio/music/ui/fragment/E0;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->k2(Lcom/auraudio/music/ui/fragment/E0;)Lcom/auraudio/music/tools/SafeBool;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/SafeBool;->set(Z)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/auraudio/music/ui/fragment/y0;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/y0;-><init>(Lcom/auraudio/music/ui/fragment/E0$a;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
