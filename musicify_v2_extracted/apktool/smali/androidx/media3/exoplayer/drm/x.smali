.class public interface abstract Landroidx/media3/exoplayer/drm/x;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/x$a;
    }
.end annotation


# virtual methods
.method public executeCertRequest(Ljava/util/UUID;)Landroidx/media3/exoplayer/drm/x$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/y;
        }
    .end annotation

    .line 1
    new-instance p0, Landroidx/media3/exoplayer/drm/x$a;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    new-array p1, p1, [B

    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/x$a;-><init>([B)V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public executeLicenseKeyRequest(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$a;)Landroidx/media3/exoplayer/drm/x$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/y;
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract executeProvisionRequest(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$b;)Landroidx/media3/exoplayer/drm/x$a;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/y;
        }
    .end annotation
.end method
