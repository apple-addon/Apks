.class public final LR3/F$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/J;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final a:I

.field public final synthetic b:LR3/F;


# direct methods
.method public constructor <init>(LR3/F;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/F$c;->b:LR3/F;

    .line 5
    .line 6
    iput p2, p0, LR3/F$c;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LI3/b0;LH3/f;I)I
    .locals 4

    .line 1
    iget-object v0, p0, LR3/F$c;->b:LR3/F;

    .line 2
    .line 3
    invoke-virtual {v0}, LR3/F;->v()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, -0x3

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    iget p0, p0, LR3/F$c;->a:I

    .line 12
    .line 13
    invoke-virtual {v0, p0}, LR3/F;->q(I)V

    .line 14
    .line 15
    .line 16
    iget-object v1, v0, LR3/F;->X:[LR3/I;

    .line 17
    .line 18
    aget-object v1, v1, p0

    .line 19
    .line 20
    iget-boolean v3, v0, LR3/F;->s0:Z

    .line 21
    .line 22
    invoke-virtual {v1, p1, p2, p3, v3}, LR3/I;->x(LI3/b0;LH3/f;IZ)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-ne p1, v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, p0}, LR3/F;->r(I)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return p1
.end method

.method public final isReady()Z
    .locals 2

    .line 1
    iget-object v0, p0, LR3/F$c;->b:LR3/F;

    .line 2
    .line 3
    invoke-virtual {v0}, LR3/F;->v()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, LR3/F;->X:[LR3/I;

    .line 10
    .line 11
    iget p0, p0, LR3/F$c;->a:I

    .line 12
    .line 13
    aget-object p0, v1, p0

    .line 14
    .line 15
    iget-boolean v0, v0, LR3/F;->s0:Z

    .line 16
    .line 17
    invoke-virtual {p0, v0}, LR3/I;->t(Z)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final maybeThrowError()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR3/F$c;->b:LR3/F;

    .line 2
    .line 3
    iget-object v1, v0, LR3/F;->X:[LR3/I;

    .line 4
    .line 5
    iget p0, p0, LR3/F$c;->a:I

    .line 6
    .line 7
    aget-object p0, v1, p0

    .line 8
    .line 9
    iget-object v1, p0, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eq v1, v2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p0, p0, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 22
    .line 23
    invoke-interface {p0}, Landroidx/media3/exoplayer/drm/f;->getError()Landroidx/media3/exoplayer/drm/f$a;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    :goto_0
    iget-object p0, v0, LR3/F;->d:LV3/i;

    .line 32
    .line 33
    iget v1, v0, LR3/F;->h0:I

    .line 34
    .line 35
    invoke-interface {p0, v1}, LV3/i;->getMinimumLoadableRetryCount(I)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    iget-object v0, v0, LR3/F;->y:LV3/j;

    .line 40
    .line 41
    iget-object v1, v0, LV3/j;->c:Ljava/io/IOException;

    .line 42
    .line 43
    if-nez v1, :cond_5

    .line 44
    .line 45
    iget-object v0, v0, LV3/j;->b:LV3/j$c;

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    const/high16 v1, -0x80000000

    .line 50
    .line 51
    if-ne p0, v1, :cond_2

    .line 52
    .line 53
    iget p0, v0, LV3/j$c;->a:I

    .line 54
    .line 55
    :cond_2
    iget-object v1, v0, LV3/j$c;->e:Ljava/io/IOException;

    .line 56
    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    iget v0, v0, LV3/j$c;->f:I

    .line 60
    .line 61
    if-gt v0, p0, :cond_3

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    throw v1

    .line 65
    :cond_4
    :goto_1
    return-void

    .line 66
    :cond_5
    throw v1
.end method

.method public final skipData(J)I
    .locals 3

    .line 1
    iget-object v0, p0, LR3/F$c;->b:LR3/F;

    .line 2
    .line 3
    invoke-virtual {v0}, LR3/F;->v()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    iget p0, p0, LR3/F$c;->a:I

    .line 12
    .line 13
    invoke-virtual {v0, p0}, LR3/F;->q(I)V

    .line 14
    .line 15
    .line 16
    iget-object v1, v0, LR3/F;->X:[LR3/I;

    .line 17
    .line 18
    aget-object v1, v1, p0

    .line 19
    .line 20
    iget-boolean v2, v0, LR3/F;->s0:Z

    .line 21
    .line 22
    invoke-virtual {v1, p1, p2, v2}, LR3/I;->r(JZ)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {v1, p1}, LR3/I;->C(I)V

    .line 27
    .line 28
    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, p0}, LR3/F;->r(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return p1
.end method
