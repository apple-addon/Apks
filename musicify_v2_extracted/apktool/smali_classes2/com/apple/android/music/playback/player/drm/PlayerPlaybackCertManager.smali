.class public final Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;,
        Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$Companion;,
        Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0012\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\n\u0018\u0000 !2\u00020\u0001:\u0002\"!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\r\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010 \u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;",
        "",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;",
        "certType",
        "",
        "getCertFilename",
        "(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;",
        "getPlaybackAssetsDirectory",
        "()Ljava/lang/String;",
        "getCertFilePath",
        "Lz3/w;",
        "mediaItem",
        "getCertUrl",
        "(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;",
        "certUrl",
        "",
        "readCertificateFromRemote",
        "(Ljava/lang/String;)[B",
        "filename",
        "readCertificateFromLocalFile",
        "cert",
        "",
        "writeCertificateToLocalFile",
        "(Ljava/lang/String;[B)V",
        "fetchCertificate",
        "(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)[B",
        "removeCertFile",
        "(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)V",
        "Landroid/content/Context;",
        "Companion",
        "CertType",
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
.field public static final Companion:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$Companion;

.field public static final DEFAULT_FAIRPLAY_CERT_URL:Ljava/lang/String; = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate"

.field public static final DEFAULT_WIDEVINE_CERT_URL:Ljava/lang/String; = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/widevineCert"

.field public static final FAIRPLAY_CERT:Ljava/lang/String; = "fairplay_cert"

.field public static final PLAYBACK_ASSETS_DIRECTORY:Ljava/lang/String; = "playback_assets"

.field public static final TAG:Ljava/lang/String; = "PlayerCertManager"

.field public static final WIDEVINE_CERT:Ljava/lang/String; = "widevine_cert"


# instance fields
.field private final context:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->Companion:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->context:Landroid/content/Context;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic fetchCertificate$default(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;ILjava/lang/Object;)[B
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;->Widevine:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->fetchCertificate(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private final getCertFilePath(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->getPlaybackAssetsDirectory()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->getCertFilename(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {v0, v1, p0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private final getCertFilename(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p0, p0, p1

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    if-eq p0, p1, :cond_1

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    if-ne p0, p1, :cond_0

    .line 14
    .line 15
    const-string p0, "fairplay_cert"

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Lai/n;

    .line 19
    .line 20
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    const-string p0, "widevine_cert"

    .line 25
    .line 26
    return-object p0
.end method

.method private final getCertUrl(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p0, p0, p2

    .line 8
    .line 9
    const/4 p2, 0x1

    .line 10
    if-eq p0, p2, :cond_3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p0, p2, :cond_2

    .line 14
    .line 15
    iget-object p0, p1, Lz3/w;->d:Lz3/y;

    .line 16
    .line 17
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 18
    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    const-string p1, "fpsCertificateUrl"

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-object p0

    .line 31
    :cond_1
    :goto_0
    const-string p0, "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate"

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    new-instance p0, Lai/n;

    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :cond_3
    iget-object p0, p1, Lz3/w;->d:Lz3/y;

    .line 41
    .line 42
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 43
    .line 44
    if-eqz p0, :cond_5

    .line 45
    .line 46
    const-string p1, "widevineCertificateUrl"

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-nez p0, :cond_4

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_4
    return-object p0

    .line 56
    :cond_5
    :goto_1
    const-string p0, "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/widevineCert"

    .line 57
    .line 58
    return-object p0
.end method

.method private final getPlaybackAssetsDirectory()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p0, "playback_assets"

    .line 21
    .line 22
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method private final readCertificateFromLocalFile(Ljava/lang/String;)[B
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    :try_start_0
    new-instance v1, Lcom/apple/android/music/playback/util/FileUtils;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->context:Landroid/content/Context;

    .line 7
    .line 8
    invoke-direct {v1, v2}, Lcom/apple/android/music/playback/util/FileUtils;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->getPlaybackAssetsDirectory()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v3, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v1, p0}, Lcom/apple/android/music/playback/util/FileUtils;->readFromFile(Ljava/lang/String;)[B

    .line 36
    .line 37
    .line 38
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    return-object p0

    .line 40
    :catch_0
    move-exception p0

    .line 41
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    return-object v0
.end method

.method private final readCertificateFromRemote(Ljava/lang/String;)[B
    .locals 2

    .line 1
    new-instance p0, Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    invoke-direct {p0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    new-array v0, v0, [B

    .line 8
    .line 9
    iput-object v0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$readCertificateFromRemote$1;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$readCertificateFromRemote$1;-><init>(Lkotlin/jvm/internal/F;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LNj/g;->e(Loi/p;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, [B

    .line 23
    .line 24
    return-object p0
.end method

.method private final writeCertificateToLocalFile(Ljava/lang/String;[B)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lcom/apple/android/music/playback/util/FileUtils;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/util/FileUtils;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->getPlaybackAssetsDirectory()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/util/FileUtils;->createDirectoryIfNeeded(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v0, p0, p2}, Lcom/apple/android/music/playback/util/FileUtils;->writeToFile(Ljava/lang/String;[B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catch_0
    move-exception p0

    .line 40
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final declared-synchronized fetchCertificate(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)[B
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "mediaItem"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "certType"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->getCertFilename(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->readCertificateFromLocalFile(Ljava/lang/String;)[B

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    array-length v1, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    move v1, v3

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v1, v2

    .line 31
    :goto_0
    if-nez v1, :cond_1

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-object v0

    .line 35
    :cond_1
    :try_start_1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->getCertUrl(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->readCertificateFromRemote(Ljava/lang/String;)[B

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    array-length v0, p1

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    move v2, v3

    .line 47
    :cond_2
    if-nez v2, :cond_3

    .line 48
    .line 49
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->getCertFilename(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->writeCertificateToLocalFile(Ljava/lang/String;[B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    :goto_1
    monitor-exit p0

    .line 60
    return-object p1

    .line 61
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 62
    throw p1
.end method

.method public final removeCertFile(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)V
    .locals 1

    .line 1
    const-string v0, "certType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->getCertFilePath(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Lcom/apple/android/music/playback/util/FileUtils;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->context:Landroid/content/Context;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/util/FileUtils;-><init>(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/util/FileUtils;->deleteFile(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
