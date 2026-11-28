.class public interface abstract Landroidx/media3/exoplayer/drm/p;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/p$a;,
        Landroidx/media3/exoplayer/drm/p$b;
    }
.end annotation


# virtual methods
.method public abstract a([B)V
.end method

.method public b([B[BLjava/util/List;ILjava/util/HashMap;)Landroidx/media3/exoplayer/drm/p$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B[B",
            "Ljava/util/List<",
            "Lz3/p$b;",
            ">;I",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/media3/exoplayer/drm/p$a;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/media/NotProvisionedException;
        }
    .end annotation

    .line 1
    new-instance p0, Landroidx/media3/exoplayer/drm/p$a;

    .line 2
    .line 3
    const/high16 p1, -0x80000000

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    invoke-direct {p0, p1, p2, p2, p2}, Landroidx/media3/exoplayer/drm/p$a;-><init>(ILjava/lang/String;Ljava/util/List;[B)V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public c([BLJ3/R0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract closeSession([B)V
.end method

.method public abstract d()[B
.end method

.method public abstract e(Landroidx/media3/exoplayer/drm/b$a;)V
.end method

.method public abstract f()I
.end method

.method public g()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public abstract getPropertyString(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public abstract getProvisionRequest()Landroidx/media3/exoplayer/drm/p$b;
.end method

.method public abstract h([B)LH3/b;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/media/MediaCryptoException;
        }
    .end annotation
.end method

.method public i()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public abstract j(Ljava/lang/String;[B)Z
.end method

.method public abstract openSession()[B
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/media/MediaDrmException;
        }
    .end annotation
.end method

.method public abstract provideKeyResponse([B[B)[B
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/media/NotProvisionedException;,
            Landroid/media/DeniedByServerException;
        }
    .end annotation
.end method

.method public abstract provideProvisionResponse([B)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/media/DeniedByServerException;
        }
    .end annotation
.end method

.method public abstract queryKeyStatus([B)Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract release()V
.end method

.method public abstract restoreKeys([B[B)V
.end method
