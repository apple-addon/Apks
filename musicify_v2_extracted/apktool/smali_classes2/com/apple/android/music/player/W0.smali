.class public final Lcom/apple/android/music/player/W0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/V0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/V0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/W0;->a:Lcom/apple/android/music/player/V0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 13

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/W0;->a:Lcom/apple/android/music/player/V0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/V0;->w()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/player/V0;->D:I

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const v0, 0x7f0a0735

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/apple/android/music/player/V0$j;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v1, -0x1

    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    sget p0, Lcom/apple/android/music/player/V0;->D:I

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const/4 v1, 0x1

    .line 33
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/player/V0;->F(IZ)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v2, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 38
    .line 39
    invoke-virtual {v2, v0}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iget-object v3, p0, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 48
    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    invoke-virtual {v3, v0}, Lcom/apple/android/music/player/fragment/K;->a(I)V

    .line 52
    .line 53
    .line 54
    :cond_2
    sget v0, Lcom/apple/android/music/player/V0;->D:I

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    int-to-long v3, v0

    .line 64
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->k:Lcom/apple/android/music/player/e1;

    .line 65
    .line 66
    invoke-virtual {v0, v3, v4, v1}, Lcom/apple/android/music/player/e1;->H0(JZ)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    instance-of v1, p1, LN8/q;

    .line 74
    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    move-object v1, p1

    .line 78
    check-cast v1, LN8/q;

    .line 79
    .line 80
    instance-of v3, p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 81
    .line 82
    if-eqz v3, :cond_3

    .line 83
    .line 84
    check-cast p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-nez v1, :cond_3

    .line 91
    .line 92
    new-instance v1, LN8/b;

    .line 93
    .line 94
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 95
    .line 96
    .line 97
    :cond_3
    new-instance v3, LN8/e;

    .line 98
    .line 99
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->l:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLanguage()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 110
    .line 111
    const-string v4, "LyricsTimeSync"

    .line 112
    .line 113
    invoke-direct {v3, v4, p0, p1, v1}, LN8/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LN8/q;)V

    .line 114
    .line 115
    .line 116
    const-string p0, "kind"

    .line 117
    .line 118
    const-string p1, "song"

    .line 119
    .line 120
    invoke-static {p0, p1}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->lyricLine:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 125
    .line 126
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SEEK:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 127
    .line 128
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    iget-object p0, v0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 137
    .line 138
    iget-boolean p0, p0, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 139
    .line 140
    iget-object p0, v3, LN8/e;->d:Ljava/lang/String;

    .line 141
    .line 142
    const-string p1, "NowPlaying"

    .line 143
    .line 144
    invoke-static {p1, p0}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 145
    .line 146
    .line 147
    move-result-object v12

    .line 148
    const/4 v10, 0x0

    .line 149
    const-string v11, "button"

    .line 150
    .line 151
    const/4 v7, 0x0

    .line 152
    const/4 v8, 0x0

    .line 153
    invoke-static/range {v3 .. v12}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 154
    .line 155
    .line 156
    :cond_4
    return-void
.end method
