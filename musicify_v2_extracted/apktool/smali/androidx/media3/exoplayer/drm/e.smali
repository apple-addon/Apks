.class public final Landroidx/media3/exoplayer/drm/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/e$a;
    }
.end annotation


# static fields
.field public static final i:Landroidx/media3/exoplayer/drm/e;


# instance fields
.field public final a:J

.field public final b:J

.field public final c:[B

.field public final d:J

.field public final e:J

.field public final f:Ljava/lang/String;

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Landroidx/media3/exoplayer/drm/e$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    iput-wide v1, v0, Landroidx/media3/exoplayer/drm/e$a;->a:J

    .line 12
    .line 13
    iput-wide v1, v0, Landroidx/media3/exoplayer/drm/e$a;->b:J

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    iput-object v3, v0, Landroidx/media3/exoplayer/drm/e$a;->c:[B

    .line 17
    .line 18
    iput-wide v1, v0, Landroidx/media3/exoplayer/drm/e$a;->d:J

    .line 19
    .line 20
    const-wide/16 v1, -0x1

    .line 21
    .line 22
    iput-wide v1, v0, Landroidx/media3/exoplayer/drm/e$a;->e:J

    .line 23
    .line 24
    const-string v1, ""

    .line 25
    .line 26
    iput-object v1, v0, Landroidx/media3/exoplayer/drm/e$a;->g:Ljava/lang/String;

    .line 27
    .line 28
    iput-object v1, v0, Landroidx/media3/exoplayer/drm/e$a;->h:Ljava/lang/String;

    .line 29
    .line 30
    iput-object v1, v0, Landroidx/media3/exoplayer/drm/e$a;->f:Ljava/lang/String;

    .line 31
    .line 32
    new-instance v1, Landroidx/media3/exoplayer/drm/e;

    .line 33
    .line 34
    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/drm/e;-><init>(Landroidx/media3/exoplayer/drm/e$a;)V

    .line 35
    .line 36
    .line 37
    sput-object v1, Landroidx/media3/exoplayer/drm/e;->i:Landroidx/media3/exoplayer/drm/e;

    .line 38
    .line 39
    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/drm/e$a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-wide v0, p1, Landroidx/media3/exoplayer/drm/e$a;->a:J

    .line 8
    .line 9
    iput-wide v0, p0, Landroidx/media3/exoplayer/drm/e;->a:J

    .line 10
    .line 11
    iget-wide v0, p1, Landroidx/media3/exoplayer/drm/e$a;->b:J

    .line 12
    .line 13
    iput-wide v0, p0, Landroidx/media3/exoplayer/drm/e;->b:J

    .line 14
    .line 15
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/e$a;->c:[B

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    new-array v0, v0, [B

    .line 22
    .line 23
    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/e;->c:[B

    .line 24
    .line 25
    iget-wide v0, p1, Landroidx/media3/exoplayer/drm/e$a;->d:J

    .line 26
    .line 27
    iput-wide v0, p0, Landroidx/media3/exoplayer/drm/e;->d:J

    .line 28
    .line 29
    iget-wide v0, p1, Landroidx/media3/exoplayer/drm/e$a;->e:J

    .line 30
    .line 31
    iput-wide v0, p0, Landroidx/media3/exoplayer/drm/e;->e:J

    .line 32
    .line 33
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/e$a;->g:Ljava/lang/String;

    .line 34
    .line 35
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/e;->g:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/e$a;->h:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/e;->h:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p1, p1, Landroidx/media3/exoplayer/drm/e$a;->f:Ljava/lang/String;

    .line 42
    .line 43
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/e;->f:Ljava/lang/String;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final a()Landroidx/media3/exoplayer/drm/e$a;
    .locals 3

    .line 1
    new-instance v0, Landroidx/media3/exoplayer/drm/e$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, Landroidx/media3/exoplayer/drm/e;->a:J

    .line 7
    .line 8
    iput-wide v1, v0, Landroidx/media3/exoplayer/drm/e$a;->a:J

    .line 9
    .line 10
    iget-wide v1, p0, Landroidx/media3/exoplayer/drm/e;->b:J

    .line 11
    .line 12
    iput-wide v1, v0, Landroidx/media3/exoplayer/drm/e$a;->b:J

    .line 13
    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/e;->c:[B

    .line 15
    .line 16
    iput-object v1, v0, Landroidx/media3/exoplayer/drm/e$a;->c:[B

    .line 17
    .line 18
    iget-wide v1, p0, Landroidx/media3/exoplayer/drm/e;->d:J

    .line 19
    .line 20
    iput-wide v1, v0, Landroidx/media3/exoplayer/drm/e$a;->d:J

    .line 21
    .line 22
    iget-wide v1, p0, Landroidx/media3/exoplayer/drm/e;->e:J

    .line 23
    .line 24
    iput-wide v1, v0, Landroidx/media3/exoplayer/drm/e$a;->e:J

    .line 25
    .line 26
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/e;->g:Ljava/lang/String;

    .line 27
    .line 28
    iput-object v1, v0, Landroidx/media3/exoplayer/drm/e$a;->g:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/e;->h:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v1, v0, Landroidx/media3/exoplayer/drm/e$a;->h:Ljava/lang/String;

    .line 33
    .line 34
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/e;->f:Ljava/lang/String;

    .line 35
    .line 36
    iput-object p0, v0, Landroidx/media3/exoplayer/drm/e$a;->f:Ljava/lang/String;

    .line 37
    .line 38
    return-object v0
.end method
