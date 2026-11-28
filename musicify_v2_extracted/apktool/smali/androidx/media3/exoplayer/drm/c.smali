.class public final synthetic Landroidx/media3/exoplayer/drm/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/drm/b$d;

.field public final synthetic b:Lz3/r;

.field public final synthetic c:[B


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/drm/b$d;Lz3/r;[B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/c;->a:Landroidx/media3/exoplayer/drm/b$d;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/drm/c;->b:Lz3/r;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/drm/c;->c:[B

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "acquire() IN prepareCallsCount: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/c;->a:Landroidx/media3/exoplayer/drm/b$d;

    .line 9
    .line 10
    iget-object v2, v1, Landroidx/media3/exoplayer/drm/b$d;->d:Landroidx/media3/exoplayer/drm/b;

    .line 11
    .line 12
    iget v3, v2, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 13
    .line 14
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v3, " isReleased: "

    .line 18
    .line 19
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-boolean v3, v1, Landroidx/media3/exoplayer/drm/b$d;->c:Z

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget v0, v2, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-boolean v0, v1, Landroidx/media3/exoplayer/drm/b$d;->c:Z

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object v3, v2, Landroidx/media3/exoplayer/drm/b;->t:Landroid/os/Looper;

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    iget-object v5, p0, Landroidx/media3/exoplayer/drm/c;->b:Lz3/r;

    .line 49
    .line 50
    iget-object v7, p0, Landroidx/media3/exoplayer/drm/c;->c:[B

    .line 51
    .line 52
    iget-object v4, v1, Landroidx/media3/exoplayer/drm/b$d;->a:Landroidx/media3/exoplayer/drm/j$a;

    .line 53
    .line 54
    const/4 v6, 0x0

    .line 55
    invoke-virtual/range {v2 .. v7}, Landroidx/media3/exoplayer/drm/b;->e(Landroid/os/Looper;Landroidx/media3/exoplayer/drm/j$a;Lz3/r;Z[B)Landroidx/media3/exoplayer/drm/f;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    iput-object p0, v1, Landroidx/media3/exoplayer/drm/b$d;->b:Landroidx/media3/exoplayer/drm/f;

    .line 60
    .line 61
    iget-object p0, v2, Landroidx/media3/exoplayer/drm/b;->n:Ljava/util/Set;

    .line 62
    .line 63
    invoke-interface {p0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    const-string p0, "acquire() OUT"

    .line 67
    .line 68
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    :goto_0
    return-void
.end method
