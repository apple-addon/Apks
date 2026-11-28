.class public final Lcom/apple/android/music/ttml/g;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

.field public b:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/apple/android/music/ttml/g;->b:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(JZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/ttml/g;->a:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/ttml/g;->a:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v0, "null"

    .line 27
    .line 28
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/ttml/g;->a:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 32
    .line 33
    const/4 v1, -0x1

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget v2, p0, Lcom/apple/android/music/ttml/g;->b:I

    .line 37
    .line 38
    if-eq v2, v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getInstance()Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    new-instance v3, Lcom/apple/android/music/ttml/i;

    .line 51
    .line 52
    iget-object v0, p0, Lcom/apple/android/music/ttml/g;->a:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 53
    .line 54
    invoke-direct {v3, v0}, Lcom/apple/android/music/ttml/i;-><init>(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 55
    .line 56
    .line 57
    iget v0, p0, Lcom/apple/android/music/ttml/g;->b:I

    .line 58
    .line 59
    int-to-long v4, v0

    .line 60
    const/4 v8, 0x7

    .line 61
    move-wide v6, p1

    .line 62
    move v9, p3

    .line 63
    invoke-virtual/range {v2 .. v9}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addLyricsPlayEvent(Lcom/apple/android/music/playback/reporting/LyricsSongInfo;JJIZ)V

    .line 64
    .line 65
    .line 66
    :cond_1
    const/4 p1, 0x0

    .line 67
    iput-object p1, p0, Lcom/apple/android/music/ttml/g;->a:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 68
    .line 69
    iput v1, p0, Lcom/apple/android/music/ttml/g;->b:I

    .line 70
    .line 71
    return-void
.end method

.method public final b(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;J)V
    .locals 3

    .line 1
    const-string v0, "null"

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v1, v0

    .line 25
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getQueueId()J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lcom/apple/android/music/ttml/g;->a:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 52
    .line 53
    long-to-int p1, p2

    .line 54
    iput p1, p0, Lcom/apple/android/music/ttml/g;->b:I

    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getInstance()Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startLyricsPlayEvent()V

    .line 61
    .line 62
    .line 63
    return-void
.end method
