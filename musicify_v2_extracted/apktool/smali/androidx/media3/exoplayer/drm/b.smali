.class public final Landroidx/media3/exoplayer/drm/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/drm/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/b$e;,
        Landroidx/media3/exoplayer/drm/b$f;,
        Landroidx/media3/exoplayer/drm/b$a;,
        Landroidx/media3/exoplayer/drm/b$d;,
        Landroidx/media3/exoplayer/drm/b$c;,
        Landroidx/media3/exoplayer/drm/b$b;
    }
.end annotation


# instance fields
.field public final b:Ljava/util/UUID;

.field public final c:LF9/g;

.field public final d:Landroidx/media3/exoplayer/drm/x;

.field public final e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Z

.field public final g:[I

.field public final h:Z

.field public final i:Landroidx/media3/exoplayer/drm/b$e;

.field public final j:LV3/i;

.field public final k:Landroidx/media3/exoplayer/drm/b$f;

.field public final l:J

.field public final m:Ljava/util/ArrayList;

.field public final n:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/media3/exoplayer/drm/b$d;",
            ">;"
        }
    .end annotation
.end field

.field public final o:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/media3/exoplayer/drm/a;",
            ">;"
        }
    .end annotation
.end field

.field public p:I

.field public q:Landroidx/media3/exoplayer/drm/p;

.field public r:Landroidx/media3/exoplayer/drm/a;

.field public s:Landroidx/media3/exoplayer/drm/a;

.field public t:Landroid/os/Looper;

.field public u:Landroid/os/Handler;

.field public v:[B

.field public w:LJ3/R0;

.field public volatile x:Landroidx/media3/exoplayer/drm/b$b;


# direct methods
.method public constructor <init>(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/x;Ljava/util/HashMap;Z[IZLV3/i;)V
    .locals 3

    .line 1
    sget-object v0, Landroidx/media3/exoplayer/drm/t;->d:LF9/g;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget-object v1, Lz3/k;->c:Ljava/util/UUID;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    xor-int/lit8 v1, v1, 0x1

    .line 16
    .line 17
    const-string v2, "Use C.CLEARKEY_UUID instead"

    .line 18
    .line 19
    invoke-static {v2, v1}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/b;->b:Ljava/util/UUID;

    .line 23
    .line 24
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/b;->c:LF9/g;

    .line 25
    .line 26
    iput-object p2, p0, Landroidx/media3/exoplayer/drm/b;->d:Landroidx/media3/exoplayer/drm/x;

    .line 27
    .line 28
    iput-object p3, p0, Landroidx/media3/exoplayer/drm/b;->e:Ljava/util/HashMap;

    .line 29
    .line 30
    iput-boolean p4, p0, Landroidx/media3/exoplayer/drm/b;->f:Z

    .line 31
    .line 32
    iput-object p5, p0, Landroidx/media3/exoplayer/drm/b;->g:[I

    .line 33
    .line 34
    iput-boolean p6, p0, Landroidx/media3/exoplayer/drm/b;->h:Z

    .line 35
    .line 36
    iput-object p7, p0, Landroidx/media3/exoplayer/drm/b;->j:LV3/i;

    .line 37
    .line 38
    new-instance p1, Landroidx/media3/exoplayer/drm/b$e;

    .line 39
    .line 40
    invoke-direct {p1}, Landroidx/media3/exoplayer/drm/b$e;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/b;->i:Landroidx/media3/exoplayer/drm/b$e;

    .line 44
    .line 45
    new-instance p1, Landroidx/media3/exoplayer/drm/b$f;

    .line 46
    .line 47
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/drm/b$f;-><init>(Landroidx/media3/exoplayer/drm/b;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/b;->k:Landroidx/media3/exoplayer/drm/b$f;

    .line 51
    .line 52
    new-instance p1, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/b;->m:Ljava/util/ArrayList;

    .line 58
    .line 59
    new-instance p1, Ljava/util/IdentityHashMap;

    .line 60
    .line 61
    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-static {p1}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/b;->n:Ljava/util/Set;

    .line 69
    .line 70
    new-instance p1, Ljava/util/IdentityHashMap;

    .line 71
    .line 72
    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-static {p1}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/b;->o:Ljava/util/Set;

    .line 80
    .line 81
    const-wide/32 p1, 0x493e0

    .line 82
    .line 83
    .line 84
    iput-wide p1, p0, Landroidx/media3/exoplayer/drm/b;->l:J

    .line 85
    .line 86
    return-void
.end method

.method public static f(Landroidx/media3/exoplayer/drm/a;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->getError()Landroidx/media3/exoplayer/drm/f$a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    instance-of v0, p0, Landroid/media/ResourceBusyException;

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    invoke-static {p0}, Landroidx/media3/exoplayer/drm/m;->b(Ljava/lang/Throwable;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :cond_2
    :goto_1
    return v1
.end method

.method public static j(Lz3/p;Ljava/util/UUID;Z)Ljava/util/ArrayList;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget v1, p0, Lz3/p;->d:I

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    iget v2, p0, Lz3/p;->d:I

    .line 10
    .line 11
    if-ge v1, v2, :cond_4

    .line 12
    .line 13
    iget-object v2, p0, Lz3/p;->a:[Lz3/p$b;

    .line 14
    .line 15
    aget-object v2, v2, v1

    .line 16
    .line 17
    invoke-virtual {v2, p1}, Lz3/p$b;->a(Ljava/util/UUID;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    sget-object v3, Lz3/k;->d:Ljava/util/UUID;

    .line 24
    .line 25
    invoke-virtual {v3, p1}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    sget-object v3, Lz3/k;->c:Ljava/util/UUID;

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Lz3/p$b;->a(Ljava/util/UUID;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    :cond_0
    iget-object v3, v2, Lz3/p$b;->e:[B

    .line 40
    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    :cond_1
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    :cond_2
    sget-object v3, Lz3/k;->g:Ljava/util/UUID;

    .line 49
    .line 50
    iget-object v4, v2, Lz3/p$b;->b:Ljava/util/UUID;

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_3

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_4
    return-object v0
.end method


# virtual methods
.method public final a(Lz3/r;)I
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/drm/b;->m(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/b;->q:Landroidx/media3/exoplayer/drm/p;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/p;->f()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-object v2, p1, Lz3/r;->s:Lz3/p;

    .line 15
    .line 16
    if-nez v2, :cond_3

    .line 17
    .line 18
    iget-object p1, p1, Lz3/r;->o:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {p1}, Lz3/A;->h(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    move v2, v0

    .line 25
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/b;->g:[I

    .line 26
    .line 27
    array-length v4, v3

    .line 28
    const/4 v5, -0x1

    .line 29
    if-ge v2, v4, :cond_1

    .line 30
    .line 31
    aget v3, v3, v2

    .line 32
    .line 33
    if-ne v3, p1, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move v2, v5

    .line 40
    :goto_1
    if-eq v2, v5, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    return v0

    .line 44
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/b;->v:[B

    .line 45
    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_4
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/b;->b:Ljava/util/UUID;

    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    invoke-static {v2, p0, p1}, Landroidx/media3/exoplayer/drm/b;->j(Lz3/p;Ljava/util/UUID;Z)Ljava/util/ArrayList;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_5

    .line 61
    .line 62
    iget v3, v2, Lz3/p;->d:I

    .line 63
    .line 64
    if-ne v3, p1, :cond_8

    .line 65
    .line 66
    iget-object v3, v2, Lz3/p;->a:[Lz3/p$b;

    .line 67
    .line 68
    aget-object v0, v3, v0

    .line 69
    .line 70
    sget-object v3, Lz3/k;->c:Ljava/util/UUID;

    .line 71
    .line 72
    invoke-virtual {v0, v3}, Lz3/p$b;->a(Ljava/util/UUID;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_8

    .line 77
    .line 78
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string v3, "DrmInitData only contains common PSSH SchemeData. Assuming support for: "

    .line 81
    .line 82
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :cond_5
    iget-object p0, v2, Lz3/p;->c:Ljava/lang/String;

    .line 96
    .line 97
    if-eqz p0, :cond_9

    .line 98
    .line 99
    const-string v0, "cenc"

    .line 100
    .line 101
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_6

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_6
    const-string v0, "cbcs"

    .line 109
    .line 110
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_7

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_7
    const-string v0, "cbc1"

    .line 118
    .line 119
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_8

    .line 124
    .line 125
    const-string v0, "cens"

    .line 126
    .line 127
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    if-eqz p0, :cond_9

    .line 132
    .line 133
    :cond_8
    return p1

    .line 134
    :cond_9
    :goto_2
    return v1
.end method

.method public final b(Landroidx/media3/exoplayer/drm/j$a;Lz3/r;)Landroidx/media3/exoplayer/drm/f;
    .locals 6

    .line 1
    iget-object v5, p0, Landroidx/media3/exoplayer/drm/b;->v:[B

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v1, "acquireSession() prepareCallsCount: "

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v1, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, " format: "

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, " nonce: null"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/drm/b;->m(Z)V

    .line 37
    .line 38
    .line 39
    iget v1, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 40
    .line 41
    if-lez v1, :cond_0

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    :cond_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b;->t:Landroid/os/Looper;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/b;->t:Landroid/os/Looper;

    .line 53
    .line 54
    const/4 v4, 0x1

    .line 55
    move-object v0, p0

    .line 56
    move-object v2, p1

    .line 57
    move-object v3, p2

    .line 58
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/drm/b;->e(Landroid/os/Looper;Landroidx/media3/exoplayer/drm/j$a;Lz3/r;Z[B)Landroidx/media3/exoplayer/drm/f;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method

.method public final c(Landroidx/media3/exoplayer/drm/j$a;Lz3/r;)Landroidx/media3/exoplayer/drm/k$b;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b;->v:[B

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "preacquireSession() prepareCallsCount: "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v2, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, " format: "

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget v1, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 31
    .line 32
    if-lez v1, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v1, 0x0

    .line 37
    :goto_0
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/b;->t:Landroid/os/Looper;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    new-instance v1, Landroidx/media3/exoplayer/drm/b$d;

    .line 46
    .line 47
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/drm/b$d;-><init>(Landroidx/media3/exoplayer/drm/b;Landroidx/media3/exoplayer/drm/j$a;)V

    .line 48
    .line 49
    .line 50
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/b;->u:Landroid/os/Handler;

    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    new-instance p1, Landroidx/media3/exoplayer/drm/c;

    .line 56
    .line 57
    invoke-direct {p1, v1, p2, v0}, Landroidx/media3/exoplayer/drm/c;-><init>(Landroidx/media3/exoplayer/drm/b$d;Lz3/r;[B)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 61
    .line 62
    .line 63
    return-object v1
.end method

.method public final d(Landroid/os/Looper;LJ3/R0;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b;->t:Landroid/os/Looper;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/b;->t:Landroid/os/Looper;

    .line 7
    .line 8
    new-instance v0, Landroid/os/Handler;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/b;->u:Landroid/os/Handler;

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    :goto_0
    invoke-static {p1}, LF3/m;->y(Z)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/b;->u:Landroid/os/Handler;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    :goto_1
    monitor-exit p0

    .line 32
    iput-object p2, p0, Landroidx/media3/exoplayer/drm/b;->w:LJ3/R0;

    .line 33
    .line 34
    return-void

    .line 35
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw p1
.end method

.method public final e(Landroid/os/Looper;Landroidx/media3/exoplayer/drm/j$a;Lz3/r;Z[B)Landroidx/media3/exoplayer/drm/f;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/b;->x:Landroidx/media3/exoplayer/drm/b$b;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    new-instance v1, Landroidx/media3/exoplayer/drm/b$b;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/drm/b$b;-><init>(Landroidx/media3/exoplayer/drm/b;Landroid/os/Looper;)V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, Landroidx/media3/exoplayer/drm/b;->x:Landroidx/media3/exoplayer/drm/b$b;

    .line 12
    .line 13
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v1, "acquireSession() IN format: "

    .line 16
    .line 17
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, " offlineLicenseKeySetId: "

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    if-eqz p5, :cond_1

    .line 30
    .line 31
    invoke-static {p5, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const-string v2, "null"

    .line 37
    .line 38
    :goto_0
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p3, Lz3/r;->s:Lz3/p;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    if-nez p1, :cond_8

    .line 52
    .line 53
    iget-object p1, p3, Lz3/r;->o:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {p1}, Lz3/A;->h(Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    iget-object p2, p0, Landroidx/media3/exoplayer/drm/b;->q:Landroidx/media3/exoplayer/drm/p;

    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-interface {p2}, Landroidx/media3/exoplayer/drm/p;->f()I

    .line 65
    .line 66
    .line 67
    move-result p3

    .line 68
    if-ne p3, v1, :cond_2

    .line 69
    .line 70
    sget-boolean p3, Landroidx/media3/exoplayer/drm/q;->c:Z

    .line 71
    .line 72
    if-eqz p3, :cond_2

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_2
    iget-object p3, p0, Landroidx/media3/exoplayer/drm/b;->g:[I

    .line 76
    .line 77
    const/4 p5, 0x0

    .line 78
    :goto_1
    array-length v1, p3

    .line 79
    const/4 v3, -0x1

    .line 80
    if-ge p5, v1, :cond_4

    .line 81
    .line 82
    aget v1, p3, p5

    .line 83
    .line 84
    if-ne v1, p1, :cond_3

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_3
    add-int/2addr p5, v0

    .line 88
    goto :goto_1

    .line 89
    :cond_4
    move p5, v3

    .line 90
    :goto_2
    if-eq p5, v3, :cond_7

    .line 91
    .line 92
    invoke-interface {p2}, Landroidx/media3/exoplayer/drm/p;->f()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-ne p1, v0, :cond_5

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_5
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/b;->r:Landroidx/media3/exoplayer/drm/a;

    .line 100
    .line 101
    if-nez p1, :cond_6

    .line 102
    .line 103
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 104
    .line 105
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 106
    .line 107
    iget-object v5, p0, Landroidx/media3/exoplayer/drm/b;->v:[B

    .line 108
    .line 109
    const/4 v2, 0x1

    .line 110
    const/4 v3, 0x0

    .line 111
    move-object v0, p0

    .line 112
    move v4, p4

    .line 113
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/drm/b;->h(Ljava/util/List;ZLandroidx/media3/exoplayer/drm/j$a;Z[B)Landroidx/media3/exoplayer/drm/a;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    iget-object p1, v0, Landroidx/media3/exoplayer/drm/b;->m:Ljava/util/ArrayList;

    .line 118
    .line 119
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    iput-object p0, v0, Landroidx/media3/exoplayer/drm/b;->r:Landroidx/media3/exoplayer/drm/a;

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_6
    move-object v0, p0

    .line 126
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/drm/a;->c(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 127
    .line 128
    .line 129
    :goto_3
    iget-object v2, v0, Landroidx/media3/exoplayer/drm/b;->r:Landroidx/media3/exoplayer/drm/a;

    .line 130
    .line 131
    :cond_7
    :goto_4
    const-string p0, "acquireSession() OUT Content is not encrypted"

    .line 132
    .line 133
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-object v2

    .line 137
    :cond_8
    move-object v0, p0

    .line 138
    move v4, p4

    .line 139
    const/16 p0, 0x1773

    .line 140
    .line 141
    if-nez p5, :cond_a

    .line 142
    .line 143
    :try_start_0
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/drm/b;->i(Lz3/r;)Ljava/util/ArrayList;

    .line 144
    .line 145
    .line 146
    move-result-object p1
    :try_end_0
    .catch Landroidx/media3/exoplayer/drm/b$c; {:try_start_0 .. :try_end_0} :catch_0

    .line 147
    goto :goto_5

    .line 148
    :catch_0
    move-exception v0

    .line 149
    move-object p1, v0

    .line 150
    if-eqz p2, :cond_9

    .line 151
    .line 152
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/drm/j$a;->d(Ljava/lang/Exception;)V

    .line 153
    .line 154
    .line 155
    :cond_9
    new-instance p2, Landroidx/media3/exoplayer/drm/o;

    .line 156
    .line 157
    new-instance p3, Landroidx/media3/exoplayer/drm/f$a;

    .line 158
    .line 159
    invoke-direct {p3, p0, p1}, Landroidx/media3/exoplayer/drm/f$a;-><init>(ILjava/lang/Throwable;)V

    .line 160
    .line 161
    .line 162
    invoke-direct {p2, p3}, Landroidx/media3/exoplayer/drm/o;-><init>(Landroidx/media3/exoplayer/drm/f$a;)V

    .line 163
    .line 164
    .line 165
    return-object p2

    .line 166
    :cond_a
    move-object p1, v2

    .line 167
    :goto_5
    new-instance p4, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    const-string v3, "acquireSession() multiSession: "

    .line 170
    .line 171
    invoke-direct {p4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    iget-boolean v3, v0, Landroidx/media3/exoplayer/drm/b;->f:Z

    .line 175
    .line 176
    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p4

    .line 183
    invoke-static {p4}, LC3/x;->b(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    iget-boolean p4, v0, Landroidx/media3/exoplayer/drm/b;->f:Z

    .line 187
    .line 188
    if-nez p4, :cond_b

    .line 189
    .line 190
    iget-object v2, v0, Landroidx/media3/exoplayer/drm/b;->s:Landroidx/media3/exoplayer/drm/a;

    .line 191
    .line 192
    goto :goto_7

    .line 193
    :cond_b
    const-string p4, "acquireSession() Only use an existing session if it has matching init data"

    .line 194
    .line 195
    invoke-static {p4}, LC3/x;->b(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    iget-object p4, v0, Landroidx/media3/exoplayer/drm/b;->m:Ljava/util/ArrayList;

    .line 199
    .line 200
    invoke-virtual {p4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 201
    .line 202
    .line 203
    move-result-object p4

    .line 204
    :cond_c
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    if-eqz v3, :cond_e

    .line 209
    .line 210
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    check-cast v3, Landroidx/media3/exoplayer/drm/a;

    .line 215
    .line 216
    iget-object v5, v3, Landroidx/media3/exoplayer/drm/a;->a:Ljava/util/List;

    .line 217
    .line 218
    invoke-static {v5, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v5

    .line 222
    if-eqz v5, :cond_c

    .line 223
    .line 224
    invoke-virtual {v3}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 225
    .line 226
    .line 227
    iget-object v5, v3, Landroidx/media3/exoplayer/drm/a;->x:[B

    .line 228
    .line 229
    if-eqz v5, :cond_d

    .line 230
    .line 231
    if-eqz p5, :cond_d

    .line 232
    .line 233
    invoke-static {p5, v5}, Ljava/util/Arrays;->equals([B[B)Z

    .line 234
    .line 235
    .line 236
    move-result v5

    .line 237
    if-eqz v5, :cond_c

    .line 238
    .line 239
    new-instance p4, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    const-string v2, "acquireSession() FOUND with same offlineLicenseKeySetId: "

    .line 242
    .line 243
    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-static {p5, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object p4

    .line 257
    invoke-static {p4}, LC3/x;->b(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    goto :goto_6

    .line 261
    :cond_d
    const-string p4, "acquireSession() found session!"

    .line 262
    .line 263
    invoke-static {p4}, LC3/x;->b(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    :goto_6
    move-object v2, v3

    .line 267
    :cond_e
    :goto_7
    if-nez v2, :cond_12

    .line 268
    .line 269
    if-eqz p5, :cond_f

    .line 270
    .line 271
    :try_start_1
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/drm/b;->i(Lz3/r;)Ljava/util/ArrayList;

    .line 272
    .line 273
    .line 274
    move-result-object p1
    :try_end_1
    .catch Landroidx/media3/exoplayer/drm/b$c; {:try_start_1 .. :try_end_1} :catch_1

    .line 275
    :cond_f
    move-object v1, p1

    .line 276
    goto :goto_8

    .line 277
    :catch_1
    move-exception v0

    .line 278
    move-object p1, v0

    .line 279
    if-eqz p2, :cond_10

    .line 280
    .line 281
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/drm/j$a;->d(Ljava/lang/Exception;)V

    .line 282
    .line 283
    .line 284
    :cond_10
    new-instance p2, Landroidx/media3/exoplayer/drm/o;

    .line 285
    .line 286
    new-instance p3, Landroidx/media3/exoplayer/drm/f$a;

    .line 287
    .line 288
    invoke-direct {p3, p0, p1}, Landroidx/media3/exoplayer/drm/f$a;-><init>(ILjava/lang/Throwable;)V

    .line 289
    .line 290
    .line 291
    invoke-direct {p2, p3}, Landroidx/media3/exoplayer/drm/o;-><init>(Landroidx/media3/exoplayer/drm/f$a;)V

    .line 292
    .line 293
    .line 294
    return-object p2

    .line 295
    :goto_8
    const-string p0, "acquireSession() create a new session"

    .line 296
    .line 297
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    const/4 v2, 0x0

    .line 301
    move-object v3, p2

    .line 302
    move-object v5, p5

    .line 303
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/drm/b;->h(Ljava/util/List;ZLandroidx/media3/exoplayer/drm/j$a;Z[B)Landroidx/media3/exoplayer/drm/a;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    iget-boolean p1, v0, Landroidx/media3/exoplayer/drm/b;->f:Z

    .line 308
    .line 309
    if-nez p1, :cond_11

    .line 310
    .line 311
    iput-object p0, v0, Landroidx/media3/exoplayer/drm/b;->s:Landroidx/media3/exoplayer/drm/a;

    .line 312
    .line 313
    :cond_11
    iget-object p1, v0, Landroidx/media3/exoplayer/drm/b;->m:Ljava/util/ArrayList;

    .line 314
    .line 315
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    return-object p0

    .line 319
    :cond_12
    move-object v3, p2

    .line 320
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/drm/a;->c(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 321
    .line 322
    .line 323
    return-object v2
.end method

.method public final g(Ljava/util/List;ZLandroidx/media3/exoplayer/drm/j$a;[B)Landroidx/media3/exoplayer/drm/a;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v7, p2

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/media3/exoplayer/drm/b;->q:Landroidx/media3/exoplayer/drm/p;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-boolean v1, v0, Landroidx/media3/exoplayer/drm/b;->h:Z

    .line 11
    .line 12
    or-int v6, v1, v7

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v2, "createAndAcquireSession() IN isPlaceholderSession: "

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, "sessionKeepaliveMs: "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget-wide v14, v0, Landroidx/media3/exoplayer/drm/b;->l:J

    .line 30
    .line 31
    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Landroidx/media3/exoplayer/drm/a;

    .line 42
    .line 43
    iget-object v2, v0, Landroidx/media3/exoplayer/drm/b;->q:Landroidx/media3/exoplayer/drm/p;

    .line 44
    .line 45
    iget-object v11, v0, Landroidx/media3/exoplayer/drm/b;->t:Landroid/os/Looper;

    .line 46
    .line 47
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    iget-object v13, v0, Landroidx/media3/exoplayer/drm/b;->w:LJ3/R0;

    .line 51
    .line 52
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    iget-object v9, v0, Landroidx/media3/exoplayer/drm/b;->e:Ljava/util/HashMap;

    .line 56
    .line 57
    iget-object v10, v0, Landroidx/media3/exoplayer/drm/b;->d:Landroidx/media3/exoplayer/drm/x;

    .line 58
    .line 59
    iget-object v12, v0, Landroidx/media3/exoplayer/drm/b;->j:LV3/i;

    .line 60
    .line 61
    move-object v3, v1

    .line 62
    iget-object v1, v0, Landroidx/media3/exoplayer/drm/b;->b:Ljava/util/UUID;

    .line 63
    .line 64
    move-object v4, v3

    .line 65
    iget-object v3, v0, Landroidx/media3/exoplayer/drm/b;->i:Landroidx/media3/exoplayer/drm/b$e;

    .line 66
    .line 67
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/b;->k:Landroidx/media3/exoplayer/drm/b$f;

    .line 68
    .line 69
    move-object v5, v4

    .line 70
    move-object v4, v0

    .line 71
    move-object v0, v5

    .line 72
    move-object/from16 v5, p1

    .line 73
    .line 74
    move-object/from16 v8, p4

    .line 75
    .line 76
    invoke-direct/range {v0 .. v13}, Landroidx/media3/exoplayer/drm/a;-><init>(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p;Landroidx/media3/exoplayer/drm/a$a;Landroidx/media3/exoplayer/drm/a$b;Ljava/util/List;ZZ[BLjava/util/HashMap;Landroidx/media3/exoplayer/drm/x;Landroid/os/Looper;LV3/i;LJ3/R0;)V

    .line 77
    .line 78
    .line 79
    const-string v1, "createAndAcquireSession() acquire the session..."

    .line 80
    .line 81
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    move-object/from16 v1, p3

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/drm/a;->c(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 87
    .line 88
    .line 89
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    cmp-long v1, v14, v1

    .line 95
    .line 96
    if-eqz v1, :cond_0

    .line 97
    .line 98
    const-string v1, "createAndAcquireSession() aquire the session more than once to keep it alive"

    .line 99
    .line 100
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const/4 v1, 0x0

    .line 104
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/drm/a;->c(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 105
    .line 106
    .line 107
    :cond_0
    const-string v1, "createAndAcquireSession() OUT"

    .line 108
    .line 109
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    return-object v0
.end method

.method public final h(Ljava/util/List;ZLandroidx/media3/exoplayer/drm/j$a;Z[B)Landroidx/media3/exoplayer/drm/a;
    .locals 9

    .line 1
    const-string v0, "createAndAcquireSessionWithRetry() IN"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, p3, p5}, Landroidx/media3/exoplayer/drm/b;->g(Ljava/util/List;ZLandroidx/media3/exoplayer/drm/j$a;[B)Landroidx/media3/exoplayer/drm/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Landroidx/media3/exoplayer/drm/b;->f(Landroidx/media3/exoplayer/drm/a;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    iget-wide v4, p0, Landroidx/media3/exoplayer/drm/b;->l:J

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    iget-object v7, p0, Landroidx/media3/exoplayer/drm/b;->o:Ljava/util/Set;

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-interface {v7}, Ljava/util/Set;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    invoke-static {v7}, LUf/L;->y(Ljava/util/Collection;)LUf/L;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, LUf/C;->r()LUf/z0;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    if-eqz v8, :cond_0

    .line 45
    .line 46
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    check-cast v8, Landroidx/media3/exoplayer/drm/f;

    .line 51
    .line 52
    invoke-interface {v8, v6}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/drm/a;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 57
    .line 58
    .line 59
    cmp-long v1, v4, v2

    .line 60
    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    invoke-virtual {v0, v6}, Landroidx/media3/exoplayer/drm/a;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p5}, Landroidx/media3/exoplayer/drm/b;->g(Ljava/util/List;ZLandroidx/media3/exoplayer/drm/j$a;[B)Landroidx/media3/exoplayer/drm/a;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :cond_2
    invoke-static {v0}, Landroidx/media3/exoplayer/drm/b;->f(Landroidx/media3/exoplayer/drm/a;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_5

    .line 75
    .line 76
    if-eqz p4, :cond_5

    .line 77
    .line 78
    iget-object p4, p0, Landroidx/media3/exoplayer/drm/b;->n:Ljava/util/Set;

    .line 79
    .line 80
    invoke-interface {p4}, Ljava/util/Set;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result p4

    .line 84
    if-nez p4, :cond_5

    .line 85
    .line 86
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/b;->l()V

    .line 87
    .line 88
    .line 89
    invoke-interface {v7}, Ljava/util/Set;->isEmpty()Z

    .line 90
    .line 91
    .line 92
    move-result p4

    .line 93
    if-nez p4, :cond_3

    .line 94
    .line 95
    invoke-static {v7}, LUf/L;->y(Ljava/util/Collection;)LUf/L;

    .line 96
    .line 97
    .line 98
    move-result-object p4

    .line 99
    invoke-virtual {p4}, LUf/C;->r()LUf/z0;

    .line 100
    .line 101
    .line 102
    move-result-object p4

    .line 103
    :goto_1
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_3

    .line 108
    .line 109
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    check-cast v1, Landroidx/media3/exoplayer/drm/f;

    .line 114
    .line 115
    invoke-interface {v1, v6}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_3
    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/drm/a;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 120
    .line 121
    .line 122
    cmp-long p4, v4, v2

    .line 123
    .line 124
    if-eqz p4, :cond_4

    .line 125
    .line 126
    invoke-virtual {v0, v6}, Landroidx/media3/exoplayer/drm/a;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 127
    .line 128
    .line 129
    :cond_4
    invoke-virtual {p0, p1, p2, p3, p5}, Landroidx/media3/exoplayer/drm/b;->g(Ljava/util/List;ZLandroidx/media3/exoplayer/drm/j$a;[B)Landroidx/media3/exoplayer/drm/a;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    :cond_5
    const-string p0, "createAndAcquireSessionWithRetry() OUT"

    .line 134
    .line 135
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    return-object v0
.end method

.method public final i(Lz3/r;)Ljava/util/ArrayList;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/b$c;
        }
    .end annotation

    .line 1
    iget-object p1, p1, Lz3/r;->s:Lz3/p;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/b;->b:Ljava/util/UUID;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {p1, p0, v0}, Landroidx/media3/exoplayer/drm/b;->j(Lz3/p;Ljava/util/UUID;Z)Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v1, "acquireSession() numOfSchemeDatas: "

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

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
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_0
    const-string p1, "acquireSession() OUT MissingSchemeDataException"

    .line 42
    .line 43
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance p1, Landroidx/media3/exoplayer/drm/b$c;

    .line 47
    .line 48
    new-instance v0, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    const-string v1, "Media does not support uuid: "

    .line 51
    .line 52
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p1
.end method

.method public final k()V
    .locals 1

    .line 1
    const-string v0, "maybeReleaseMediaDrm()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b;->q:Landroidx/media3/exoplayer/drm/p;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget v0, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b;->m:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b;->n:Ljava/util/Set;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b;->q:Landroidx/media3/exoplayer/drm/p;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/p;->release()V

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/b;->q:Landroidx/media3/exoplayer/drm/p;

    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public final l()V
    .locals 1

    .line 1
    const-string v0, "releaseAllPreacquiredSessions()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/b;->n:Ljava/util/Set;

    .line 7
    .line 8
    invoke-static {p0}, LUf/L;->y(Ljava/util/Collection;)LUf/L;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, LUf/C;->r()LUf/z0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroidx/media3/exoplayer/drm/b$d;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroidx/media3/exoplayer/drm/b$d;->release()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method public final m(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/b;->t:Landroid/os/Looper;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string p1, "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread."

    .line 13
    .line 14
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b;->t:Landroid/os/Looper;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eq p1, v0, :cond_1

    .line 32
    .line 33
    new-instance p1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    const-string v0, "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: "

    .line 36
    .line 37
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v0, "\nExpected thread: "

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/b;->t:Landroid/os/Looper;

    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 74
    .line 75
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-static {p0, p1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void
.end method

.method public final prepare()V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "prepare() prepareCallsCount: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " sessionKeepaliveMs: "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, Landroidx/media3/exoplayer/drm/b;->l:J

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/drm/b;->m(Z)V

    .line 32
    .line 33
    .line 34
    iget v0, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 35
    .line 36
    add-int/lit8 v3, v0, 0x1

    .line 37
    .line 38
    iput v3, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    goto/16 :goto_4

    .line 43
    .line 44
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b;->q:Landroidx/media3/exoplayer/drm/p;

    .line 45
    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    new-instance v0, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    const-string v1, "prepare() aquireExoMediaDrm uuid: "

    .line 51
    .line 52
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/b;->b:Ljava/util/UUID;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b;->c:LF9/g;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    :try_start_0
    new-instance v0, Landroidx/media3/exoplayer/drm/t;

    .line 73
    .line 74
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/drm/t;-><init>(Ljava/util/UUID;)V
    :try_end_0
    .catch Landroid/media/UnsupportedSchemeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :catch_0
    move-exception v0

    .line 79
    goto :goto_0

    .line 80
    :catch_1
    move-exception v0

    .line 81
    goto :goto_1

    .line 82
    :goto_0
    :try_start_1
    new-instance v2, Landroidx/media3/exoplayer/drm/z;

    .line 83
    .line 84
    invoke-direct {v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    throw v2

    .line 88
    :goto_1
    new-instance v2, Landroidx/media3/exoplayer/drm/z;

    .line 89
    .line 90
    invoke-direct {v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    throw v2
    :try_end_1
    .catch Landroidx/media3/exoplayer/drm/z; {:try_start_1 .. :try_end_1} :catch_2

    .line 94
    :catch_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v2, "Failed to instantiate a FrameworkMediaDrm for uuid: "

    .line 97
    .line 98
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v1, "."

    .line 105
    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {v0}, LC3/x;->d(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    new-instance v0, Landroidx/media3/exoplayer/drm/n;

    .line 117
    .line 118
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 119
    .line 120
    .line 121
    :goto_2
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/b;->q:Landroidx/media3/exoplayer/drm/p;

    .line 122
    .line 123
    new-instance v1, Landroidx/media3/exoplayer/drm/b$a;

    .line 124
    .line 125
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/drm/b$a;-><init>(Landroidx/media3/exoplayer/drm/b;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/drm/p;->e(Landroidx/media3/exoplayer/drm/b$a;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_1
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    cmp-long v0, v1, v3

    .line 138
    .line 139
    if-eqz v0, :cond_2

    .line 140
    .line 141
    const-string v0, "prepare() reacquire the keepalive for any active session"

    .line 142
    .line 143
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    const/4 v0, 0x0

    .line 147
    :goto_3
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/b;->m:Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-ge v0, v2, :cond_2

    .line 154
    .line 155
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    check-cast v1, Landroidx/media3/exoplayer/drm/a;

    .line 160
    .line 161
    const/4 v2, 0x0

    .line 162
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/drm/a;->c(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 163
    .line 164
    .line 165
    add-int/lit8 v0, v0, 0x1

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_2
    :goto_4
    return-void
.end method

.method public final release()V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "release() prepareCallsCount: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " sessionKeepaliveMs: "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, Landroidx/media3/exoplayer/drm/b;->l:J

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/drm/b;->m(Z)V

    .line 32
    .line 33
    .line 34
    iget v3, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 35
    .line 36
    sub-int/2addr v3, v0

    .line 37
    iput v3, p0, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 38
    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    cmp-long v0, v1, v3

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    new-instance v0, Ljava/util/ArrayList;

    .line 52
    .line 53
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/b;->m:Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 56
    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-ge v1, v2, :cond_1

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Landroidx/media3/exoplayer/drm/a;

    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/drm/a;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 73
    .line 74
    .line 75
    add-int/lit8 v1, v1, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/b;->l()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/b;->k()V

    .line 82
    .line 83
    .line 84
    return-void
.end method
