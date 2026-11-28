.class public interface abstract Landroidx/media3/exoplayer/ExoPlayer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/ExoPlayer$b;,
        Landroidx/media3/exoplayer/ExoPlayer$c;,
        Landroidx/media3/exoplayer/ExoPlayer$a;
    }
.end annotation


# virtual methods
.method public abstract a()LI3/k;
.end method

.method public bridge synthetic a()Lz3/D;
    .locals 0

    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/ExoPlayer;->a()LI3/k;

    move-result-object p0

    return-object p0
.end method

.method public abstract isScrubbingModeEnabled()Z
.end method

.method public abstract release()V
.end method

.method public abstract setImageOutput(Landroidx/media3/exoplayer/image/ImageOutput;)V
.end method

.method public abstract setScrubbingModeEnabled(Z)V
.end method
