.class public final LI3/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI3/c0;


# instance fields
.field public final a:LC3/Q;

.field public b:Z

.field public c:J

.field public d:J

.field public e:Lz3/E;


# direct methods
.method public constructor <init>(LC3/Q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/B0;->a:LC3/Q;

    .line 5
    .line 6
    sget-object p1, Lz3/E;->d:Lz3/E;

    .line 7
    .line 8
    iput-object p1, p0, LI3/B0;->e:Lz3/E;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LI3/B0;->c:J

    .line 2
    .line 3
    iget-boolean p1, p0, LI3/B0;->b:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LI3/B0;->a:LC3/Q;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    iput-wide p1, p0, LI3/B0;->d:J

    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final b(Lz3/E;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LI3/B0;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LI3/B0;->getPositionUs()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, v0, v1}, LI3/B0;->a(J)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iput-object p1, p0, LI3/B0;->e:Lz3/E;

    .line 13
    .line 14
    return-void
.end method

.method public final getPlaybackParameters()Lz3/E;
    .locals 0

    .line 1
    iget-object p0, p0, LI3/B0;->e:Lz3/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPositionUs()J
    .locals 6

    .line 1
    iget-wide v0, p0, LI3/B0;->c:J

    .line 2
    .line 3
    iget-boolean v2, p0, LI3/B0;->b:Z

    .line 4
    .line 5
    if-eqz v2, :cond_1

    .line 6
    .line 7
    iget-object v2, p0, LI3/B0;->a:LC3/Q;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    iget-wide v4, p0, LI3/B0;->d:J

    .line 17
    .line 18
    sub-long/2addr v2, v4

    .line 19
    iget-object p0, p0, LI3/B0;->e:Lz3/E;

    .line 20
    .line 21
    iget v4, p0, Lz3/E;->a:F

    .line 22
    .line 23
    const/high16 v5, 0x3f800000    # 1.0f

    .line 24
    .line 25
    cmpl-float v4, v4, v5

    .line 26
    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    invoke-static {v2, v3}, LC3/d0;->N(J)J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    add-long/2addr v2, v0

    .line 34
    return-wide v2

    .line 35
    :cond_0
    iget p0, p0, Lz3/E;->c:I

    .line 36
    .line 37
    int-to-long v4, p0

    .line 38
    mul-long/2addr v2, v4

    .line 39
    add-long/2addr v2, v0

    .line 40
    return-wide v2

    .line 41
    :cond_1
    return-wide v0
.end method
