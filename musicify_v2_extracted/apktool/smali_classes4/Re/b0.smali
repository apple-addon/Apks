.class public final LRe/b0;
.super LRe/j0;
.source "MusicApp"


# instance fields
.field public H:Ljava/lang/String;

.field public L:Ljava/lang/String;

.field public M:J

.field public Q:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:I

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:J

.field public j:J

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public l:Ljava/lang/String;

.field public x:I

.field public y:Ljava/lang/String;


# virtual methods
.method public final m()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final p()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/b0;->c:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LRe/b0;->c:Ljava/lang/String;

    .line 10
    .line 11
    return-object p0
.end method

.method public final q()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRe/b0;->y:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, LRe/b0;->y:Ljava/lang/String;

    .line 13
    .line 14
    return-object p0
.end method

.method public final r()V
    .locals 4

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LRe/x0;->s()LRe/y1;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, LRe/y1$a;->zzb:LRe/y1$a;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, LRe/y1;->i(LRe/y1$a;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "Analytics Storage consent is not granted"

    .line 25
    .line 26
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/16 v0, 0x10

    .line 34
    .line 35
    new-array v0, v0, [B

    .line 36
    .line 37
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, LRe/o4;->v0()Ljava/security/SecureRandom;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1, v0}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 46
    .line 47
    .line 48
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 49
    .line 50
    new-instance v2, Ljava/math/BigInteger;

    .line 51
    .line 52
    const/4 v3, 0x1

    .line 53
    invoke-direct {v2, v3, v0}, Ljava/math/BigInteger;-><init>(I[B)V

    .line 54
    .line 55
    .line 56
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v2, "%032x"

    .line 61
    .line 62
    invoke-static {v1, v2, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :goto_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-nez v0, :cond_1

    .line 71
    .line 72
    const-string v2, "null"

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    const-string v2, "not null"

    .line 76
    .line 77
    :goto_1
    const-string v3, "Resetting session stitching token to "

    .line 78
    .line 79
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    iget-object v1, v1, LRe/m0;->y:LRe/o0;

    .line 84
    .line 85
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, LRe/b0;->L:Ljava/lang/String;

    .line 89
    .line 90
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 91
    .line 92
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 98
    .line 99
    .line 100
    move-result-wide v0

    .line 101
    iput-wide v0, p0, LRe/b0;->M:J

    .line 102
    .line 103
    return-void
.end method
