.class public final Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/drm/x;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->createManager(Lz3/w$e;)Landroidx/media3/exoplayer/drm/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "com/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1",
        "Landroidx/media3/exoplayer/drm/x;",
        "Ljava/util/UUID;",
        "uuid",
        "Landroidx/media3/exoplayer/drm/p$b;",
        "request",
        "Landroidx/media3/exoplayer/drm/x$a;",
        "executeProvisionRequest",
        "(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$b;)Landroidx/media3/exoplayer/drm/x$a;",
        "Landroidx/media3/exoplayer/drm/p$a;",
        "executeKeyRequest",
        "(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$a;)Landroidx/media3/exoplayer/drm/x$a;",
        "executeLicenseKeyRequest",
        "executeCertRequest",
        "(Ljava/util/UUID;)Landroidx/media3/exoplayer/drm/x$a;",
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


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1;->this$0:Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public executeCertRequest(Ljava/util/UUID;)Landroidx/media3/exoplayer/drm/x$a;
    .locals 1

    .line 1
    const-string v0, "uuid"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1;->this$0:Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->access$getCertManager$p(Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;)Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1;->this$0:Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;

    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->access$getMediaItem$p(Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;)Lz3/w;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;->Widevine:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;

    .line 21
    .line 22
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->fetchCertificate(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)[B

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    array-length p1, p0

    .line 27
    new-instance p1, Landroidx/media3/exoplayer/drm/x$a;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/drm/x$a;-><init>([B)V

    .line 30
    .line 31
    .line 32
    return-object p1

    .line 33
    :cond_0
    const-string p0, "mediaItem"

    .line 34
    .line 35
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    throw p0
.end method

.method public executeKeyRequest(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$a;)Landroidx/media3/exoplayer/drm/x$a;
    .locals 0

    .line 1
    const-string p0, "uuid"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "request"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Landroidx/media3/exoplayer/drm/x$a$a;

    .line 12
    .line 13
    sget-object p1, LC3/d0;->f:[B

    .line 14
    .line 15
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/x$a$a;-><init>([B)V

    .line 16
    .line 17
    .line 18
    sget-object p1, Landroidx/media3/exoplayer/drm/e;->i:Landroidx/media3/exoplayer/drm/e;

    .line 19
    .line 20
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/x$a$a;->c:Landroidx/media3/exoplayer/drm/e;

    .line 21
    .line 22
    new-instance p1, Landroidx/media3/exoplayer/drm/x$a;

    .line 23
    .line 24
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/drm/x$a;-><init>(Landroidx/media3/exoplayer/drm/x$a$a;)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method public executeLicenseKeyRequest(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$a;)Landroidx/media3/exoplayer/drm/x$a;
    .locals 1

    .line 1
    const-string v0, "uuid"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "request"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p2, Landroidx/media3/exoplayer/drm/p$a;->a:[B

    .line 12
    .line 13
    const/4 p2, 0x2

    .line 14
    invoke-static {p1, p2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1;->this$0:Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;

    .line 18
    .line 19
    invoke-static {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->access$getCallback$p(Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;)Loi/l;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string p2, "getData(...)"

    .line 24
    .line 25
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    new-instance p0, Landroidx/media3/exoplayer/drm/x$a$a;

    .line 32
    .line 33
    sget-object p1, LC3/d0;->f:[B

    .line 34
    .line 35
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/x$a$a;-><init>([B)V

    .line 36
    .line 37
    .line 38
    sget-object p1, Landroidx/media3/exoplayer/drm/e;->i:Landroidx/media3/exoplayer/drm/e;

    .line 39
    .line 40
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/x$a$a;->c:Landroidx/media3/exoplayer/drm/e;

    .line 41
    .line 42
    new-instance p1, Landroidx/media3/exoplayer/drm/x$a;

    .line 43
    .line 44
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/drm/x$a;-><init>(Landroidx/media3/exoplayer/drm/x$a$a;)V

    .line 45
    .line 46
    .line 47
    return-object p1
.end method

.method public executeProvisionRequest(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$b;)Landroidx/media3/exoplayer/drm/x$a;
    .locals 1

    .line 1
    const-string v0, "uuid"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "request"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1;->this$0:Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;

    .line 12
    .line 13
    invoke-static {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->access$getProvisioningDelegate(Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;)Landroidx/media3/exoplayer/drm/u;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/drm/u;->executeProvisionRequest(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$b;)Landroidx/media3/exoplayer/drm/x$a;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
