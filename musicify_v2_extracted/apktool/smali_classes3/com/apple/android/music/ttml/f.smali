.class public final Lcom/apple/android/music/ttml/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static e:LBa/M;


# instance fields
.field public final a:Ljava/lang/String;

.field public b:Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

.field public final c:Ljava/util/ArrayList;

.field public d:Lcom/apple/android/music/ttml/g;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/apple/android/music/ttml/f;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/ttml/f;->a:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/ttml/f;->c:Ljava/util/ArrayList;

    .line 18
    .line 19
    return-void
.end method

.method public static f(Ljava/lang/String;JJLS/M0;)Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_7

    .line 2
    .line 3
    new-instance v0, Ljava/io/File;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_6

    .line 13
    .line 14
    sget-object p0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 15
    .line 16
    invoke-static {v0, p0}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p5, p0}, LS/M0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p0}, Lx9/a2;->a(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 33
    .line 34
    .line 35
    move-result-object p5

    .line 36
    if-eqz p5, :cond_0

    .line 37
    .line 38
    invoke-virtual {p5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTtmlLocalizations()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p5

    .line 42
    if-nez p5, :cond_2

    .line 43
    .line 44
    :cond_0
    if-eqz p0, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 47
    .line 48
    .line 49
    move-result-object p5

    .line 50
    if-eqz p5, :cond_1

    .line 51
    .line 52
    invoke-virtual {p5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTtml()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p5

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/4 p5, 0x0

    .line 58
    :goto_0
    if-eqz p5, :cond_5

    .line 59
    .line 60
    :cond_2
    new-instance v0, Lcom/apple/android/music/ttml/javanative/TTMLParser$TTMLParserNative;

    .line 61
    .line 62
    invoke-direct {v0}, Lcom/apple/android/music/ttml/javanative/TTMLParser$TTMLParserNative;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p5}, Lcom/apple/android/music/ttml/javanative/TTMLParser$TTMLParserNative;->songInfoFromTTML(Ljava/lang/String;)Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 66
    .line 67
    .line 68
    move-result-object p5

    .line 69
    invoke-virtual {p5}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setAdamId(J)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p5}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1, p3, p4}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setQueueId(J)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p5}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-eqz p0, :cond_3

    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    if-eqz p0, :cond_3

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-eqz p0, :cond_3

    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlayParams;->getId()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    if-nez p0, :cond_4

    .line 106
    .line 107
    :cond_3
    const-string p0, ""

    .line 108
    .line 109
    :cond_4
    invoke-virtual {p1, p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setLyricsId(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    return-object p5

    .line 113
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 114
    .line 115
    const-string p1, "TTML Not found in lyrics entity!"

    .line 116
    .line 117
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p0

    .line 121
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 122
    .line 123
    const-string p1, "TTML Not found from file!"

    .line 124
    .line 125
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p0

    .line 129
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 130
    .line 131
    const-string p1, "Lyrics file path cannot be null."

    .line 132
    .line 133
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw p0
.end method


# virtual methods
.method public final a()Lcom/apple/android/music/ttml/SongInfoTimeProcessor;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/ttml/f;->b:Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/android/music/ttml/SongInfoTimeProcessor;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/ttml/f;->b:Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/ttml/f;->b:Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 17
    .line 18
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-object v0

    .line 23
    :goto_1
    monitor-exit p0

    .line 24
    throw v0
.end method

.method public final b()Lcom/apple/android/music/ttml/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/ttml/f;->d:Lcom/apple/android/music/ttml/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/ttml/g;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/ttml/g;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/ttml/f;->d:Lcom/apple/android/music/ttml/g;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/ttml/f;->d:Lcom/apple/android/music/ttml/g;

    .line 13
    .line 14
    return-object p0
.end method

.method public final c(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;JLcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;)J
    .locals 2

    .line 1
    const-string v0, "songInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "lineCallback"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "wordCallback"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "bgWordCallback"

    .line 17
    .line 18
    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "prWordCallback"

    .line 22
    .line 23
    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "prBgWordCallback"

    .line 27
    .line 28
    invoke-static {p8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    move-object v0, p0

    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/f;->a()Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    move-object v1, p4

    .line 37
    new-instance p4, Lcom/apple/android/music/ttml/a;

    .line 38
    .line 39
    invoke-direct {p4, v0, v1}, Lcom/apple/android/music/ttml/a;-><init>(Lcom/apple/android/music/ttml/f;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;)V

    .line 40
    .line 41
    .line 42
    move-object v0, p5

    .line 43
    new-instance p5, Lcom/apple/android/music/ttml/b;

    .line 44
    .line 45
    invoke-direct {p5, v0}, Lcom/apple/android/music/ttml/b;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;)V

    .line 46
    .line 47
    .line 48
    move-object v0, p6

    .line 49
    new-instance p6, Lcom/apple/android/music/social/fragments/p;

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    invoke-direct {p6, v0, v1}, Lcom/apple/android/music/social/fragments/p;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    move-object v0, p7

    .line 56
    new-instance p7, Lcom/apple/android/music/ttml/c;

    .line 57
    .line 58
    invoke-direct {p7, v0}, Lcom/apple/android/music/ttml/c;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;)V

    .line 59
    .line 60
    .line 61
    move-object v0, p8

    .line 62
    new-instance p8, Lcom/apple/android/music/ttml/d;

    .line 63
    .line 64
    invoke-direct {p8, v0}, Lcom/apple/android/music/ttml/d;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual/range {p0 .. p8}, Lcom/apple/android/music/ttml/SongInfoTimeProcessor;->processEvents(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;JLoi/q;Loi/q;Loi/q;Loi/q;Loi/q;)J

    .line 68
    .line 69
    .line 70
    move-result-wide p0

    .line 71
    sub-long/2addr p0, p2

    .line 72
    return-wide p0
.end method

.method public final d(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;)J
    .locals 10

    .line 1
    const-string v0, "songInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "lineCallback"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "wordCallback"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "bgWordCallback"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "prWordCallback"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "prBgWordCallback"

    .line 27
    .line 28
    move-object/from16 v9, p6

    .line 29
    .line 30
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lcom/apple/android/music/ttml/f;->e:LBa/M;

    .line 34
    .line 35
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, LBa/M;->invoke()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/lang/Number;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    const/16 v2, 0x3e8

    .line 49
    .line 50
    int-to-long v2, v2

    .line 51
    div-long v3, v0, v2

    .line 52
    .line 53
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 54
    .line 55
    invoke-static {v0}, Ljava/text/NumberFormat;->getNumberInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0, v3, v4}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-object v1, p0

    .line 63
    move-object v2, p1

    .line 64
    move-object v5, p2

    .line 65
    move-object v6, p3

    .line 66
    move-object v7, p4

    .line 67
    move-object v8, p5

    .line 68
    invoke-virtual/range {v1 .. v9}, Lcom/apple/android/music/ttml/f;->c(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;JLcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;)J

    .line 69
    .line 70
    .line 71
    move-result-wide p0

    .line 72
    return-wide p0
.end method

.method public final e(J[Ljava/lang/String;J[Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;
    .locals 4

    .line 1
    instance-of v0, p7, Lcom/apple/android/music/ttml/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p7

    .line 6
    check-cast v0, Lcom/apple/android/music/ttml/e;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/ttml/e;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/ttml/e;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/ttml/e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p7}, Lcom/apple/android/music/ttml/e;-><init>(Lcom/apple/android/music/ttml/f;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/ttml/e;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/ttml/e;->e:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-wide p4, v0, Lcom/apple/android/music/ttml/e;->b:J

    .line 37
    .line 38
    iget-wide p1, v0, Lcom/apple/android/music/ttml/e;->a:J

    .line 39
    .line 40
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iput-wide p1, v0, Lcom/apple/android/music/ttml/e;->a:J

    .line 64
    .line 65
    iput-wide p4, v0, Lcom/apple/android/music/ttml/e;->b:J

    .line 66
    .line 67
    iput v2, v0, Lcom/apple/android/music/ttml/e;->e:I

    .line 68
    .line 69
    check-cast p0, Lw9/Q;

    .line 70
    .line 71
    invoke-virtual {p0, v1, p3, p6, v0}, Lw9/Q;->D0(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-ne p0, p7, :cond_3

    .line 76
    .line 77
    return-object p7

    .line 78
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 79
    .line 80
    new-instance p3, Lkotlin/jvm/internal/F;

    .line 81
    .line 82
    invoke-direct {p3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 83
    .line 84
    .line 85
    const/4 p6, 0x0

    .line 86
    if-eqz p0, :cond_4

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 89
    .line 90
    .line 91
    move-result-object p7

    .line 92
    if-eqz p7, :cond_4

    .line 93
    .line 94
    invoke-static {p7}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p7

    .line 98
    check-cast p7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    if-eqz p7, :cond_4

    .line 101
    .line 102
    invoke-virtual {p7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 103
    .line 104
    .line 105
    move-result-object p7

    .line 106
    if-eqz p7, :cond_4

    .line 107
    .line 108
    invoke-virtual {p7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTtmlLocalizations()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p7

    .line 112
    if-nez p7, :cond_6

    .line 113
    .line 114
    :cond_4
    if-eqz p0, :cond_5

    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 117
    .line 118
    .line 119
    move-result-object p7

    .line 120
    if-eqz p7, :cond_5

    .line 121
    .line 122
    invoke-static {p7}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p7

    .line 126
    check-cast p7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 127
    .line 128
    if-eqz p7, :cond_5

    .line 129
    .line 130
    invoke-virtual {p7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 131
    .line 132
    .line 133
    move-result-object p7

    .line 134
    if-eqz p7, :cond_5

    .line 135
    .line 136
    invoke-virtual {p7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTtml()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p7

    .line 140
    goto :goto_2

    .line 141
    :cond_5
    move-object p7, p6

    .line 142
    :goto_2
    if-eqz p7, :cond_a

    .line 143
    .line 144
    :cond_6
    iput-object p7, p3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 145
    .line 146
    new-instance p7, Lcom/apple/android/music/ttml/javanative/TTMLParser$TTMLParserNative;

    .line 147
    .line 148
    invoke-direct {p7}, Lcom/apple/android/music/ttml/javanative/TTMLParser$TTMLParserNative;-><init>()V

    .line 149
    .line 150
    .line 151
    iget-object p3, p3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast p3, Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {p7, p3}, Lcom/apple/android/music/ttml/javanative/TTMLParser$TTMLParserNative;->songInfoFromTTML(Ljava/lang/String;)Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    invoke-virtual {p3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 160
    .line 161
    .line 162
    move-result-object p7

    .line 163
    invoke-virtual {p7, p1, p2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setAdamId(J)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p1, p4, p5}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setQueueId(J)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    if-eqz p0, :cond_7

    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    if-eqz p2, :cond_7

    .line 184
    .line 185
    const/4 p4, 0x0

    .line 186
    invoke-static {p4, p2}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 191
    .line 192
    if-eqz p2, :cond_7

    .line 193
    .line 194
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    if-eqz p2, :cond_7

    .line 199
    .line 200
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    if-eqz p2, :cond_7

    .line 205
    .line 206
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/PlayParams;->getId()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    if-nez p2, :cond_8

    .line 211
    .line 212
    :cond_7
    const-string p2, ""

    .line 213
    .line 214
    :cond_8
    invoke-virtual {p1, p2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setLyricsId(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    if-eqz p0, :cond_9

    .line 218
    .line 219
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    if-eqz p0, :cond_9

    .line 224
    .line 225
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    move-object p6, p0

    .line 230
    check-cast p6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 231
    .line 232
    :cond_9
    new-instance p0, Lkotlin/Pair;

    .line 233
    .line 234
    invoke-direct {p0, p3, p6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    return-object p0

    .line 238
    :cond_a
    new-instance p0, Ljava/lang/RuntimeException;

    .line 239
    .line 240
    const-string p1, "TTML Not found!"

    .line 241
    .line 242
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw p0
.end method

.method public final finalize()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/ttml/f;->b:Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "Make sure to call release() on the LyricsController instance!"

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method
