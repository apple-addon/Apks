.class public final Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/DataSource;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0012\n\u0002\u0008\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001b\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0012\u0010\u000b\u001a\u00020\u000c2\u0008\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0008\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0008\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\"\u0010\u0016\u001a\u00020\u00172\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;",
        "Lcom/google/android/exoplayer2/upstream/DataSource;",
        "downloadMasterUri",
        "",
        "downloadedAssetUri",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "currentUpstreamDataSource",
        "Lcom/google/android/exoplayer2/upstream/FileDataSource;",
        "dataSpec",
        "Lcom/google/android/exoplayer2/upstream/DataSpec;",
        "open",
        "",
        "isReadingFromNetwork",
        "",
        "getUri",
        "Landroid/net/Uri;",
        "close",
        "",
        "addTransferListener",
        "transferListener",
        "Lcom/google/android/exoplayer2/upstream/TransferListener;",
        "read",
        "",
        "buffer",
        "",
        "offset",
        "readLength",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource$Companion;

.field private static final tag:Ljava/lang/String; = "ManifestLocal"


# instance fields
.field private currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/FileDataSource;

.field private dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

.field private final downloadMasterUri:Ljava/lang/String;

.field private final downloadedAssetUri:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->Companion:Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->downloadMasterUri:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->downloadedAssetUri:Ljava/lang/String;

    .line 7
    .line 8
    new-instance p1, Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 9
    .line 10
    invoke-direct {p1}, Lcom/google/android/exoplayer2/upstream/FileDataSource;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public addTransferListener(Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 0

    .line 1
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/upstream/FileDataSource;->close()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 12
    .line 13
    const-string v0, "DataSpec is null when close"

    .line 14
    .line 15
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0
.end method

.method public getUri()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public isReadingFromNetwork()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/upstream/FileDataSource;->isReadingFromNetwork()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J
    .locals 11

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "toString(...)"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->downloadMasterUri:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->downloadedAssetUri:Ljava/lang/String;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    new-instance v1, Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 35
    .line 36
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    iget-wide v3, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->absoluteStreamPosition:J

    .line 41
    .line 42
    iget-wide v5, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 43
    .line 44
    iget-wide v7, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->length:J

    .line 45
    .line 46
    iget-object v9, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 47
    .line 48
    iget v10, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->flags:I

    .line 49
    .line 50
    invoke-direct/range {v1 .. v10}, Lcom/google/android/exoplayer2/upstream/DataSpec;-><init>(Landroid/net/Uri;JJJLjava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 57
    .line 58
    :goto_0
    new-instance p1, Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 59
    .line 60
    invoke-direct {p1}, Lcom/google/android/exoplayer2/upstream/FileDataSource;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 64
    .line 65
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 66
    .line 67
    invoke-virtual {p1, p0}, Lcom/google/android/exoplayer2/upstream/FileDataSource;->open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J

    .line 68
    .line 69
    .line 70
    move-result-wide p0

    .line 71
    return-wide p0

    .line 72
    :cond_2
    new-instance p0, Ljava/io/IOException;

    .line 73
    .line 74
    const-string p1, "DataSpec is null when opening"

    .line 75
    .line 76
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p0
.end method

.method public read([BII)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/exoplayer2/upstream/FileDataSource;->read([BII)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
