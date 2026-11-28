.class public final Lcom/apple/android/music/player/fragment/G;
.super Landroidx/databinding/h$a;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/G;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/databinding/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/databinding/h;)V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/G;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, LJ4/B;->getCurrentPosition()J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 p1, 0x0

    .line 15
    .line 16
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F0:Landroidx/databinding/i;

    .line 17
    .line 18
    iget-boolean v0, v0, Landroidx/databinding/i;->a:Z

    .line 19
    .line 20
    const-string v1, "null"

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 25
    .line 26
    if-eqz v0, :cond_6

    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 35
    .line 36
    invoke-virtual {v0, v2, p1, p2}, Lcom/apple/android/music/ttml/g;->b(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;J)V

    .line 37
    .line 38
    .line 39
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 56
    .line 57
    .line 58
    move-result-wide p0

    .line 59
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 68
    .line 69
    if-eqz v0, :cond_6

    .line 70
    .line 71
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 78
    .line 79
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 80
    .line 81
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 86
    .line 87
    invoke-static {v0, v2, v3}, Lcom/apple/android/music/player/f1;->l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    const/4 v0, 0x0

    .line 95
    goto :goto_2

    .line 96
    :cond_4
    :goto_1
    const/4 v0, 0x1

    .line 97
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 98
    .line 99
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v2, p1, p2, v0}, Lcom/apple/android/music/ttml/g;->a(JZ)V

    .line 104
    .line 105
    .line 106
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 107
    .line 108
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    if-eqz p1, :cond_5

    .line 115
    .line 116
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 123
    .line 124
    .line 125
    move-result-wide p0

    .line 126
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    :cond_6
    return-void
.end method
