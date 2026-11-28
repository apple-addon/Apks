.class public final synthetic Landroidx/media3/exoplayer/drm/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/media/MediaDrm$OnEventListener;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/drm/t;

.field public final synthetic b:Landroidx/media3/exoplayer/drm/b$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/drm/t;Landroidx/media3/exoplayer/drm/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/s;->a:Landroidx/media3/exoplayer/drm/t;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/drm/s;->b:Landroidx/media3/exoplayer/drm/b$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onEvent(Landroid/media/MediaDrm;[BII[B)V
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/s;->a:Landroidx/media3/exoplayer/drm/t;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/s;->b:Landroidx/media3/exoplayer/drm/b$a;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance p1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string p4, "onDrmEvent() sessionId: "

    .line 11
    .line 12
    invoke-direct {p1, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p2}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p4

    .line 19
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p4, " event: "

    .line 23
    .line 24
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/b$a;->a:Landroidx/media3/exoplayer/drm/b;

    .line 38
    .line 39
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/b;->x:Landroidx/media3/exoplayer/drm/b$b;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p3, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 49
    .line 50
    .line 51
    return-void
.end method
