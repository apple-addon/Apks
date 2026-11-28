.class public final LR3/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/u;
.implements LZ3/p;
.implements LV3/j$a;
.implements LV3/j$e;
.implements LR3/I$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/F$d;,
        LR3/F$a;,
        LR3/F$e;,
        LR3/F$c;,
        LR3/F$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LR3/u;",
        "LZ3/p;",
        "LV3/j$a<",
        "LR3/F$b;",
        ">;",
        "LV3/j$e;",
        "LR3/I$c;"
    }
.end annotation


# static fields
.field public static final u0:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final v0:Lz3/r;


# instance fields
.field public final H:LR3/c;

.field public final L:LC3/n;

.field public final M:LR3/C;

.field public final Q:LR3/D;

.field public final T:Landroid/os/Handler;

.field public U:LR3/u$a;

.field public V:Lm4/b;

.field public W:[LR3/F$a;

.field public X:[LR3/I;

.field public Y:[LR3/F$d;

.field public Z:Z

.field public final a:Landroid/net/Uri;

.field public a0:Z

.field public final b:LF3/f;

.field public b0:Z

.field public final c:Landroidx/media3/exoplayer/drm/k;

.field public c0:Z

.field public final d:LV3/i;

.field public d0:LR3/F$e;

.field public final e:LR3/z$a;

.field public e0:LZ3/F;

.field public final f:Landroidx/media3/exoplayer/drm/j$a;

.field public f0:J

.field public final g:LR3/G;

.field public g0:Z

.field public final h:LV3/b;

.field public h0:I

.field public final i0:J

.field public final j:Ljava/lang/String;

.field public j0:Z

.field public final k:J

.field public k0:Z

.field public final l:Lz3/r;

.field public l0:Z

.field public m0:I

.field public n0:Z

.field public o0:J

.field public p0:J

.field public q0:Z

.field public r0:I

.field public s0:Z

.field public t0:Z

.field public final x:J

.field public final y:LV3/j;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Icy-MetaData"

    .line 7
    .line 8
    const-string v2, "1"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, LR3/F;->u0:Ljava/util/Map;

    .line 18
    .line 19
    new-instance v0, Lz3/r$a;

    .line 20
    .line 21
    invoke-direct {v0}, Lz3/r$a;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v1, "icy"

    .line 25
    .line 26
    iput-object v1, v0, Lz3/r$a;->a:Ljava/lang/String;

    .line 27
    .line 28
    const-string v1, "application/x-icy"

    .line 29
    .line 30
    invoke-static {v1}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iput-object v1, v0, Lz3/r$a;->n:Ljava/lang/String;

    .line 35
    .line 36
    new-instance v1, Lz3/r;

    .line 37
    .line 38
    invoke-direct {v1, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 39
    .line 40
    .line 41
    sput-object v1, LR3/F;->v0:Lz3/r;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(Landroid/net/Uri;LF3/f;LR3/c;Landroidx/media3/exoplayer/drm/k;Landroidx/media3/exoplayer/drm/j$a;LV3/i;LR3/z$a;LR3/G;LV3/b;Ljava/lang/String;ILz3/r;JLW3/a;)V
    .locals 1

    .line 1
    move-object/from16 v0, p15

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LR3/F;->a:Landroid/net/Uri;

    .line 7
    .line 8
    iput-object p2, p0, LR3/F;->b:LF3/f;

    .line 9
    .line 10
    iput-object p4, p0, LR3/F;->c:Landroidx/media3/exoplayer/drm/k;

    .line 11
    .line 12
    iput-object p5, p0, LR3/F;->f:Landroidx/media3/exoplayer/drm/j$a;

    .line 13
    .line 14
    iput-object p6, p0, LR3/F;->d:LV3/i;

    .line 15
    .line 16
    iput-object p7, p0, LR3/F;->e:LR3/z$a;

    .line 17
    .line 18
    iput-object p8, p0, LR3/F;->g:LR3/G;

    .line 19
    .line 20
    iput-object p9, p0, LR3/F;->h:LV3/b;

    .line 21
    .line 22
    iput-object p10, p0, LR3/F;->j:Ljava/lang/String;

    .line 23
    .line 24
    int-to-long p1, p11

    .line 25
    iput-wide p1, p0, LR3/F;->k:J

    .line 26
    .line 27
    iput-object p12, p0, LR3/F;->l:Lz3/r;

    .line 28
    .line 29
    const-wide/high16 p1, -0x8000000000000000L

    .line 30
    .line 31
    iput-wide p1, p0, LR3/F;->i0:J

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    new-instance p1, LV3/j;

    .line 36
    .line 37
    invoke-direct {p1, v0}, LV3/j;-><init>(LW3/a;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    new-instance p1, LV3/j;

    .line 42
    .line 43
    const-string p2, "ProgressiveMediaPeriod"

    .line 44
    .line 45
    invoke-direct {p1, p2}, LV3/j;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    iput-object p1, p0, LR3/F;->y:LV3/j;

    .line 49
    .line 50
    iput-object p3, p0, LR3/F;->H:LR3/c;

    .line 51
    .line 52
    iput-wide p13, p0, LR3/F;->x:J

    .line 53
    .line 54
    new-instance p1, LC3/n;

    .line 55
    .line 56
    invoke-direct {p1}, LC3/n;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, LR3/F;->L:LC3/n;

    .line 60
    .line 61
    new-instance p1, LR3/C;

    .line 62
    .line 63
    const/4 p2, 0x0

    .line 64
    invoke-direct {p1, p0, p2}, LR3/C;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, LR3/F;->M:LR3/C;

    .line 68
    .line 69
    new-instance p1, LR3/D;

    .line 70
    .line 71
    invoke-direct {p1, p0, p2}, LR3/D;-><init>(Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, LR3/F;->Q:LR3/D;

    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    invoke-static {p1}, LC3/d0;->p(LX3/i$e;)Landroid/os/Handler;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, LR3/F;->T:Landroid/os/Handler;

    .line 82
    .line 83
    const/4 p1, 0x0

    .line 84
    new-array p2, p1, [LR3/F$d;

    .line 85
    .line 86
    iput-object p2, p0, LR3/F;->Y:[LR3/F$d;

    .line 87
    .line 88
    new-array p2, p1, [LR3/I;

    .line 89
    .line 90
    iput-object p2, p0, LR3/F;->X:[LR3/I;

    .line 91
    .line 92
    new-array p1, p1, [LR3/F$a;

    .line 93
    .line 94
    iput-object p1, p0, LR3/F;->W:[LR3/F$a;

    .line 95
    .line 96
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    iput-wide p1, p0, LR3/F;->p0:J

    .line 102
    .line 103
    const/4 p1, 0x1

    .line 104
    iput p1, p0, LR3/F;->h0:I

    .line 105
    .line 106
    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/f;)Z
    .locals 1

    .line 1
    iget-boolean p1, p0, LR3/F;->s0:Z

    .line 2
    .line 3
    if-nez p1, :cond_4

    .line 4
    .line 5
    iget-object p1, p0, LR3/F;->y:LV3/j;

    .line 6
    .line 7
    iget-object v0, p1, LV3/j;->c:Ljava/io/IOException;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-boolean v0, p0, LR3/F;->q0:Z

    .line 13
    .line 14
    if-nez v0, :cond_4

    .line 15
    .line 16
    iget-boolean v0, p0, LR3/F;->a0:Z

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, LR3/F;->l:Lz3/r;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    :cond_1
    iget v0, p0, LR3/F;->m0:I

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    iget-object v0, p0, LR3/F;->L:LC3/n;

    .line 30
    .line 31
    invoke-virtual {v0}, LC3/n;->d()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p1}, LV3/j;->b()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p0}, LR3/F;->u()V

    .line 42
    .line 43
    .line 44
    const/4 p0, 0x1

    .line 45
    return p0

    .line 46
    :cond_3
    return v0

    .line 47
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 48
    return p0
.end method

.method public final b(LZ3/F;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR3/F;->T:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LJ3/L0;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, v2, p1}, LJ3/L0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final c(LV3/j$d;JJZ)V
    .locals 12

    .line 1
    check-cast p1, LR3/F$b;

    .line 2
    .line 3
    iget-object v0, p1, LR3/F$b;->b:LF3/A;

    .line 4
    .line 5
    new-instance v1, LR3/q;

    .line 6
    .line 7
    iget-object v2, p1, LR3/F$b;->j:LF3/n;

    .line 8
    .line 9
    iget-object v3, v0, LF3/A;->c:Landroid/net/Uri;

    .line 10
    .line 11
    iget-object v4, v0, LF3/A;->d:Ljava/util/Map;

    .line 12
    .line 13
    iget-wide v9, v0, LF3/A;->b:J

    .line 14
    .line 15
    move-wide v5, p2

    .line 16
    move-wide/from16 v7, p4

    .line 17
    .line 18
    invoke-direct/range {v1 .. v10}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LR3/F;->d:LV3/i;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-wide v8, p1, LR3/F$b;->i:J

    .line 27
    .line 28
    iget-wide v10, p0, LR3/F;->f0:J

    .line 29
    .line 30
    move-object v2, v1

    .line 31
    iget-object v1, p0, LR3/F;->e:LR3/z$a;

    .line 32
    .line 33
    const/4 v4, -0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v3, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    invoke-virtual/range {v1 .. v11}, LR3/z$a;->b(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V

    .line 39
    .line 40
    .line 41
    if-nez p6, :cond_1

    .line 42
    .line 43
    iget-object p1, p0, LR3/F;->X:[LR3/I;

    .line 44
    .line 45
    array-length v0, p1

    .line 46
    const/4 v1, 0x0

    .line 47
    move v2, v1

    .line 48
    :goto_0
    if-ge v2, v0, :cond_0

    .line 49
    .line 50
    aget-object v3, p1, v2

    .line 51
    .line 52
    invoke-virtual {v3, v1}, LR3/I;->y(Z)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget p1, p0, LR3/F;->m0:I

    .line 59
    .line 60
    if-lez p1, :cond_1

    .line 61
    .line 62
    iget-object p1, p0, LR3/F;->U:LR3/u$a;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, p0}, LR3/K$a;->c(LR3/K;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    return-void
.end method

.method public final d(LR3/u$a;J)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iput-object p1, p0, LR3/F;->U:LR3/u$a;

    .line 4
    .line 5
    iget-object p1, p0, LR3/F;->l:Lz3/r;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    invoke-virtual {p0, v1, v2}, LR3/F;->track(II)LZ3/M;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-interface {v2, p1}, LZ3/M;->f(Lz3/r;)V

    .line 15
    .line 16
    .line 17
    new-instance p1, LZ3/C;

    .line 18
    .line 19
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    new-array v4, v0, [J

    .line 22
    .line 23
    aput-wide v2, v4, v1

    .line 24
    .line 25
    new-array v0, v0, [J

    .line 26
    .line 27
    aput-wide v2, v0, v1

    .line 28
    .line 29
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    invoke-direct {p1, v1, v2, v4, v0}, LZ3/C;-><init>(J[J[J)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, LR3/F;->t(LZ3/F;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, LR3/F;->endTracks()V

    .line 41
    .line 42
    .line 43
    iput-wide p2, p0, LR3/F;->p0:J

    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    iget-object p1, p0, LR3/F;->L:LC3/n;

    .line 47
    .line 48
    invoke-virtual {p1}, LC3/n;->d()Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, LR3/F;->u()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final discardBuffer(JZ)V
    .locals 5

    .line 1
    iget-boolean v0, p0, LR3/F;->c0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {p0}, LR3/F;->l()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LR3/F;->o()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iget-object v0, p0, LR3/F;->d0:LR3/F$e;

    .line 17
    .line 18
    iget-object v0, v0, LR3/F$e;->c:[Z

    .line 19
    .line 20
    iget-object v1, p0, LR3/F;->X:[LR3/I;

    .line 21
    .line 22
    array-length v1, v1

    .line 23
    const/4 v2, 0x0

    .line 24
    :goto_0
    if-ge v2, v1, :cond_2

    .line 25
    .line 26
    iget-object v3, p0, LR3/F;->X:[LR3/I;

    .line 27
    .line 28
    aget-object v3, v3, v2

    .line 29
    .line 30
    aget-boolean v4, v0, v2

    .line 31
    .line 32
    invoke-virtual {v3, p1, p2, p3, v4}, LR3/I;->i(JZZ)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    :goto_1
    return-void
.end method

.method public final e(LV3/j$d;JJI)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LR3/F$b;

    .line 6
    .line 7
    iget-object v2, v1, LR3/F$b;->b:LF3/A;

    .line 8
    .line 9
    if-nez p6, :cond_0

    .line 10
    .line 11
    new-instance v2, LR3/q;

    .line 12
    .line 13
    iget-object v3, v1, LR3/F$b;->j:LF3/n;

    .line 14
    .line 15
    move-wide/from16 v8, p2

    .line 16
    .line 17
    invoke-direct {v2, v3, v8, v9}, LR3/q;-><init>(LF3/n;J)V

    .line 18
    .line 19
    .line 20
    move-object v6, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-wide/from16 v8, p2

    .line 23
    .line 24
    new-instance v4, LR3/q;

    .line 25
    .line 26
    iget-object v5, v1, LR3/F$b;->j:LF3/n;

    .line 27
    .line 28
    iget-object v6, v2, LF3/A;->c:Landroid/net/Uri;

    .line 29
    .line 30
    iget-object v7, v2, LF3/A;->d:Ljava/util/Map;

    .line 31
    .line 32
    iget-wide v12, v2, LF3/A;->b:J

    .line 33
    .line 34
    move-wide/from16 v10, p4

    .line 35
    .line 36
    invoke-direct/range {v4 .. v13}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 37
    .line 38
    .line 39
    move-object v6, v4

    .line 40
    :goto_0
    iget-wide v12, v1, LR3/F$b;->i:J

    .line 41
    .line 42
    iget-wide v14, v0, LR3/F;->f0:J

    .line 43
    .line 44
    iget-object v5, v0, LR3/F;->e:LR3/z$a;

    .line 45
    .line 46
    const/4 v8, -0x1

    .line 47
    const/4 v9, 0x0

    .line 48
    const/4 v7, 0x1

    .line 49
    const/4 v10, 0x0

    .line 50
    const/4 v11, 0x0

    .line 51
    move/from16 v16, p6

    .line 52
    .line 53
    invoke-virtual/range {v5 .. v16}, LR3/z$a;->e(LR3/q;IILz3/r;ILjava/lang/Object;JJI)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final endTracks()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LR3/F;->Z:Z

    .line 3
    .line 4
    iget-object v0, p0, LR3/F;->T:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object p0, p0, LR3/F;->M:LR3/C;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final f(LV3/j$d;JJ)V
    .locals 13

    .line 1
    check-cast p1, LR3/F$b;

    .line 2
    .line 3
    iget-wide v0, p0, LR3/F;->f0:J

    .line 4
    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v0, v0, v2

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, LR3/F;->e0:LZ3/F;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, v1}, LR3/F;->n(Z)J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    const-wide/high16 v4, -0x8000000000000000L

    .line 24
    .line 25
    cmp-long v0, v2, v4

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    const-wide/16 v2, 0x0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-wide/16 v4, 0x2710

    .line 33
    .line 34
    add-long/2addr v2, v4

    .line 35
    :goto_0
    iput-wide v2, p0, LR3/F;->f0:J

    .line 36
    .line 37
    iget-object v0, p0, LR3/F;->e0:LZ3/F;

    .line 38
    .line 39
    iget-boolean v4, p0, LR3/F;->g0:Z

    .line 40
    .line 41
    iget-object v5, p0, LR3/F;->g:LR3/G;

    .line 42
    .line 43
    invoke-virtual {v5, v2, v3, v0, v4}, LR3/G;->v(JLZ3/F;Z)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v0, p1, LR3/F$b;->b:LF3/A;

    .line 47
    .line 48
    new-instance v2, LR3/q;

    .line 49
    .line 50
    iget-object v3, p1, LR3/F$b;->j:LF3/n;

    .line 51
    .line 52
    iget-object v4, v0, LF3/A;->c:Landroid/net/Uri;

    .line 53
    .line 54
    iget-object v5, v0, LF3/A;->d:Ljava/util/Map;

    .line 55
    .line 56
    iget-wide v10, v0, LF3/A;->b:J

    .line 57
    .line 58
    move-wide v6, p2

    .line 59
    move-wide/from16 v8, p4

    .line 60
    .line 61
    invoke-direct/range {v2 .. v11}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, LR3/F;->d:LV3/i;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    iget-wide v9, p1, LR3/F$b;->i:J

    .line 70
    .line 71
    iget-wide v11, p0, LR3/F;->f0:J

    .line 72
    .line 73
    move-object v3, v2

    .line 74
    iget-object v2, p0, LR3/F;->e:LR3/z$a;

    .line 75
    .line 76
    const/4 v5, -0x1

    .line 77
    const/4 v6, 0x0

    .line 78
    const/4 v4, 0x1

    .line 79
    const/4 v7, 0x0

    .line 80
    const/4 v8, 0x0

    .line 81
    invoke-virtual/range {v2 .. v12}, LR3/z$a;->c(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V

    .line 82
    .line 83
    .line 84
    iput-boolean v1, p0, LR3/F;->s0:Z

    .line 85
    .line 86
    iget-object p1, p0, LR3/F;->U:LR3/u$a;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    invoke-interface {p1, p0}, LR3/K$a;->c(LR3/K;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final g([LU3/q;[Z[LR3/J;[ZJ)J
    .locals 8

    .line 1
    invoke-virtual {p0}, LR3/F;->l()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LR3/F;->d0:LR3/F$e;

    .line 5
    .line 6
    iget-object v1, v0, LR3/F$e;->a:LR3/T;

    .line 7
    .line 8
    iget-object v0, v0, LR3/F$e;->c:[Z

    .line 9
    .line 10
    iget v2, p0, LR3/F;->m0:I

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    array-length v5, p1

    .line 15
    const/4 v6, 0x1

    .line 16
    if-ge v4, v5, :cond_2

    .line 17
    .line 18
    aget-object v5, p3, v4

    .line 19
    .line 20
    if-eqz v5, :cond_1

    .line 21
    .line 22
    aget-object v7, p1, v4

    .line 23
    .line 24
    if-eqz v7, :cond_0

    .line 25
    .line 26
    aget-boolean v7, p2, v4

    .line 27
    .line 28
    if-nez v7, :cond_1

    .line 29
    .line 30
    :cond_0
    check-cast v5, LR3/F$c;

    .line 31
    .line 32
    iget v5, v5, LR3/F$c;->a:I

    .line 33
    .line 34
    aget-boolean v7, v0, v5

    .line 35
    .line 36
    invoke-static {v7}, LF3/m;->y(Z)V

    .line 37
    .line 38
    .line 39
    iget v7, p0, LR3/F;->m0:I

    .line 40
    .line 41
    sub-int/2addr v7, v6

    .line 42
    iput v7, p0, LR3/F;->m0:I

    .line 43
    .line 44
    aput-boolean v3, v0, v5

    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    aput-object v5, p3, v4

    .line 48
    .line 49
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    iget-boolean p2, p0, LR3/F;->j0:Z

    .line 53
    .line 54
    if-eqz p2, :cond_4

    .line 55
    .line 56
    if-nez v2, :cond_3

    .line 57
    .line 58
    :goto_1
    move p2, v6

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    move p2, v3

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    const-wide/16 v4, 0x0

    .line 63
    .line 64
    cmp-long p2, p5, v4

    .line 65
    .line 66
    if-eqz p2, :cond_3

    .line 67
    .line 68
    iget-boolean p2, p0, LR3/F;->c0:Z

    .line 69
    .line 70
    if-nez p2, :cond_3

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :goto_2
    move v2, v3

    .line 74
    :goto_3
    array-length v4, p1

    .line 75
    if-ge v2, v4, :cond_9

    .line 76
    .line 77
    aget-object v4, p3, v2

    .line 78
    .line 79
    if-nez v4, :cond_8

    .line 80
    .line 81
    aget-object v4, p1, v2

    .line 82
    .line 83
    if-eqz v4, :cond_8

    .line 84
    .line 85
    invoke-interface {v4}, LU3/u;->length()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-ne v5, v6, :cond_5

    .line 90
    .line 91
    move v5, v6

    .line 92
    goto :goto_4

    .line 93
    :cond_5
    move v5, v3

    .line 94
    :goto_4
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v4, v3}, LU3/u;->getIndexInTrackGroup(I)I

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-nez v5, :cond_6

    .line 102
    .line 103
    move v5, v6

    .line 104
    goto :goto_5

    .line 105
    :cond_6
    move v5, v3

    .line 106
    :goto_5
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v4}, LU3/u;->getTrackGroup()Lz3/N;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-virtual {v1, v5}, LR3/T;->b(Lz3/N;)I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    aget-boolean v7, v0, v5

    .line 118
    .line 119
    xor-int/2addr v7, v6

    .line 120
    invoke-static {v7}, LF3/m;->y(Z)V

    .line 121
    .line 122
    .line 123
    iget v7, p0, LR3/F;->m0:I

    .line 124
    .line 125
    add-int/2addr v7, v6

    .line 126
    iput v7, p0, LR3/F;->m0:I

    .line 127
    .line 128
    aput-boolean v6, v0, v5

    .line 129
    .line 130
    iget-boolean v7, p0, LR3/F;->l0:Z

    .line 131
    .line 132
    invoke-interface {v4}, LU3/q;->getSelectedFormat()Lz3/r;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    iget-boolean v4, v4, Lz3/r;->u:Z

    .line 137
    .line 138
    or-int/2addr v4, v7

    .line 139
    iput-boolean v4, p0, LR3/F;->l0:Z

    .line 140
    .line 141
    new-instance v4, LR3/F$c;

    .line 142
    .line 143
    invoke-direct {v4, p0, v5}, LR3/F$c;-><init>(LR3/F;I)V

    .line 144
    .line 145
    .line 146
    aput-object v4, p3, v2

    .line 147
    .line 148
    aput-boolean v6, p4, v2

    .line 149
    .line 150
    if-nez p2, :cond_8

    .line 151
    .line 152
    iget-object p2, p0, LR3/F;->X:[LR3/I;

    .line 153
    .line 154
    aget-object p2, p2, v5

    .line 155
    .line 156
    invoke-virtual {p2}, LR3/I;->p()I

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    if-eqz v4, :cond_7

    .line 161
    .line 162
    invoke-virtual {p2, p5, p6, v6}, LR3/I;->A(JZ)Z

    .line 163
    .line 164
    .line 165
    move-result p2

    .line 166
    if-nez p2, :cond_7

    .line 167
    .line 168
    move p2, v6

    .line 169
    goto :goto_6

    .line 170
    :cond_7
    move p2, v3

    .line 171
    :cond_8
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_9
    iget p1, p0, LR3/F;->m0:I

    .line 175
    .line 176
    if-nez p1, :cond_c

    .line 177
    .line 178
    iput-boolean v3, p0, LR3/F;->q0:Z

    .line 179
    .line 180
    iput-boolean v3, p0, LR3/F;->k0:Z

    .line 181
    .line 182
    iput-boolean v3, p0, LR3/F;->l0:Z

    .line 183
    .line 184
    iget-object p1, p0, LR3/F;->y:LV3/j;

    .line 185
    .line 186
    invoke-virtual {p1}, LV3/j;->b()Z

    .line 187
    .line 188
    .line 189
    move-result p2

    .line 190
    if-eqz p2, :cond_b

    .line 191
    .line 192
    iget-object p2, p0, LR3/F;->X:[LR3/I;

    .line 193
    .line 194
    array-length p3, p2

    .line 195
    :goto_7
    if-ge v3, p3, :cond_a

    .line 196
    .line 197
    aget-object p4, p2, v3

    .line 198
    .line 199
    invoke-virtual {p4}, LR3/I;->j()V

    .line 200
    .line 201
    .line 202
    add-int/lit8 v3, v3, 0x1

    .line 203
    .line 204
    goto :goto_7

    .line 205
    :cond_a
    invoke-virtual {p1}, LV3/j;->a()V

    .line 206
    .line 207
    .line 208
    goto :goto_a

    .line 209
    :cond_b
    iput-boolean v3, p0, LR3/F;->s0:Z

    .line 210
    .line 211
    iget-object p1, p0, LR3/F;->X:[LR3/I;

    .line 212
    .line 213
    array-length p2, p1

    .line 214
    move p3, v3

    .line 215
    :goto_8
    if-ge p3, p2, :cond_e

    .line 216
    .line 217
    aget-object p4, p1, p3

    .line 218
    .line 219
    invoke-virtual {p4, v3}, LR3/I;->y(Z)V

    .line 220
    .line 221
    .line 222
    add-int/lit8 p3, p3, 0x1

    .line 223
    .line 224
    goto :goto_8

    .line 225
    :cond_c
    if-eqz p2, :cond_e

    .line 226
    .line 227
    invoke-virtual {p0, p5, p6}, LR3/F;->seekToUs(J)J

    .line 228
    .line 229
    .line 230
    move-result-wide p5

    .line 231
    :goto_9
    array-length p1, p3

    .line 232
    if-ge v3, p1, :cond_e

    .line 233
    .line 234
    aget-object p1, p3, v3

    .line 235
    .line 236
    if-eqz p1, :cond_d

    .line 237
    .line 238
    aput-boolean v6, p4, v3

    .line 239
    .line 240
    :cond_d
    add-int/lit8 v3, v3, 0x1

    .line 241
    .line 242
    goto :goto_9

    .line 243
    :cond_e
    :goto_a
    iput-boolean v6, p0, LR3/F;->j0:Z

    .line 244
    .line 245
    return-wide p5
.end method

.method public final getBufferedPositionUs()J
    .locals 12

    .line 1
    invoke-virtual {p0}, LR3/F;->l()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, LR3/F;->s0:Z

    .line 5
    .line 6
    const-wide/high16 v1, -0x8000000000000000L

    .line 7
    .line 8
    if-nez v0, :cond_7

    .line 9
    .line 10
    iget v0, p0, LR3/F;->m0:I

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_2

    .line 15
    :cond_0
    invoke-virtual {p0}, LR3/F;->o()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-wide v0, p0, LR3/F;->p0:J

    .line 22
    .line 23
    return-wide v0

    .line 24
    :cond_1
    iget-boolean v0, p0, LR3/F;->b0:Z

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    const-wide v4, 0x7fffffffffffffffL

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    iget-object v0, p0, LR3/F;->X:[LR3/I;

    .line 35
    .line 36
    array-length v0, v0

    .line 37
    move v6, v3

    .line 38
    move-wide v7, v4

    .line 39
    :goto_0
    if-ge v6, v0, :cond_4

    .line 40
    .line 41
    iget-object v9, p0, LR3/F;->d0:LR3/F$e;

    .line 42
    .line 43
    iget-object v10, v9, LR3/F$e;->b:[Z

    .line 44
    .line 45
    aget-boolean v10, v10, v6

    .line 46
    .line 47
    if-eqz v10, :cond_2

    .line 48
    .line 49
    iget-object v9, v9, LR3/F$e;->c:[Z

    .line 50
    .line 51
    aget-boolean v9, v9, v6

    .line 52
    .line 53
    if-eqz v9, :cond_2

    .line 54
    .line 55
    iget-object v9, p0, LR3/F;->X:[LR3/I;

    .line 56
    .line 57
    aget-object v9, v9, v6

    .line 58
    .line 59
    monitor-enter v9

    .line 60
    :try_start_0
    iget-boolean v10, v9, LR3/I;->y:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 61
    .line 62
    monitor-exit v9

    .line 63
    if-nez v10, :cond_2

    .line 64
    .line 65
    iget-object v9, p0, LR3/F;->X:[LR3/I;

    .line 66
    .line 67
    aget-object v9, v9, v6

    .line 68
    .line 69
    monitor-enter v9

    .line 70
    :try_start_1
    iget-wide v10, v9, LR3/I;->w:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    .line 72
    monitor-exit v9

    .line 73
    invoke-static {v7, v8, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 74
    .line 75
    .line 76
    move-result-wide v7

    .line 77
    goto :goto_1

    .line 78
    :catchall_0
    move-exception p0

    .line 79
    :try_start_2
    monitor-exit v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    throw p0

    .line 81
    :catchall_1
    move-exception p0

    .line 82
    :try_start_3
    monitor-exit v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 83
    throw p0

    .line 84
    :cond_2
    :goto_1
    add-int/lit8 v6, v6, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_3
    move-wide v7, v4

    .line 88
    :cond_4
    cmp-long v0, v7, v4

    .line 89
    .line 90
    if-nez v0, :cond_5

    .line 91
    .line 92
    invoke-virtual {p0, v3}, LR3/F;->n(Z)J

    .line 93
    .line 94
    .line 95
    move-result-wide v7

    .line 96
    :cond_5
    cmp-long v0, v7, v1

    .line 97
    .line 98
    if-nez v0, :cond_6

    .line 99
    .line 100
    iget-wide v0, p0, LR3/F;->o0:J

    .line 101
    .line 102
    return-wide v0

    .line 103
    :cond_6
    return-wide v7

    .line 104
    :cond_7
    :goto_2
    return-wide v1
.end method

.method public final getNextLoadPositionUs()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LR3/F;->getBufferedPositionUs()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final getTrackGroups()LR3/T;
    .locals 0

    .line 1
    invoke-virtual {p0}, LR3/F;->l()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LR3/F;->d0:LR3/F$e;

    .line 5
    .line 6
    iget-object p0, p0, LR3/F$e;->a:LR3/T;

    .line 7
    .line 8
    return-object p0
.end method

.method public final i(JLI3/A0;)J
    .locals 8

    .line 1
    invoke-virtual {p0}, LR3/F;->l()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LR3/F;->e0:LZ3/F;

    .line 5
    .line 6
    invoke-interface {v0}, LZ3/F;->isSeekable()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-wide/16 p0, 0x0

    .line 13
    .line 14
    return-wide p0

    .line 15
    :cond_0
    iget-object p0, p0, LR3/F;->e0:LZ3/F;

    .line 16
    .line 17
    invoke-interface {p0, p1, p2}, LZ3/F;->getSeekPoints(J)LZ3/F$a;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget-object v0, p0, LZ3/F$a;->a:LZ3/G;

    .line 22
    .line 23
    iget-wide v4, v0, LZ3/G;->a:J

    .line 24
    .line 25
    iget-object p0, p0, LZ3/F$a;->b:LZ3/G;

    .line 26
    .line 27
    iget-wide v6, p0, LZ3/G;->a:J

    .line 28
    .line 29
    move-wide v2, p1

    .line 30
    move-object v1, p3

    .line 31
    invoke-virtual/range {v1 .. v7}, LI3/A0;->a(JJJ)J

    .line 32
    .line 33
    .line 34
    move-result-wide p0

    .line 35
    return-wide p0
.end method

.method public final isLoading()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LR3/F;->s0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LR3/F;->y:LV3/j;

    .line 6
    .line 7
    invoke-virtual {v0}, LV3/j;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LR3/F;->L:LC3/n;

    .line 14
    .line 15
    monitor-enter p0

    .line 16
    :try_start_0
    iget-boolean v0, p0, LC3/n;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw v0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public final j(LV3/j$d;JJLjava/io/IOException;I)LV3/j$b;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LR3/F$b;

    .line 6
    .line 7
    iget-object v2, v1, LR3/F$b;->b:LF3/A;

    .line 8
    .line 9
    new-instance v3, LR3/q;

    .line 10
    .line 11
    iget-object v4, v1, LR3/F$b;->j:LF3/n;

    .line 12
    .line 13
    iget-object v5, v2, LF3/A;->c:Landroid/net/Uri;

    .line 14
    .line 15
    iget-object v6, v2, LF3/A;->d:Ljava/util/Map;

    .line 16
    .line 17
    iget-wide v11, v2, LF3/A;->b:J

    .line 18
    .line 19
    move-wide/from16 v7, p2

    .line 20
    .line 21
    move-wide/from16 v9, p4

    .line 22
    .line 23
    invoke-direct/range {v3 .. v12}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 24
    .line 25
    .line 26
    iget-wide v4, v1, LR3/F$b;->i:J

    .line 27
    .line 28
    invoke-static {v4, v5}, LC3/d0;->e0(J)J

    .line 29
    .line 30
    .line 31
    iget-wide v4, v0, LR3/F;->f0:J

    .line 32
    .line 33
    invoke-static {v4, v5}, LC3/d0;->e0(J)J

    .line 34
    .line 35
    .line 36
    new-instance v2, LV3/i$c;

    .line 37
    .line 38
    move-object/from16 v14, p6

    .line 39
    .line 40
    move/from16 v4, p7

    .line 41
    .line 42
    invoke-direct {v2, v4, v14}, LV3/i$c;-><init>(ILjava/io/IOException;)V

    .line 43
    .line 44
    .line 45
    iget-object v4, v0, LR3/F;->d:LV3/i;

    .line 46
    .line 47
    invoke-interface {v4, v2}, LV3/i;->a(LV3/i$c;)J

    .line 48
    .line 49
    .line 50
    move-result-wide v4

    .line 51
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    cmp-long v2, v4, v6

    .line 57
    .line 58
    const/4 v8, 0x0

    .line 59
    const/4 v9, 0x1

    .line 60
    if-nez v2, :cond_0

    .line 61
    .line 62
    sget-object v2, LV3/j;->f:LV3/j$b;

    .line 63
    .line 64
    goto :goto_4

    .line 65
    :cond_0
    invoke-virtual {v0}, LR3/F;->m()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    iget v10, v0, LR3/F;->r0:I

    .line 70
    .line 71
    if-le v2, v10, :cond_1

    .line 72
    .line 73
    move v10, v9

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    move v10, v8

    .line 76
    :goto_0
    iget-boolean v11, v0, LR3/F;->n0:Z

    .line 77
    .line 78
    if-nez v11, :cond_5

    .line 79
    .line 80
    iget-object v11, v0, LR3/F;->e0:LZ3/F;

    .line 81
    .line 82
    if-eqz v11, :cond_2

    .line 83
    .line 84
    invoke-interface {v11}, LZ3/F;->getDurationUs()J

    .line 85
    .line 86
    .line 87
    move-result-wide v11

    .line 88
    cmp-long v6, v11, v6

    .line 89
    .line 90
    if-eqz v6, :cond_2

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_2
    iget-boolean v2, v0, LR3/F;->a0:Z

    .line 94
    .line 95
    if-eqz v2, :cond_3

    .line 96
    .line 97
    invoke-virtual {v0}, LR3/F;->v()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-nez v2, :cond_3

    .line 102
    .line 103
    iput-boolean v9, v0, LR3/F;->q0:Z

    .line 104
    .line 105
    sget-object v2, LV3/j;->e:LV3/j$b;

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_3
    iget-boolean v2, v0, LR3/F;->a0:Z

    .line 109
    .line 110
    iput-boolean v2, v0, LR3/F;->k0:Z

    .line 111
    .line 112
    const-wide/16 v6, 0x0

    .line 113
    .line 114
    iput-wide v6, v0, LR3/F;->o0:J

    .line 115
    .line 116
    iput v8, v0, LR3/F;->r0:I

    .line 117
    .line 118
    iget-object v2, v0, LR3/F;->X:[LR3/I;

    .line 119
    .line 120
    array-length v11, v2

    .line 121
    move v12, v8

    .line 122
    :goto_1
    if-ge v12, v11, :cond_4

    .line 123
    .line 124
    aget-object v13, v2, v12

    .line 125
    .line 126
    invoke-virtual {v13, v8}, LR3/I;->y(Z)V

    .line 127
    .line 128
    .line 129
    add-int/lit8 v12, v12, 0x1

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_4
    iget-object v2, v1, LR3/F$b;->f:LZ3/E;

    .line 133
    .line 134
    iput-wide v6, v2, LZ3/E;->a:J

    .line 135
    .line 136
    iput-wide v6, v1, LR3/F$b;->i:J

    .line 137
    .line 138
    iput-boolean v9, v1, LR3/F$b;->h:Z

    .line 139
    .line 140
    iput-boolean v8, v1, LR3/F$b;->l:Z

    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_5
    :goto_2
    iput v2, v0, LR3/F;->r0:I

    .line 144
    .line 145
    :goto_3
    new-instance v2, LV3/j$b;

    .line 146
    .line 147
    invoke-direct {v2, v10, v4, v5}, LV3/j$b;-><init>(IJ)V

    .line 148
    .line 149
    .line 150
    :goto_4
    iget v4, v2, LV3/j$b;->a:I

    .line 151
    .line 152
    if-eqz v4, :cond_6

    .line 153
    .line 154
    if-ne v4, v9, :cond_7

    .line 155
    .line 156
    :cond_6
    move v8, v9

    .line 157
    :cond_7
    xor-int/lit8 v15, v8, 0x1

    .line 158
    .line 159
    iget-wide v10, v1, LR3/F$b;->i:J

    .line 160
    .line 161
    iget-wide v12, v0, LR3/F;->f0:J

    .line 162
    .line 163
    iget-object v0, v0, LR3/F;->e:LR3/z$a;

    .line 164
    .line 165
    const/4 v6, -0x1

    .line 166
    const/4 v7, 0x0

    .line 167
    const/4 v5, 0x1

    .line 168
    const/4 v8, 0x0

    .line 169
    const/4 v9, 0x0

    .line 170
    move-object v4, v3

    .line 171
    move-object v3, v0

    .line 172
    invoke-virtual/range {v3 .. v15}, LR3/z$a;->d(LR3/q;IILz3/r;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 173
    .line 174
    .line 175
    return-object v2
.end method

.method public final k()V
    .locals 1

    .line 1
    iget-object v0, p0, LR3/F;->T:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object p0, p0, LR3/F;->M:LR3/C;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final l()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LR3/F;->a0:Z

    .line 2
    .line 3
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR3/F;->d0:LR3/F$e;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LR3/F;->e0:LZ3/F;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final m()I
    .locals 5

    .line 1
    iget-object p0, p0, LR3/F;->X:[LR3/I;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 7
    .line 8
    aget-object v3, p0, v1

    .line 9
    .line 10
    iget v4, v3, LR3/I;->q:I

    .line 11
    .line 12
    iget v3, v3, LR3/I;->p:I

    .line 13
    .line 14
    add-int/2addr v4, v3

    .line 15
    add-int/2addr v2, v4

    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return v2
.end method

.method public final maybeThrowPrepareError()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR3/F;->d:LV3/i;

    .line 2
    .line 3
    iget v1, p0, LR3/F;->h0:I

    .line 4
    .line 5
    invoke-interface {v0, v1}, LV3/i;->getMinimumLoadableRetryCount(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, LR3/F;->y:LV3/j;

    .line 10
    .line 11
    iget-object v2, v1, LV3/j;->c:Ljava/io/IOException;

    .line 12
    .line 13
    if-nez v2, :cond_5

    .line 14
    .line 15
    iget-object v1, v1, LV3/j;->b:LV3/j$c;

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    const/high16 v2, -0x80000000

    .line 20
    .line 21
    if-ne v0, v2, :cond_0

    .line 22
    .line 23
    iget v0, v1, LV3/j$c;->a:I

    .line 24
    .line 25
    :cond_0
    iget-object v2, v1, LV3/j$c;->e:Ljava/io/IOException;

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget v1, v1, LV3/j$c;->f:I

    .line 30
    .line 31
    if-gt v1, v0, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    throw v2

    .line 35
    :cond_2
    :goto_0
    iget-boolean v0, p0, LR3/F;->s0:Z

    .line 36
    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    iget-boolean p0, p0, LR3/F;->a0:Z

    .line 40
    .line 41
    if-eqz p0, :cond_3

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    const-string p0, "Loading finished before preparation is complete."

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-static {v0, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    throw p0

    .line 52
    :cond_4
    :goto_1
    return-void

    .line 53
    :cond_5
    throw v2
.end method

.method public final n(Z)J
    .locals 6

    .line 1
    const-wide/high16 v0, -0x8000000000000000L

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    iget-object v3, p0, LR3/F;->X:[LR3/I;

    .line 5
    .line 6
    array-length v3, v3

    .line 7
    if-ge v2, v3, :cond_2

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    iget-object v3, p0, LR3/F;->d0:LR3/F$e;

    .line 12
    .line 13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v3, v3, LR3/F$e;->c:[Z

    .line 17
    .line 18
    aget-boolean v3, v3, v2

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    :cond_0
    iget-object v3, p0, LR3/F;->X:[LR3/I;

    .line 23
    .line 24
    aget-object v3, v3, v2

    .line 25
    .line 26
    monitor-enter v3

    .line 27
    :try_start_0
    iget-wide v4, v3, LR3/I;->w:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    monitor-exit v3

    .line 30
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw p0

    .line 40
    :cond_2
    return-wide v0
.end method

.method public final o()Z
    .locals 4

    .line 1
    iget-wide v0, p0, LR3/F;->p0:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long p0, v0, v2

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final onLoaderReleased()V
    .locals 7

    .line 1
    iget-object v0, p0, LR3/F;->X:[LR3/I;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    const/4 v3, 0x0

    .line 6
    if-ge v2, v1, :cond_1

    .line 7
    .line 8
    aget-object v4, v0, v2

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    invoke-virtual {v4, v5}, LR3/I;->y(Z)V

    .line 12
    .line 13
    .line 14
    iget-object v5, v4, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 15
    .line 16
    if-eqz v5, :cond_0

    .line 17
    .line 18
    iget-object v6, v4, LR3/I;->e:Landroidx/media3/exoplayer/drm/j$a;

    .line 19
    .line 20
    invoke-interface {v5, v6}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 21
    .line 22
    .line 23
    iput-object v3, v4, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 24
    .line 25
    iput-object v3, v4, LR3/I;->g:Lz3/r;

    .line 26
    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p0, p0, LR3/F;->H:LR3/c;

    .line 31
    .line 32
    iget-object v0, p0, LR3/c;->b:LZ3/n;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-interface {v0}, LZ3/n;->release()V

    .line 37
    .line 38
    .line 39
    iput-object v3, p0, LR3/c;->b:LZ3/n;

    .line 40
    .line 41
    :cond_2
    iput-object v3, p0, LR3/c;->c:LZ3/j;

    .line 42
    .line 43
    return-void
.end method

.method public final p()V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    iget-boolean v3, v0, LR3/F;->t0:Z

    .line 6
    .line 7
    if-nez v3, :cond_17

    .line 8
    .line 9
    iget-boolean v3, v0, LR3/F;->a0:Z

    .line 10
    .line 11
    if-nez v3, :cond_17

    .line 12
    .line 13
    iget-boolean v3, v0, LR3/F;->Z:Z

    .line 14
    .line 15
    if-eqz v3, :cond_17

    .line 16
    .line 17
    iget-object v3, v0, LR3/F;->e0:LZ3/F;

    .line 18
    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    goto/16 :goto_9

    .line 22
    .line 23
    :cond_0
    iget-object v3, v0, LR3/F;->X:[LR3/I;

    .line 24
    .line 25
    array-length v4, v3

    .line 26
    move v5, v1

    .line 27
    :goto_0
    if-ge v5, v4, :cond_2

    .line 28
    .line 29
    aget-object v6, v3, v5

    .line 30
    .line 31
    invoke-virtual {v6}, LR3/I;->s()Lz3/r;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    if-nez v6, :cond_1

    .line 36
    .line 37
    goto/16 :goto_9

    .line 38
    .line 39
    :cond_1
    add-int/2addr v5, v2

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    iget-object v3, v0, LR3/F;->L:LC3/n;

    .line 42
    .line 43
    monitor-enter v3

    .line 44
    :try_start_0
    iput-boolean v1, v3, LC3/n;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    monitor-exit v3

    .line 47
    iget-object v3, v0, LR3/F;->X:[LR3/I;

    .line 48
    .line 49
    array-length v3, v3

    .line 50
    const/4 v4, -0x1

    .line 51
    move v5, v1

    .line 52
    move v7, v5

    .line 53
    move v6, v4

    .line 54
    :goto_1
    if-ge v5, v3, :cond_c

    .line 55
    .line 56
    iget-object v8, v0, LR3/F;->X:[LR3/I;

    .line 57
    .line 58
    aget-object v8, v8, v5

    .line 59
    .line 60
    invoke-virtual {v8}, LR3/I;->s()Lz3/r;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget-object v8, v8, Lz3/r;->o:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v8}, Lz3/A;->h(Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    const/4 v9, 0x2

    .line 74
    const/4 v10, 0x4

    .line 75
    const/4 v11, 0x3

    .line 76
    if-eq v8, v2, :cond_6

    .line 77
    .line 78
    if-eq v8, v9, :cond_5

    .line 79
    .line 80
    if-eq v8, v11, :cond_4

    .line 81
    .line 82
    if-eq v8, v10, :cond_3

    .line 83
    .line 84
    move v12, v1

    .line 85
    goto :goto_2

    .line 86
    :cond_3
    move v12, v9

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    move v12, v2

    .line 89
    goto :goto_2

    .line 90
    :cond_5
    move v12, v10

    .line 91
    goto :goto_2

    .line 92
    :cond_6
    move v12, v11

    .line 93
    :goto_2
    if-eq v6, v2, :cond_9

    .line 94
    .line 95
    if-eq v6, v9, :cond_8

    .line 96
    .line 97
    if-eq v6, v11, :cond_7

    .line 98
    .line 99
    if-eq v6, v10, :cond_a

    .line 100
    .line 101
    move v9, v1

    .line 102
    goto :goto_3

    .line 103
    :cond_7
    move v9, v2

    .line 104
    goto :goto_3

    .line 105
    :cond_8
    move v9, v10

    .line 106
    goto :goto_3

    .line 107
    :cond_9
    move v9, v11

    .line 108
    :cond_a
    :goto_3
    if-le v12, v9, :cond_b

    .line 109
    .line 110
    move v7, v5

    .line 111
    move v6, v8

    .line 112
    :cond_b
    add-int/2addr v5, v2

    .line 113
    goto :goto_1

    .line 114
    :cond_c
    new-array v5, v3, [Lz3/N;

    .line 115
    .line 116
    new-array v6, v3, [Z

    .line 117
    .line 118
    move v8, v1

    .line 119
    :goto_4
    iget-wide v9, v0, LR3/F;->x:J

    .line 120
    .line 121
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    if-ge v8, v3, :cond_15

    .line 127
    .line 128
    iget-object v13, v0, LR3/F;->X:[LR3/I;

    .line 129
    .line 130
    aget-object v13, v13, v8

    .line 131
    .line 132
    invoke-virtual {v13}, LR3/I;->s()Lz3/r;

    .line 133
    .line 134
    .line 135
    move-result-object v13

    .line 136
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    iget-object v14, v13, Lz3/r;->o:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {v14}, Lz3/A;->i(Ljava/lang/String;)Z

    .line 142
    .line 143
    .line 144
    move-result v15

    .line 145
    if-nez v15, :cond_e

    .line 146
    .line 147
    invoke-static {v14}, Lz3/A;->m(Ljava/lang/String;)Z

    .line 148
    .line 149
    .line 150
    move-result v16

    .line 151
    if-eqz v16, :cond_d

    .line 152
    .line 153
    goto :goto_5

    .line 154
    :cond_d
    move/from16 v16, v1

    .line 155
    .line 156
    goto :goto_6

    .line 157
    :cond_e
    :goto_5
    move/from16 v16, v2

    .line 158
    .line 159
    :goto_6
    aput-boolean v16, v6, v8

    .line 160
    .line 161
    move/from16 v17, v1

    .line 162
    .line 163
    iget-boolean v1, v0, LR3/F;->b0:Z

    .line 164
    .line 165
    or-int v1, v1, v16

    .line 166
    .line 167
    iput-boolean v1, v0, LR3/F;->b0:Z

    .line 168
    .line 169
    invoke-static {v14}, Lz3/A;->k(Ljava/lang/String;)Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    cmp-long v9, v9, v11

    .line 174
    .line 175
    if-eqz v9, :cond_f

    .line 176
    .line 177
    if-ne v3, v2, :cond_f

    .line 178
    .line 179
    if-eqz v1, :cond_f

    .line 180
    .line 181
    move v1, v2

    .line 182
    goto :goto_7

    .line 183
    :cond_f
    move/from16 v1, v17

    .line 184
    .line 185
    :goto_7
    iput-boolean v1, v0, LR3/F;->c0:Z

    .line 186
    .line 187
    iget-object v1, v0, LR3/F;->V:Lm4/b;

    .line 188
    .line 189
    if-eqz v1, :cond_13

    .line 190
    .line 191
    if-nez v15, :cond_10

    .line 192
    .line 193
    iget-object v9, v0, LR3/F;->Y:[LR3/F$d;

    .line 194
    .line 195
    aget-object v9, v9, v8

    .line 196
    .line 197
    iget-boolean v9, v9, LR3/F$d;->b:Z

    .line 198
    .line 199
    if-eqz v9, :cond_12

    .line 200
    .line 201
    :cond_10
    iget-object v9, v13, Lz3/r;->l:Lz3/z;

    .line 202
    .line 203
    if-nez v9, :cond_11

    .line 204
    .line 205
    new-instance v9, Lz3/z;

    .line 206
    .line 207
    new-array v10, v2, [Lz3/z$a;

    .line 208
    .line 209
    aput-object v1, v10, v17

    .line 210
    .line 211
    invoke-direct {v9, v10}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 212
    .line 213
    .line 214
    goto :goto_8

    .line 215
    :cond_11
    new-array v10, v2, [Lz3/z$a;

    .line 216
    .line 217
    aput-object v1, v10, v17

    .line 218
    .line 219
    invoke-virtual {v9, v10}, Lz3/z;->a([Lz3/z$a;)Lz3/z;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    :goto_8
    invoke-virtual {v13}, Lz3/r;->a()Lz3/r$a;

    .line 224
    .line 225
    .line 226
    move-result-object v10

    .line 227
    iput-object v9, v10, Lz3/r$a;->k:Lz3/z;

    .line 228
    .line 229
    new-instance v13, Lz3/r;

    .line 230
    .line 231
    invoke-direct {v13, v10}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 232
    .line 233
    .line 234
    :cond_12
    if-eqz v15, :cond_13

    .line 235
    .line 236
    iget v9, v13, Lz3/r;->h:I

    .line 237
    .line 238
    if-ne v9, v4, :cond_13

    .line 239
    .line 240
    iget v9, v13, Lz3/r;->i:I

    .line 241
    .line 242
    if-ne v9, v4, :cond_13

    .line 243
    .line 244
    iget v1, v1, Lm4/b;->a:I

    .line 245
    .line 246
    if-eq v1, v4, :cond_13

    .line 247
    .line 248
    invoke-virtual {v13}, Lz3/r;->a()Lz3/r$a;

    .line 249
    .line 250
    .line 251
    move-result-object v9

    .line 252
    iput v1, v9, Lz3/r$a;->h:I

    .line 253
    .line 254
    new-instance v13, Lz3/r;

    .line 255
    .line 256
    invoke-direct {v13, v9}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 257
    .line 258
    .line 259
    :cond_13
    iget-object v1, v0, LR3/F;->c:Landroidx/media3/exoplayer/drm/k;

    .line 260
    .line 261
    invoke-interface {v1, v13}, Landroidx/media3/exoplayer/drm/k;->a(Lz3/r;)I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    invoke-virtual {v13}, Lz3/r;->a()Lz3/r$a;

    .line 266
    .line 267
    .line 268
    move-result-object v9

    .line 269
    iput v1, v9, Lz3/r$a;->O:I

    .line 270
    .line 271
    new-instance v1, Lz3/r;

    .line 272
    .line 273
    invoke-direct {v1, v9}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 274
    .line 275
    .line 276
    if-eq v8, v7, :cond_14

    .line 277
    .line 278
    invoke-virtual {v1}, Lz3/r;->a()Lz3/r$a;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-static {v7}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v9

    .line 286
    iput-object v9, v1, Lz3/r$a;->l:Ljava/lang/String;

    .line 287
    .line 288
    new-instance v9, Lz3/r;

    .line 289
    .line 290
    invoke-direct {v9, v1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 291
    .line 292
    .line 293
    move-object v1, v9

    .line 294
    :cond_14
    new-instance v9, Lz3/N;

    .line 295
    .line 296
    invoke-static {v8}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v10

    .line 300
    filled-new-array {v1}, [Lz3/r;

    .line 301
    .line 302
    .line 303
    move-result-object v11

    .line 304
    invoke-direct {v9, v10, v11}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 305
    .line 306
    .line 307
    aput-object v9, v5, v8

    .line 308
    .line 309
    iget-boolean v9, v0, LR3/F;->l0:Z

    .line 310
    .line 311
    iget-boolean v1, v1, Lz3/r;->u:Z

    .line 312
    .line 313
    or-int/2addr v1, v9

    .line 314
    iput-boolean v1, v0, LR3/F;->l0:Z

    .line 315
    .line 316
    iget-object v1, v0, LR3/F;->X:[LR3/I;

    .line 317
    .line 318
    aget-object v1, v1, v8

    .line 319
    .line 320
    iget-wide v9, v0, LR3/F;->i0:J

    .line 321
    .line 322
    invoke-virtual {v1, v9, v10}, LR3/I;->B(J)V

    .line 323
    .line 324
    .line 325
    add-int/2addr v8, v2

    .line 326
    move/from16 v1, v17

    .line 327
    .line 328
    goto/16 :goto_4

    .line 329
    .line 330
    :cond_15
    new-instance v1, LR3/F$e;

    .line 331
    .line 332
    new-instance v3, LR3/T;

    .line 333
    .line 334
    invoke-direct {v3, v5}, LR3/T;-><init>([Lz3/N;)V

    .line 335
    .line 336
    .line 337
    invoke-direct {v1, v3, v6}, LR3/F$e;-><init>(LR3/T;[Z)V

    .line 338
    .line 339
    .line 340
    iput-object v1, v0, LR3/F;->d0:LR3/F$e;

    .line 341
    .line 342
    iget-boolean v1, v0, LR3/F;->c0:Z

    .line 343
    .line 344
    if-eqz v1, :cond_16

    .line 345
    .line 346
    iget-wide v3, v0, LR3/F;->f0:J

    .line 347
    .line 348
    cmp-long v1, v3, v11

    .line 349
    .line 350
    if-nez v1, :cond_16

    .line 351
    .line 352
    iput-wide v9, v0, LR3/F;->f0:J

    .line 353
    .line 354
    new-instance v1, LR3/E;

    .line 355
    .line 356
    iget-object v3, v0, LR3/F;->e0:LZ3/F;

    .line 357
    .line 358
    invoke-direct {v1, v0, v3}, LR3/E;-><init>(LR3/F;LZ3/F;)V

    .line 359
    .line 360
    .line 361
    iput-object v1, v0, LR3/F;->e0:LZ3/F;

    .line 362
    .line 363
    :cond_16
    iget-wide v3, v0, LR3/F;->f0:J

    .line 364
    .line 365
    iget-object v1, v0, LR3/F;->e0:LZ3/F;

    .line 366
    .line 367
    iget-boolean v5, v0, LR3/F;->g0:Z

    .line 368
    .line 369
    iget-object v6, v0, LR3/F;->g:LR3/G;

    .line 370
    .line 371
    invoke-virtual {v6, v3, v4, v1, v5}, LR3/G;->v(JLZ3/F;Z)V

    .line 372
    .line 373
    .line 374
    iput-boolean v2, v0, LR3/F;->a0:Z

    .line 375
    .line 376
    iget-object v1, v0, LR3/F;->U:LR3/u$a;

    .line 377
    .line 378
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 379
    .line 380
    .line 381
    invoke-interface {v1, v0}, LR3/u$a;->b(LR3/u;)V

    .line 382
    .line 383
    .line 384
    return-void

    .line 385
    :catchall_0
    move-exception v0

    .line 386
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 387
    throw v0

    .line 388
    :cond_17
    :goto_9
    return-void
.end method

.method public final q(I)V
    .locals 13

    .line 1
    invoke-virtual {p0}, LR3/F;->l()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LR3/F;->d0:LR3/F$e;

    .line 5
    .line 6
    iget-object v1, v0, LR3/F$e;->d:[Z

    .line 7
    .line 8
    aget-boolean v2, v1, p1

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, LR3/F$e;->a:LR3/T;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LR3/T;->a(I)Lz3/N;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v0, v0, Lz3/N;->d:[Lz3/r;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    aget-object v6, v0, v2

    .line 22
    .line 23
    iget-object v0, v6, Lz3/r;->o:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v0}, Lz3/A;->h(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    iget-wide v2, p0, LR3/F;->o0:J

    .line 30
    .line 31
    iget-object p0, p0, LR3/F;->e:LR3/z$a;

    .line 32
    .line 33
    move-wide v7, v2

    .line 34
    new-instance v3, LR3/t;

    .line 35
    .line 36
    invoke-static {v7, v8}, LC3/d0;->e0(J)J

    .line 37
    .line 38
    .line 39
    move-result-wide v9

    .line 40
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    const/4 v4, 0x1

    .line 46
    const/4 v7, 0x0

    .line 47
    const/4 v8, 0x0

    .line 48
    invoke-direct/range {v3 .. v12}, LR3/t;-><init>(IILz3/r;ILjava/lang/Object;JJ)V

    .line 49
    .line 50
    .line 51
    new-instance v0, LJ4/X0;

    .line 52
    .line 53
    const/4 v2, 0x1

    .line 54
    invoke-direct {v0, p0, v2, v3}, LJ4/X0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v0}, LR3/z$a;->a(LC3/o;)V

    .line 58
    .line 59
    .line 60
    const/4 p0, 0x1

    .line 61
    aput-boolean p0, v1, p1

    .line 62
    .line 63
    :cond_0
    return-void
.end method

.method public final r(I)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LR3/F;->l()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, LR3/F;->q0:Z

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    iget-boolean v0, p0, LR3/F;->b0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LR3/F;->d0:LR3/F$e;

    .line 13
    .line 14
    iget-object v0, v0, LR3/F$e;->b:[Z

    .line 15
    .line 16
    aget-boolean v0, v0, p1

    .line 17
    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, LR3/F;->X:[LR3/I;

    .line 21
    .line 22
    aget-object p1, v0, p1

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p1, v0}, LR3/I;->t(Z)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const-wide/16 v1, 0x0

    .line 33
    .line 34
    iput-wide v1, p0, LR3/F;->p0:J

    .line 35
    .line 36
    iput-boolean v0, p0, LR3/F;->q0:Z

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    iput-boolean p1, p0, LR3/F;->k0:Z

    .line 40
    .line 41
    iput-wide v1, p0, LR3/F;->o0:J

    .line 42
    .line 43
    iput v0, p0, LR3/F;->r0:I

    .line 44
    .line 45
    iget-object p1, p0, LR3/F;->X:[LR3/I;

    .line 46
    .line 47
    array-length v1, p1

    .line 48
    move v2, v0

    .line 49
    :goto_0
    if-ge v2, v1, :cond_2

    .line 50
    .line 51
    aget-object v3, p1, v2

    .line 52
    .line 53
    invoke-virtual {v3, v0}, LR3/I;->y(Z)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget-object p1, p0, LR3/F;->U:LR3/u$a;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-interface {p1, p0}, LR3/K$a;->c(LR3/K;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_1
    return-void
.end method

.method public final readDiscontinuity()J
    .locals 3

    .line 1
    iget-boolean v0, p0, LR3/F;->l0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, LR3/F;->l0:Z

    .line 7
    .line 8
    iget-wide v0, p0, LR3/F;->o0:J

    .line 9
    .line 10
    return-wide v0

    .line 11
    :cond_0
    iget-boolean v0, p0, LR3/F;->k0:Z

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-boolean v0, p0, LR3/F;->s0:Z

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, LR3/F;->m()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget v2, p0, LR3/F;->r0:I

    .line 24
    .line 25
    if-le v0, v2, :cond_2

    .line 26
    .line 27
    :cond_1
    iput-boolean v1, p0, LR3/F;->k0:Z

    .line 28
    .line 29
    iget-wide v0, p0, LR3/F;->o0:J

    .line 30
    .line 31
    return-wide v0

    .line 32
    :cond_2
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    return-wide v0
.end method

.method public final reevaluateBuffer(J)V
    .locals 5

    .line 1
    iget p1, p0, LR3/F;->m0:I

    .line 2
    .line 3
    if-lez p1, :cond_5

    .line 4
    .line 5
    invoke-virtual {p0}, LR3/F;->o()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_5

    .line 10
    .line 11
    iget-wide p1, p0, LR3/F;->i0:J

    .line 12
    .line 13
    const-wide/high16 v0, -0x8000000000000000L

    .line 14
    .line 15
    cmp-long p1, p1, v0

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    const/4 v0, 0x1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_3

    .line 22
    :cond_0
    invoke-virtual {p0}, LR3/F;->l()V

    .line 23
    .line 24
    .line 25
    move p1, p2

    .line 26
    move v1, v0

    .line 27
    :goto_0
    iget-object v2, p0, LR3/F;->X:[LR3/I;

    .line 28
    .line 29
    array-length v3, v2

    .line 30
    if-ge p1, v3, :cond_4

    .line 31
    .line 32
    iget-object v3, p0, LR3/F;->d0:LR3/F$e;

    .line 33
    .line 34
    iget-object v4, v3, LR3/F$e;->c:[Z

    .line 35
    .line 36
    aget-boolean v4, v4, p1

    .line 37
    .line 38
    if-eqz v4, :cond_3

    .line 39
    .line 40
    iget-object v3, v3, LR3/F$e;->b:[Z

    .line 41
    .line 42
    aget-boolean v3, v3, p1

    .line 43
    .line 44
    if-nez v3, :cond_1

    .line 45
    .line 46
    iget-boolean v3, p0, LR3/F;->b0:Z

    .line 47
    .line 48
    if-nez v3, :cond_3

    .line 49
    .line 50
    :cond_1
    aget-object v2, v2, p1

    .line 51
    .line 52
    monitor-enter v2

    .line 53
    :try_start_0
    iget v3, v2, LR3/I;->x:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    const/4 v4, -0x1

    .line 56
    if-eq v3, v4, :cond_2

    .line 57
    .line 58
    move v3, v0

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    move v3, p2

    .line 61
    :goto_1
    monitor-exit v2

    .line 62
    and-int/2addr v1, v3

    .line 63
    goto :goto_2

    .line 64
    :catchall_0
    move-exception p0

    .line 65
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    throw p0

    .line 67
    :cond_3
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    move p2, v1

    .line 71
    :goto_3
    if-eqz p2, :cond_5

    .line 72
    .line 73
    iput-boolean v0, p0, LR3/F;->s0:Z

    .line 74
    .line 75
    :cond_5
    return-void
.end method

.method public final s(LR3/F$d;)LZ3/M;
    .locals 5

    .line 1
    iget-object v0, p0, LR3/F;->X:[LR3/I;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_1

    .line 6
    .line 7
    iget-object v2, p0, LR3/F;->Y:[LR3/F$d;

    .line 8
    .line 9
    aget-object v2, v2, v1

    .line 10
    .line 11
    invoke-virtual {p1, v2}, LR3/F$d;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, LR3/F;->X:[LR3/I;

    .line 18
    .line 19
    aget-object p0, p0, v1

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-boolean v1, p0, LR3/F;->Z:Z

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    new-instance p0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v0, "Extractor added new track (id="

    .line 32
    .line 33
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget p1, p1, LR3/F$d;->a:I

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, ") after finishing tracks."

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, LZ3/l;

    .line 54
    .line 55
    invoke-direct {p0}, LZ3/l;-><init>()V

    .line 56
    .line 57
    .line 58
    return-object p0

    .line 59
    :cond_2
    new-instance v1, LR3/I;

    .line 60
    .line 61
    iget-object v2, p0, LR3/F;->c:Landroidx/media3/exoplayer/drm/k;

    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    iget-object v3, p0, LR3/F;->f:Landroidx/media3/exoplayer/drm/j$a;

    .line 67
    .line 68
    iget-object v4, p0, LR3/F;->h:LV3/b;

    .line 69
    .line 70
    invoke-direct {v1, v4, v2, v3}, LR3/I;-><init>(LV3/b;Landroidx/media3/exoplayer/drm/k;Landroidx/media3/exoplayer/drm/j$a;)V

    .line 71
    .line 72
    .line 73
    new-instance v2, LR3/F$a;

    .line 74
    .line 75
    invoke-direct {v2, v1}, LR3/F$a;-><init>(LR3/I;)V

    .line 76
    .line 77
    .line 78
    iput-object p0, v1, LR3/I;->f:Ljava/lang/Object;

    .line 79
    .line 80
    iget-object v3, p0, LR3/F;->Y:[LR3/F$d;

    .line 81
    .line 82
    add-int/lit8 v4, v0, 0x1

    .line 83
    .line 84
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    check-cast v3, [LR3/F$d;

    .line 89
    .line 90
    aput-object p1, v3, v0

    .line 91
    .line 92
    iput-object v3, p0, LR3/F;->Y:[LR3/F$d;

    .line 93
    .line 94
    iget-object p1, p0, LR3/F;->X:[LR3/I;

    .line 95
    .line 96
    invoke-static {p1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, [LR3/I;

    .line 101
    .line 102
    aput-object v1, p1, v0

    .line 103
    .line 104
    iput-object p1, p0, LR3/F;->X:[LR3/I;

    .line 105
    .line 106
    iget-object p1, p0, LR3/F;->W:[LR3/F$a;

    .line 107
    .line 108
    invoke-static {p1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, [LR3/F$a;

    .line 113
    .line 114
    aput-object v2, p1, v0

    .line 115
    .line 116
    iput-object p1, p0, LR3/F;->W:[LR3/F$a;

    .line 117
    .line 118
    return-object v2
.end method

.method public final seekToUs(J)J
    .locals 10

    .line 1
    invoke-virtual {p0}, LR3/F;->l()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LR3/F;->d0:LR3/F$e;

    .line 5
    .line 6
    iget-object v0, v0, LR3/F$e;->b:[Z

    .line 7
    .line 8
    iget-object v1, p0, LR3/F;->e0:LZ3/F;

    .line 9
    .line 10
    invoke-interface {v1}, LZ3/F;->isSeekable()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide/16 p1, 0x0

    .line 18
    .line 19
    :goto_0
    const/4 v1, 0x0

    .line 20
    iput-boolean v1, p0, LR3/F;->k0:Z

    .line 21
    .line 22
    iget-wide v2, p0, LR3/F;->o0:J

    .line 23
    .line 24
    cmp-long v2, v2, p1

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    move v2, v3

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v1

    .line 32
    :goto_1
    iput-wide p1, p0, LR3/F;->o0:J

    .line 33
    .line 34
    invoke-virtual {p0}, LR3/F;->o()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    iput-wide p1, p0, LR3/F;->p0:J

    .line 41
    .line 42
    return-wide p1

    .line 43
    :cond_2
    iget v4, p0, LR3/F;->h0:I

    .line 44
    .line 45
    const/4 v5, 0x7

    .line 46
    iget-object v6, p0, LR3/F;->y:LV3/j;

    .line 47
    .line 48
    if-eq v4, v5, :cond_9

    .line 49
    .line 50
    iget-boolean v4, p0, LR3/F;->s0:Z

    .line 51
    .line 52
    if-nez v4, :cond_3

    .line 53
    .line 54
    invoke-virtual {v6}, LV3/j;->b()Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_9

    .line 59
    .line 60
    :cond_3
    iget-object v4, p0, LR3/F;->X:[LR3/I;

    .line 61
    .line 62
    array-length v4, v4

    .line 63
    move v5, v1

    .line 64
    :goto_2
    if-ge v5, v4, :cond_8

    .line 65
    .line 66
    iget-object v7, p0, LR3/F;->X:[LR3/I;

    .line 67
    .line 68
    aget-object v7, v7, v5

    .line 69
    .line 70
    iget-object v8, p0, LR3/F;->W:[LR3/F$a;

    .line 71
    .line 72
    aget-object v8, v8, v5

    .line 73
    .line 74
    iget-object v8, v8, LR3/F$a;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 75
    .line 76
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    sget-object v9, LR3/F$a$a;->PASS_THROUGH:LR3/F$a$a;

    .line 81
    .line 82
    if-ne v8, v9, :cond_7

    .line 83
    .line 84
    invoke-virtual {v7}, LR3/I;->p()I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    if-nez v8, :cond_4

    .line 89
    .line 90
    if-eqz v2, :cond_4

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_4
    iget-boolean v8, p0, LR3/F;->c0:Z

    .line 94
    .line 95
    if-eqz v8, :cond_5

    .line 96
    .line 97
    iget v8, v7, LR3/I;->q:I

    .line 98
    .line 99
    invoke-virtual {v7, v8}, LR3/I;->z(I)Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    goto :goto_3

    .line 104
    :cond_5
    iget-boolean v8, p0, LR3/F;->s0:Z

    .line 105
    .line 106
    invoke-virtual {v7, p1, p2, v8}, LR3/I;->A(JZ)Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    :goto_3
    if-nez v7, :cond_7

    .line 111
    .line 112
    aget-boolean v7, v0, v5

    .line 113
    .line 114
    if-nez v7, :cond_6

    .line 115
    .line 116
    iget-boolean v7, p0, LR3/F;->b0:Z

    .line 117
    .line 118
    if-nez v7, :cond_7

    .line 119
    .line 120
    :cond_6
    move v3, v1

    .line 121
    goto :goto_5

    .line 122
    :cond_7
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_8
    :goto_5
    if-eqz v3, :cond_9

    .line 126
    .line 127
    goto :goto_8

    .line 128
    :cond_9
    iput-boolean v1, p0, LR3/F;->q0:Z

    .line 129
    .line 130
    iput-wide p1, p0, LR3/F;->p0:J

    .line 131
    .line 132
    iput-boolean v1, p0, LR3/F;->s0:Z

    .line 133
    .line 134
    iput-boolean v1, p0, LR3/F;->l0:Z

    .line 135
    .line 136
    invoke-virtual {v6}, LV3/j;->b()Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_b

    .line 141
    .line 142
    iget-object p0, p0, LR3/F;->X:[LR3/I;

    .line 143
    .line 144
    array-length v0, p0

    .line 145
    :goto_6
    if-ge v1, v0, :cond_a

    .line 146
    .line 147
    aget-object v2, p0, v1

    .line 148
    .line 149
    invoke-virtual {v2}, LR3/I;->j()V

    .line 150
    .line 151
    .line 152
    add-int/lit8 v1, v1, 0x1

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_a
    invoke-virtual {v6}, LV3/j;->a()V

    .line 156
    .line 157
    .line 158
    return-wide p1

    .line 159
    :cond_b
    const/4 v0, 0x0

    .line 160
    iput-object v0, v6, LV3/j;->c:Ljava/io/IOException;

    .line 161
    .line 162
    iget-object p0, p0, LR3/F;->X:[LR3/I;

    .line 163
    .line 164
    array-length v0, p0

    .line 165
    move v2, v1

    .line 166
    :goto_7
    if-ge v2, v0, :cond_c

    .line 167
    .line 168
    aget-object v3, p0, v2

    .line 169
    .line 170
    invoke-virtual {v3, v1}, LR3/I;->y(Z)V

    .line 171
    .line 172
    .line 173
    add-int/lit8 v2, v2, 0x1

    .line 174
    .line 175
    goto :goto_7

    .line 176
    :cond_c
    :goto_8
    return-wide p1
.end method

.method public final t(LZ3/F;)V
    .locals 6

    .line 1
    iget-object v0, p0, LR3/F;->V:Lm4/b;

    .line 2
    .line 3
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, LZ3/F$b;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, LZ3/F$b;-><init>(J)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iput-object v0, p0, LR3/F;->e0:LZ3/F;

    .line 18
    .line 19
    invoke-interface {p1}, LZ3/F;->getDurationUs()J

    .line 20
    .line 21
    .line 22
    move-result-wide v3

    .line 23
    iput-wide v3, p0, LR3/F;->f0:J

    .line 24
    .line 25
    iget-boolean v0, p0, LR3/F;->n0:Z

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-interface {p1}, LZ3/F;->getDurationUs()J

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    cmp-long v0, v4, v1

    .line 35
    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    move v0, v3

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    :goto_1
    iput-boolean v0, p0, LR3/F;->g0:Z

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    const/4 v3, 0x7

    .line 46
    :cond_2
    iput v3, p0, LR3/F;->h0:I

    .line 47
    .line 48
    iget-boolean v1, p0, LR3/F;->a0:Z

    .line 49
    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    iget-wide v1, p0, LR3/F;->f0:J

    .line 53
    .line 54
    iget-object p0, p0, LR3/F;->g:LR3/G;

    .line 55
    .line 56
    invoke-virtual {p0, v1, v2, p1, v0}, LR3/G;->v(JLZ3/F;Z)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    invoke-virtual {p0}, LR3/F;->p()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final track(II)LZ3/M;
    .locals 1

    .line 1
    new-instance p2, LR3/F$d;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p2, p1, v0}, LR3/F$d;-><init>(IZ)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p2}, LR3/F;->s(LR3/F$d;)LZ3/M;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final u()V
    .locals 9

    .line 1
    new-instance v0, LR3/F$b;

    .line 2
    .line 3
    iget-object v2, p0, LR3/F;->a:Landroid/net/Uri;

    .line 4
    .line 5
    iget-object v3, p0, LR3/F;->b:LF3/f;

    .line 6
    .line 7
    iget-object v4, p0, LR3/F;->H:LR3/c;

    .line 8
    .line 9
    iget-object v6, p0, LR3/F;->L:LC3/n;

    .line 10
    .line 11
    move-object v5, p0

    .line 12
    move-object v1, p0

    .line 13
    invoke-direct/range {v0 .. v6}, LR3/F$b;-><init>(LR3/F;Landroid/net/Uri;LF3/f;LR3/c;LR3/F;LC3/n;)V

    .line 14
    .line 15
    .line 16
    iget-boolean p0, v1, LR3/F;->a0:Z

    .line 17
    .line 18
    if-eqz p0, :cond_3

    .line 19
    .line 20
    invoke-virtual {v1}, LR3/F;->o()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    invoke-static {p0}, LF3/m;->y(Z)V

    .line 25
    .line 26
    .line 27
    iget-wide v2, v1, LR3/F;->i0:J

    .line 28
    .line 29
    const-wide/high16 v4, -0x8000000000000000L

    .line 30
    .line 31
    cmp-long p0, v2, v4

    .line 32
    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-wide v2, v1, LR3/F;->f0:J

    .line 37
    .line 38
    :goto_0
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    cmp-long p0, v2, v4

    .line 44
    .line 45
    const/4 v6, 0x1

    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    iget-wide v7, v1, LR3/F;->p0:J

    .line 49
    .line 50
    cmp-long p0, v7, v2

    .line 51
    .line 52
    if-lez p0, :cond_1

    .line 53
    .line 54
    iput-boolean v6, v1, LR3/F;->s0:Z

    .line 55
    .line 56
    iput-wide v4, v1, LR3/F;->p0:J

    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    iget-object p0, v1, LR3/F;->e0:LZ3/F;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget-wide v2, v1, LR3/F;->p0:J

    .line 65
    .line 66
    invoke-interface {p0, v2, v3}, LZ3/F;->getSeekPoints(J)LZ3/F$a;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    iget-object p0, p0, LZ3/F$a;->a:LZ3/G;

    .line 71
    .line 72
    iget-wide v2, p0, LZ3/G;->b:J

    .line 73
    .line 74
    iget-wide v7, v1, LR3/F;->p0:J

    .line 75
    .line 76
    iget-object p0, v0, LR3/F$b;->f:LZ3/E;

    .line 77
    .line 78
    iput-wide v2, p0, LZ3/E;->a:J

    .line 79
    .line 80
    iput-wide v7, v0, LR3/F$b;->i:J

    .line 81
    .line 82
    iput-boolean v6, v0, LR3/F$b;->h:Z

    .line 83
    .line 84
    const/4 p0, 0x0

    .line 85
    iput-boolean p0, v0, LR3/F$b;->l:Z

    .line 86
    .line 87
    iget-object v2, v1, LR3/F;->X:[LR3/I;

    .line 88
    .line 89
    array-length v3, v2

    .line 90
    :goto_1
    if-ge p0, v3, :cond_2

    .line 91
    .line 92
    aget-object v6, v2, p0

    .line 93
    .line 94
    iget-wide v7, v1, LR3/F;->p0:J

    .line 95
    .line 96
    iput-wide v7, v6, LR3/I;->t:J

    .line 97
    .line 98
    add-int/lit8 p0, p0, 0x1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    iput-wide v4, v1, LR3/F;->p0:J

    .line 102
    .line 103
    :cond_3
    invoke-virtual {v1}, LR3/F;->m()I

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    iput p0, v1, LR3/F;->r0:I

    .line 108
    .line 109
    iget-object p0, v1, LR3/F;->d:LV3/i;

    .line 110
    .line 111
    iget v2, v1, LR3/F;->h0:I

    .line 112
    .line 113
    invoke-interface {p0, v2}, LV3/i;->getMinimumLoadableRetryCount(I)I

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    iget-object v2, v1, LR3/F;->y:LV3/j;

    .line 118
    .line 119
    invoke-virtual {v2, v0, v1, p0}, LV3/j;->d(LV3/j$d;LV3/j$a;I)V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public final v()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LR3/F;->k0:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LR3/F;->o()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method
