.class public final Lz8/b;
.super Lz8/e;
.source "MusicApp"


# instance fields
.field public final d:[Ljava/lang/String;

.field public final e:[Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const-wide/high16 v1, 0x4014000000000000L    # 5.0

    .line 3
    .line 4
    invoke-direct {p0, v0, v0, v1, v2}, Lz8/e;-><init>(ZZD)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lz8/c;->c:[Ljava/lang/String;

    .line 8
    .line 9
    iput-object v1, p0, Lz8/b;->d:[Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/playback/player/MediaPlayerContextFactory;->createPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Lja/u0;->a:Lja/u0;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 25
    .line 26
    sget-object v4, Lja/u0;->b:LO2/e$a;

    .line 27
    .line 28
    invoke-virtual {v2, v4, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-static {}, Lja/u0;->i()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    const v5, -0x7ac9a068

    .line 47
    .line 48
    .line 49
    if-eq v4, v5, :cond_2

    .line 50
    .line 51
    const v5, -0x43c2f0c4

    .line 52
    .line 53
    .line 54
    if-eq v4, v5, :cond_1

    .line 55
    .line 56
    const v5, -0xf08f8be

    .line 57
    .line 58
    .line 59
    if-eq v4, v5, :cond_0

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const-string v4, "HIGH_QUALITY"

    .line 63
    .line 64
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-nez v3, :cond_4

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    const-string v4, "LOSSLESS"

    .line 72
    .line 73
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-nez v3, :cond_4

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    const-string v4, "HIGH_RES_LOSSLESS"

    .line 81
    .line 82
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_3

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_3
    :goto_0
    const/4 v0, 0x0

    .line 90
    :cond_4
    :goto_1
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isHlsStreamingEnabled()Z

    .line 91
    .line 92
    .line 93
    if-nez v2, :cond_6

    .line 94
    .line 95
    if-eqz v0, :cond_5

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    sget-object v0, Lz8/c;->b:[Ljava/lang/String;

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_6
    :goto_2
    sget-object v0, Lz8/c;->a:[Ljava/lang/String;

    .line 102
    .line 103
    :goto_3
    iput-object v0, p0, Lz8/b;->e:[Ljava/lang/String;

    .line 104
    .line 105
    return-void
.end method
