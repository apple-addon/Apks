.class public final Lcom/apple/android/music/ttml/j;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ttml/j;->a:Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    int-to-long v2, v0

    .line 4
    iget-object v4, p0, Lcom/apple/android/music/ttml/j;->a:Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;

    .line 5
    .line 6
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;->size()J

    .line 7
    .line 8
    .line 9
    move-result-wide v5

    .line 10
    cmp-long v5, v2, v5

    .line 11
    .line 12
    if-gez v5, :cond_1

    .line 13
    .line 14
    invoke-virtual {v4, v2, v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionPtr;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionNative;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionNative;->getLines()Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;->size()J

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    int-to-long v5, p1

    .line 31
    int-to-long v7, v1

    .line 32
    add-long/2addr v7, v3

    .line 33
    cmp-long v3, v5, v7

    .line 34
    .line 35
    if-ltz v3, :cond_0

    .line 36
    .line 37
    long-to-int v1, v7

    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionNative;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionNative;->getLines()Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    sub-int/2addr p1, v1

    .line 50
    int-to-long v0, p1

    .line 51
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_1
    const/4 p0, 0x0

    .line 57
    return-object p0
.end method

.method public final b()I
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    int-to-long v2, v0

    .line 4
    iget-object v4, p0, Lcom/apple/android/music/ttml/j;->a:Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;

    .line 5
    .line 6
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;->size()J

    .line 7
    .line 8
    .line 9
    move-result-wide v5

    .line 10
    cmp-long v5, v2, v5

    .line 11
    .line 12
    if-gez v5, :cond_0

    .line 13
    .line 14
    invoke-virtual {v4, v2, v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionPtr;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    int-to-long v3, v1

    .line 19
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionNative;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionNative;->getLines()Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;->size()J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    add-long/2addr v1, v3

    .line 32
    long-to-int v1, v1

    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return v1
.end method
