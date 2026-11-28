.class public LV3/z;
.super Lx3/c;
.source "SourceFile"


# instance fields
.field public C2:Z

.field public p2:Lcom/fasterxml/jackson/core/s;

.field public q2:LV3/r;

.field public x2:Lcom/fasterxml/jackson/core/p;

.field public y2:Z


# direct methods
.method public constructor <init>(LG3/m;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LV3/z;-><init>(LG3/m;Lcom/fasterxml/jackson/core/s;)V

    return-void
.end method

.method public constructor <init>(LG3/m;Lcom/fasterxml/jackson/core/s;)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, Lx3/c;-><init>(I)V

    .line 5
    iput-object p2, p0, LV3/z;->p2:Lcom/fasterxml/jackson/core/s;

    .line 6
    invoke-virtual {p1}, LG3/m;->y()Z

    move-result p2

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    .line 7
    sget-object p2, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    iput-object p2, p0, LV3/z;->x2:Lcom/fasterxml/jackson/core/p;

    .line 8
    new-instance p2, LV3/r$a;

    invoke-direct {p2, p1, v0}, LV3/r$a;-><init>(LG3/m;LV3/r;)V

    iput-object p2, p0, LV3/z;->q2:LV3/r;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, LG3/m;->x()Z

    move-result p2

    if-eqz p2, :cond_1

    .line 10
    sget-object p2, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    iput-object p2, p0, LV3/z;->x2:Lcom/fasterxml/jackson/core/p;

    .line 11
    new-instance p2, LV3/r$b;

    invoke-direct {p2, p1, v0}, LV3/r$b;-><init>(LG3/m;LV3/r;)V

    iput-object p2, p0, LV3/z;->q2:LV3/r;

    goto :goto_0

    .line 12
    :cond_1
    new-instance p2, LV3/r$c;

    invoke-direct {p2, p1, v0}, LV3/r$c;-><init>(LG3/m;LV3/r;)V

    iput-object p2, p0, LV3/z;->q2:LV3/r;

    :goto_0
    return-void
.end method


# virtual methods
.method public A1()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-boolean v0, p0, LV3/z;->C2:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LV3/z;->J4()LG3/m;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, LG3/m;->a1()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, LV3/w;

    .line 18
    .line 19
    invoke-virtual {v0}, LV3/w;->u1()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    invoke-virtual {v0}, LG3/m;->P0()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    check-cast v0, LV3/d;

    .line 31
    .line 32
    invoke-virtual {v0}, LV3/d;->i0()[B

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0

    .line 37
    :cond_1
    const/4 v0, 0x0

    .line 38
    return-object v0
.end method

.method public A3()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LV3/z;->C2:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LV3/z;->J4()LG3/m;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, LV3/u;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, LV3/u;

    .line 14
    .line 15
    invoke-virtual {v0}, LV3/u;->t1()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public F2()Ljava/lang/String;
    .locals 3

    .line 1
    iget-boolean v0, p0, LV3/z;->C2:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    sget-object v0, LV3/z$a;->a:[I

    .line 8
    .line 9
    iget-object v2, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    aget v0, v0, v2

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    if-eq v0, v2, :cond_6

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    if-eq v0, v2, :cond_5

    .line 22
    .line 23
    const/4 v2, 0x3

    .line 24
    if-eq v0, v2, :cond_4

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    if-eq v0, v2, :cond_4

    .line 28
    .line 29
    const/4 v2, 0x5

    .line 30
    if-eq v0, v2, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p0}, LV3/z;->J4()LG3/m;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0}, LG3/m;->P0()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    invoke-virtual {v0}, LG3/m;->d0()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0

    .line 50
    :cond_2
    :goto_0
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 51
    .line 52
    if-nez v0, :cond_3

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->c()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    :goto_1
    return-object v1

    .line 60
    :cond_4
    invoke-virtual {p0}, LV3/z;->J4()LG3/m;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, LG3/m;->e1()Ljava/lang/Number;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    return-object v0

    .line 73
    :cond_5
    invoke-virtual {p0}, LV3/z;->J4()LG3/m;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, LG3/m;->o1()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    return-object v0

    .line 82
    :cond_6
    iget-object v0, p0, LV3/z;->q2:LV3/r;

    .line 83
    .line 84
    invoke-virtual {v0}, LV3/r;->b()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    return-object v0
.end method

.method public H1()F
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->K4()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LG3/m;->o0()D

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    double-to-float v0, v0

    .line 10
    return v0
.end method

.method public H2()[C
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->F2()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public H3()Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LV3/z;->x2:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 7
    .line 8
    iput-object v1, p0, LV3/z;->x2:Lcom/fasterxml/jackson/core/p;

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    iget-boolean v0, p0, LV3/z;->y2:Z

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v0, :cond_5

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, LV3/z;->y2:Z

    .line 18
    .line 19
    iget-object v0, p0, LV3/z;->q2:LV3/r;

    .line 20
    .line 21
    invoke-virtual {v0}, LV3/r;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 28
    .line 29
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 30
    .line 31
    if-ne v0, v1, :cond_1

    .line 32
    .line 33
    sget-object v0, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 37
    .line 38
    :goto_0
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_2
    iget-object v0, p0, LV3/z;->q2:LV3/r;

    .line 42
    .line 43
    invoke-virtual {v0}, LV3/r;->v()LV3/r;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, LV3/z;->q2:LV3/r;

    .line 48
    .line 49
    invoke-virtual {v0}, LV3/r;->w()Lcom/fasterxml/jackson/core/p;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 54
    .line 55
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 56
    .line 57
    if-eq v0, v1, :cond_3

    .line 58
    .line 59
    sget-object v1, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 60
    .line 61
    if-ne v0, v1, :cond_4

    .line 62
    .line 63
    :cond_3
    iput-boolean v2, p0, LV3/z;->y2:Z

    .line 64
    .line 65
    :cond_4
    return-object v0

    .line 66
    :cond_5
    iget-object v0, p0, LV3/z;->q2:LV3/r;

    .line 67
    .line 68
    if-nez v0, :cond_6

    .line 69
    .line 70
    iput-boolean v2, p0, LV3/z;->C2:Z

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_6
    invoke-virtual {v0}, LV3/r;->w()Lcom/fasterxml/jackson/core/p;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 78
    .line 79
    if-eqz v0, :cond_9

    .line 80
    .line 81
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 82
    .line 83
    if-eq v0, v1, :cond_7

    .line 84
    .line 85
    sget-object v1, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 86
    .line 87
    if-ne v0, v1, :cond_8

    .line 88
    .line 89
    :cond_7
    iput-boolean v2, p0, LV3/z;->y2:Z

    .line 90
    .line 91
    :cond_8
    return-object v0

    .line 92
    :cond_9
    iget-object v0, p0, LV3/z;->q2:LV3/r;

    .line 93
    .line 94
    invoke-virtual {v0}, LV3/r;->t()Lcom/fasterxml/jackson/core/p;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 99
    .line 100
    iget-object v0, p0, LV3/z;->q2:LV3/r;

    .line 101
    .line 102
    invoke-virtual {v0}, LV3/r;->u()LV3/r;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iput-object v0, p0, LV3/z;->q2:LV3/r;

    .line 107
    .line 108
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 109
    .line 110
    return-object v0
.end method

.method public J3(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV3/z;->q2:LV3/r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LV3/r;->y(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public J4()LG3/m;
    .locals 1

    .line 1
    iget-boolean v0, p0, LV3/z;->C2:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LV3/z;->q2:LV3/r;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, LV3/r;->s()LG3/m;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method

.method public K4()LG3/m;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->J4()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, LG3/m;->Z0()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object v0

    .line 15
    :cond_1
    :goto_0
    if-nez v0, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_2
    invoke-interface {v0}, Lcom/fasterxml/jackson/core/A;->l()Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "Current token ("

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v0, ") not numeric, cannot use numeric value accessors"

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/l;->j(Ljava/lang/String;)Lcom/fasterxml/jackson/core/k;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    throw v0
.end method

.method public L2()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->F2()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public M3(Lcom/fasterxml/jackson/core/a;Ljava/io/OutputStream;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LV3/z;->y0(Lcom/fasterxml/jackson/core/a;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    array-length v1, p1

    .line 9
    invoke-virtual {p2, p1, v0, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 10
    .line 11
    .line 12
    array-length p1, p1

    .line 13
    return p1

    .line 14
    :cond_0
    return v0
.end method

.method public N0()Lcom/fasterxml/jackson/core/s;
    .locals 1

    .line 1
    iget-object v0, p0, LV3/z;->p2:Lcom/fasterxml/jackson/core/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public P0()Lcom/fasterxml/jackson/core/j;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/j;->g:Lcom/fasterxml/jackson/core/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public P1()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->K4()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LV3/u;

    .line 6
    .line 7
    invoke-virtual {v0}, LV3/u;->k0()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lx3/c;->C4()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0}, LV3/u;->M0()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0
.end method

.method public P2()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public S0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LV3/z;->q2:LV3/r;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, LV3/r;->b()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    return-object v0
.end method

.method public T2()Lcom/fasterxml/jackson/core/j;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/j;->g:Lcom/fasterxml/jackson/core/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public V1()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->K4()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LV3/u;

    .line 6
    .line 7
    invoke-virtual {v0}, LV3/u;->l0()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lx3/c;->F4()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0}, LV3/u;->d1()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    return-wide v0
.end method

.method public W3(Lcom/fasterxml/jackson/core/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV3/z;->p2:Lcom/fasterxml/jackson/core/s;

    .line 2
    .line 3
    return-void
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LV3/z;->C2:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LV3/z;->C2:Z

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LV3/z;->q2:LV3/r;

    .line 10
    .line 11
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public d4()Lcom/fasterxml/jackson/core/l;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    iput-boolean v2, p0, LV3/z;->y2:Z

    .line 9
    .line 10
    sget-object v0, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 11
    .line 12
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    iput-boolean v2, p0, LV3/z;->y2:Z

    .line 20
    .line 21
    sget-object v0, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 22
    .line 23
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    :cond_1
    :goto_0
    return-object p0
.end method

.method public isClosed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LV3/z;->C2:Z

    .line 2
    .line 3
    return v0
.end method

.method public j2()Lcom/fasterxml/jackson/core/l$b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->K4()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-interface {v0}, Lcom/fasterxml/jackson/core/A;->i()Lcom/fasterxml/jackson/core/l$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :goto_0
    return-object v0
.end method

.method public j4()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lx3/c;->y4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public k2()Ljava/lang/Number;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->K4()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LG3/m;->e1()Ljava/lang/Number;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public p0()Ljava/math/BigInteger;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->K4()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LG3/m;->h0()Ljava/math/BigInteger;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public q1()Ljava/math/BigDecimal;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->K4()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LG3/m;->m0()Ljava/math/BigDecimal;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public t2()Lcom/fasterxml/jackson/core/o;
    .locals 1

    .line 1
    iget-object v0, p0, LV3/z;->q2:LV3/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public t3()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    sget-object v0, LI3/l;->a:Lcom/fasterxml/jackson/core/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public y0(Lcom/fasterxml/jackson/core/a;)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->J4()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    instance-of v1, v0, LV3/y;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, LV3/y;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LV3/y;->u1(Lcom/fasterxml/jackson/core/a;)[B

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-virtual {v0}, LG3/m;->i0()[B

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method public y1()D
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/z;->K4()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LG3/m;->o0()D

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method
