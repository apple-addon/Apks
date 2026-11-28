.class public final synthetic Lcom/apple/android/music/player2/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;Loi/a;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/t;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/player2/t;->b:Loi/a;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/player2/t;->c:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/player2/l0;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const-string v0, "menu"

    .line 10
    .line 11
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/player2/m;->OVERFLOW:Lcom/apple/android/music/player2/m;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/player2/t;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 17
    .line 18
    if-ne p1, v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Lcom/apple/android/music/player2/m;->LANGUAGES:Lcom/apple/android/music/player2/m;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/player2/m;->getId()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eq p2, p0, :cond_0

    .line 27
    .line 28
    sget-object p0, Lcom/apple/android/music/player2/m;->SUBTITLES:Lcom/apple/android/music/player2/m;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/player2/m;->getId()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-ne p2, p0, :cond_8

    .line 35
    .line 36
    :cond_0
    invoke-virtual {v1, p2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setBottomSheetMenuId(I)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_0

    .line 40
    .line 41
    :cond_1
    sget-object v0, Lcom/apple/android/music/player2/m;->LANGUAGES:Lcom/apple/android/music/player2/m;

    .line 42
    .line 43
    iget-object v2, p0, Lcom/apple/android/music/player2/t;->b:Loi/a;

    .line 44
    .line 45
    if-ne p1, v0, :cond_2

    .line 46
    .line 47
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_2
    sget-object v0, Lcom/apple/android/music/player2/m;->SUBTITLES:Lcom/apple/android/music/player2/m;

    .line 53
    .line 54
    if-ne p1, v0, :cond_8

    .line 55
    .line 56
    const/4 p1, 0x0

    .line 57
    packed-switch p2, :pswitch_data_0

    .line 58
    .line 59
    .line 60
    :pswitch_0
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSubtitleTracks()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    if-eqz p0, :cond_5

    .line 68
    .line 69
    check-cast p0, Ljava/lang/Iterable;

    .line 70
    .line 71
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    move-object v1, v0

    .line 86
    check-cast v1, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getId()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-ne v1, p2, :cond_3

    .line 93
    .line 94
    move-object p1, v0

    .line 95
    :cond_4
    check-cast p1, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 96
    .line 97
    :cond_5
    invoke-static {p1}, Lja/l;->c(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :pswitch_1
    sget-object p1, LM9/p;->a:LM9/p;

    .line 102
    .line 103
    const p2, 0x7f1401b7

    .line 104
    .line 105
    .line 106
    iget-object p0, p0, Lcom/apple/android/music/player2/t;->c:Landroid/content/Context;

    .line 107
    .line 108
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    new-instance p1, Landroid/content/Intent;

    .line 116
    .line 117
    const-string v0, "android.settings.CAPTIONING_SETTINGS"

    .line 118
    .line 119
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    if-eqz p2, :cond_6

    .line 123
    .line 124
    new-instance v0, Lkotlin/Pair;

    .line 125
    .line 126
    const-string v1, ":settings:fragment_args_key"

    .line 127
    .line 128
    invoke-direct {v0, v1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-static {p2}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    const-string v0, ":settings:show_fragment_args"

    .line 140
    .line 141
    invoke-virtual {p1, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 142
    .line 143
    .line 144
    :cond_6
    const/high16 p2, 0x80000

    .line 145
    .line 146
    invoke-virtual {p1, p2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 150
    .line 151
    .line 152
    const p1, 0x7f140bd5

    .line 153
    .line 154
    .line 155
    const/4 p2, 0x1

    .line 156
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 161
    .line 162
    .line 163
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    goto :goto_0

    .line 167
    :pswitch_2
    invoke-virtual {v1, p2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setBottomSheetMenuId(I)V

    .line 168
    .line 169
    .line 170
    goto :goto_0

    .line 171
    :pswitch_3
    invoke-virtual {v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSelectedSubtitleTrack()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    if-nez p0, :cond_8

    .line 176
    .line 177
    invoke-virtual {v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSubtitleTracks()Ljava/util/List;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    if-eqz p0, :cond_7

    .line 182
    .line 183
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    move-object p1, p0

    .line 188
    check-cast p1, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 189
    .line 190
    :cond_7
    invoke-static {p1}, Lja/l;->c(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 191
    .line 192
    .line 193
    goto :goto_0

    .line 194
    :pswitch_4
    invoke-virtual {v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSelectedSubtitleTrack()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    if-eqz p0, :cond_8

    .line 199
    .line 200
    invoke-static {p1}, Lja/l;->c(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 201
    .line 202
    .line 203
    :cond_8
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 204
    .line 205
    return-object p0

    .line 206
    nop

    .line 207
    :pswitch_data_0
    .packed-switch 0x7f0a08c6
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
