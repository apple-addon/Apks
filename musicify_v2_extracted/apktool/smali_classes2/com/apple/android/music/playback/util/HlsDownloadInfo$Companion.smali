.class public final Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/util/HlsDownloadInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0013\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00060\r\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;",
        "",
        "<init>",
        "()V",
        "Ljava/io/File;",
        "downloadDir",
        "Lcom/apple/android/music/playback/util/HlsDownloadInfo;",
        "hlsDownloadInfo",
        "",
        "serializing",
        "(Ljava/io/File;Lcom/apple/android/music/playback/util/HlsDownloadInfo;)V",
        "deserializing",
        "(Ljava/io/File;)Lcom/apple/android/music/playback/util/HlsDownloadInfo;",
        "Lbk/c;",
        "serializer",
        "()Lbk/c;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "downloadInfoFileName",
        "Lgk/c;",
        "json",
        "Lgk/c;",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final deserializing(Ljava/io/File;)Lcom/apple/android/music/playback/util/HlsDownloadInfo;
    .locals 10

    .line 1
    const-string p0, "downloadDir"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/io/File;

    .line 7
    .line 8
    const-string v0, "download.nfo"

    .line 9
    .line 10
    invoke-direct {p0, p1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    new-instance v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    const-wide/16 v6, 0x0

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    const/16 v8, 0x3f

    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJILkotlin/jvm/internal/g;)V

    .line 32
    .line 33
    .line 34
    return-object v0

    .line 35
    :cond_0
    :try_start_0
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 36
    .line 37
    invoke-static {p0, p1}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 41
    :try_start_1
    invoke-static {}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->access$getJson$cp()Lgk/c;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    sget-object v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->Companion:Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;->serializer()Lbk/c;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p1, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catch_0
    move-exception v0

    .line 62
    move-object p0, v0

    .line 63
    :try_start_2
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    new-instance v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 67
    .line 68
    const/4 v5, 0x0

    .line 69
    const-wide/16 v6, 0x0

    .line 70
    .line 71
    const/16 v8, 0x3f

    .line 72
    .line 73
    const/4 v9, 0x0

    .line 74
    const/4 v1, 0x0

    .line 75
    const/4 v2, 0x0

    .line 76
    const/4 v3, 0x0

    .line 77
    const/4 v4, 0x0

    .line 78
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJILkotlin/jvm/internal/g;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catch_1
    move-exception v0

    .line 83
    move-object p0, v0

    .line 84
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    new-instance v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 88
    .line 89
    const/4 v5, 0x0

    .line 90
    const-wide/16 v6, 0x0

    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    const/4 v2, 0x0

    .line 94
    const/4 v3, 0x0

    .line 95
    const/4 v4, 0x0

    .line 96
    const/16 v8, 0x3f

    .line 97
    .line 98
    const/4 v9, 0x0

    .line 99
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJILkotlin/jvm/internal/g;)V

    .line 100
    .line 101
    .line 102
    :goto_0
    move-object p0, v0

    .line 103
    :goto_1
    return-object p0
.end method

.method public final serializer()Lbk/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lbk/c<",
            "Lcom/apple/android/music/playback/util/HlsDownloadInfo;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/util/HlsDownloadInfo$$serializer;->INSTANCE:Lcom/apple/android/music/playback/util/HlsDownloadInfo$$serializer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serializing(Ljava/io/File;Lcom/apple/android/music/playback/util/HlsDownloadInfo;)V
    .locals 1

    .line 1
    const-string p0, "downloadDir"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "hlsDownloadInfo"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Ljava/io/File;

    .line 12
    .line 13
    const-string v0, "download.nfo"

    .line 14
    .line 15
    invoke-direct {p0, p1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->access$getJson$cp()Lgk/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->Companion:Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;->serializer()Lbk/c;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p1, v0, p2}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p0, p1}, Lli/d;->l(Ljava/io/File;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
