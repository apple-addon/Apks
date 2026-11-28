.class public final Lcom/apple/android/music/player2/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Comparator;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/h;

.field public final synthetic b:Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/h;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/i;->a:Lcom/apple/android/music/player2/h;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/i;->b:Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player2/i;->a:Lcom/apple/android/music/player2/h;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/player2/h;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    check-cast p2, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x1

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/player2/i;->b:Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getLanguageTag()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getLanguageTag()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-ne v2, v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getType()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getType()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-ne v2, v3, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getRoleFlags()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getRoleFlags()I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-ne v2, p2, :cond_1

    .line 53
    .line 54
    move p2, v1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move p2, v0

    .line 57
    :goto_0
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    check-cast p1, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 62
    .line 63
    if-eqz p0, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getLanguageTag()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-eqz v2, :cond_2

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getLanguageTag()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-ne v2, v1, :cond_2

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getType()I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getType()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-ne v2, v3, :cond_2

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getRoleFlags()I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getRoleFlags()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-ne p0, p1, :cond_2

    .line 100
    .line 101
    move v0, v1

    .line 102
    :cond_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-static {p2, p0}, Lcom/apple/android/music/library3/librarypin/o;->g(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    return p0
.end method
