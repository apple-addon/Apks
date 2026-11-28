.class public abstract Lvb/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llb/b;


# static fields
.field public static final C:S = 0x2s

.field public static final C1:I = 0x20000000

.field public static final D:S = 0x3s

.field public static final E:S = 0x4s

.field public static final H:S = 0x5s

.field public static final I:S = 0x6s

.field public static final K:S = 0x7s

.field public static final L:S = 0x8s

.field public static final M:S = 0x9s

.field public static final O:S = 0xas

.field public static final Q:S = 0xbs

.field public static final T:S = 0xcs

.field public static final X:S = 0xds

.field public static final Y:S = 0xes

.field public static final Z:S = 0xfs

.field public static final b1:S = 0x11s

.field public static final g1:S = 0x12s

.field public static final h1:I = 0x1

.field public static final k0:S = 0x10s

.field public static final k1:I = 0x2

.field public static final p1:I = 0x4

.field public static final q1:I = 0x8

.field public static final x1:I = 0x70

.field public static final y:S = 0x0s

.field public static final y1:I = 0x10000000

.field public static final z:S = 0x1s


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:[B

.field public h:Lvb/i;

.field public i:Ldb/i;

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:Z

.field public p:I

.field public q:J

.field public r:J

.field public s:J

.field public t:B

.field public u:[B

.field public v:Z

.field public w:[B

.field public x:Lvb/b;


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x10

    .line 2
    new-array v0, v0, [B

    iput-object v0, p0, Lvb/b;->g:[B

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lvb/b;->h:Lvb/i;

    .line 4
    iput-object p1, p0, Lvb/b;->i:Ldb/i;

    return-void
.end method

.method public constructor <init>(Ldb/i;I)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x10

    .line 6
    new-array v0, v0, [B

    iput-object v0, p0, Lvb/b;->g:[B

    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lvb/b;->h:Lvb/i;

    .line 8
    iput-object p1, p0, Lvb/b;->i:Ldb/i;

    .line 9
    iput p2, p0, Lvb/b;->a:I

    return-void
.end method

.method public static final U0(I)I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lvb/b;->V0(II)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static final V0(II)I
    .locals 1

    .line 1
    rem-int/lit8 v0, p0, 0x8

    .line 2
    .line 3
    sub-int/2addr v0, p1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return p0

    .line 7
    :cond_0
    if-gez v0, :cond_1

    .line 8
    .line 9
    add-int/lit8 v0, v0, 0x8

    .line 10
    .line 11
    :cond_1
    add-int/lit8 p0, p0, 0x8

    .line 12
    .line 13
    sub-int/2addr p0, v0

    .line 14
    return p0
.end method


# virtual methods
.method public final A0()I
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final B0()I
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public C0()Lvb/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lvb/b;->x:Lvb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final D0()I
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public E0()Lvb/d;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public F0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lvb/b;->s:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public G(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final G0()I
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public H()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lvb/b;->v:Z

    .line 3
    .line 4
    return-void
.end method

.method public final H0()I
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->p:I

    .line 2
    .line 3
    return v0
.end method

.method public I([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lvb/b;->w:[B

    .line 2
    .line 3
    return-void
.end method

.method public I0([BII)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public J0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/b;->G0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public K0()Z
    .locals 2

    .line 1
    iget v0, p0, Lvb/b;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    return v1
.end method

.method public final L0(I)I
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->d:I

    .line 2
    .line 3
    sub-int/2addr p1, v0

    .line 4
    rem-int/lit8 p1, p1, 0x8

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return p1

    .line 10
    :cond_0
    rsub-int/lit8 p1, p1, 0x8

    .line 11
    .line 12
    return p1
.end method

.method public abstract M0([BI)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation
.end method

.method public N()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lvb/b;->w:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public N0([BI)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x9

    .line 6
    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    add-int/lit8 v0, p2, 0x2

    .line 10
    .line 11
    aget-byte v0, p1, v0

    .line 12
    .line 13
    iput-byte v0, p0, Lvb/b;->t:B

    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x4

    .line 16
    .line 17
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    add-int/lit8 v1, p2, 0x8

    .line 22
    .line 23
    if-lez v0, :cond_0

    .line 24
    .line 25
    new-array v2, v0, [B

    .line 26
    .line 27
    iput-object v2, p0, Lvb/b;->u:[B

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-static {p1, v1, v2, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 31
    .line 32
    .line 33
    add-int/2addr v1, v0

    .line 34
    :cond_0
    sub-int/2addr v1, p2

    .line 35
    return v1

    .line 36
    :cond_1
    new-instance p1, Llb/h;

    .line 37
    .line 38
    const-string p2, "Error structureSize should be 9"

    .line 39
    .line 40
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1
.end method

.method public O0([BI)I
    .locals 5

    .line 1
    invoke-static {p1, p2}, LFb/a;->b([BI)I

    .line 2
    .line 3
    .line 4
    add-int/lit8 v0, p2, 0x4

    .line 5
    .line 6
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 7
    .line 8
    .line 9
    add-int/lit8 v0, p2, 0x6

    .line 10
    .line 11
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lvb/b;->j:I

    .line 16
    .line 17
    add-int/lit8 v0, p2, 0x8

    .line 18
    .line 19
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lvb/b;->k:I

    .line 24
    .line 25
    add-int/lit8 v0, p2, 0xc

    .line 26
    .line 27
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lvb/b;->a:I

    .line 32
    .line 33
    add-int/lit8 v0, p2, 0xe

    .line 34
    .line 35
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, p0, Lvb/b;->l:I

    .line 40
    .line 41
    add-int/lit8 v0, p2, 0x10

    .line 42
    .line 43
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iput v0, p0, Lvb/b;->b:I

    .line 48
    .line 49
    add-int/lit8 v0, p2, 0x14

    .line 50
    .line 51
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iput v0, p0, Lvb/b;->m:I

    .line 56
    .line 57
    add-int/lit8 v0, p2, 0x18

    .line 58
    .line 59
    invoke-static {p1, v0}, LFb/a;->c([BI)J

    .line 60
    .line 61
    .line 62
    move-result-wide v0

    .line 63
    iput-wide v0, p0, Lvb/b;->q:J

    .line 64
    .line 65
    add-int/lit8 v0, p2, 0x20

    .line 66
    .line 67
    iget v1, p0, Lvb/b;->b:I

    .line 68
    .line 69
    const/4 v2, 0x2

    .line 70
    and-int/2addr v1, v2

    .line 71
    const/4 v3, 0x0

    .line 72
    const/16 v4, 0x10

    .line 73
    .line 74
    if-ne v1, v2, :cond_0

    .line 75
    .line 76
    const/4 v1, 0x1

    .line 77
    iput-boolean v1, p0, Lvb/b;->o:Z

    .line 78
    .line 79
    invoke-static {p1, v0}, LFb/a;->c([BI)J

    .line 80
    .line 81
    .line 82
    move-result-wide v0

    .line 83
    iput-wide v0, p0, Lvb/b;->r:J

    .line 84
    .line 85
    add-int/lit8 v0, p2, 0x28

    .line 86
    .line 87
    invoke-static {p1, v0}, LFb/a;->c([BI)J

    .line 88
    .line 89
    .line 90
    move-result-wide v0

    .line 91
    iput-wide v0, p0, Lvb/b;->s:J

    .line 92
    .line 93
    add-int/lit8 p2, p2, 0x30

    .line 94
    .line 95
    iget-object v0, p0, Lvb/b;->g:[B

    .line 96
    .line 97
    invoke-static {p1, p2, v0, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    iput-boolean v3, p0, Lvb/b;->o:Z

    .line 102
    .line 103
    add-int/lit8 v0, p2, 0x24

    .line 104
    .line 105
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iput v0, p0, Lvb/b;->p:I

    .line 110
    .line 111
    add-int/lit8 v0, p2, 0x28

    .line 112
    .line 113
    invoke-static {p1, v0}, LFb/a;->c([BI)J

    .line 114
    .line 115
    .line 116
    move-result-wide v0

    .line 117
    iput-wide v0, p0, Lvb/b;->s:J

    .line 118
    .line 119
    add-int/lit8 p2, p2, 0x30

    .line 120
    .line 121
    iget-object v0, p0, Lvb/b;->g:[B

    .line 122
    .line 123
    invoke-static {p1, p2, v0, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 124
    .line 125
    .line 126
    :goto_0
    const/16 p1, 0x40

    .line 127
    .line 128
    return p1
.end method

.method public final P(J)V
    .locals 1

    .line 1
    iput-wide p1, p0, Lvb/b;->s:J

    .line 2
    .line 3
    iget-object v0, p0, Lvb/b;->x:Lvb/b;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lvb/b;->P(J)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final P0(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lvb/b;->r:J

    .line 2
    .line 3
    return-void
.end method

.method public final Q0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lvb/b;->l:I

    .line 2
    .line 3
    return-void
.end method

.method public R0(Lvb/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lvb/b;->x:Lvb/b;

    .line 2
    .line 3
    return-void
.end method

.method public S0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lvb/b;->n:I

    .line 2
    .line 3
    return-void
.end method

.method public final T0(I)V
    .locals 1

    .line 1
    iput p1, p0, Lvb/b;->p:I

    .line 2
    .line 3
    iget-object v0, p0, Lvb/b;->x:Lvb/b;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lvb/b;->T0(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public abstract W0([BI)I
.end method

.method public final X()I
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public X0([BI)I
    .locals 3

    .line 1
    sget-object v0, LFb/a;->b:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    array-length v2, v0

    .line 5
    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 6
    .line 7
    .line 8
    iget v0, p0, Lvb/b;->j:I

    .line 9
    .line 10
    int-to-long v0, v0

    .line 11
    add-int/lit8 v2, p2, 0x6

    .line 12
    .line 13
    invoke-static {v0, v1, p1, v2}, LFb/a;->f(J[BI)V

    .line 14
    .line 15
    .line 16
    iget v0, p0, Lvb/b;->a:I

    .line 17
    .line 18
    int-to-long v0, v0

    .line 19
    add-int/lit8 v2, p2, 0xc

    .line 20
    .line 21
    invoke-static {v0, v1, p1, v2}, LFb/a;->f(J[BI)V

    .line 22
    .line 23
    .line 24
    iget v0, p0, Lvb/b;->l:I

    .line 25
    .line 26
    int-to-long v0, v0

    .line 27
    add-int/lit8 v2, p2, 0xe

    .line 28
    .line 29
    invoke-static {v0, v1, p1, v2}, LFb/a;->f(J[BI)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Lvb/b;->b:I

    .line 33
    .line 34
    int-to-long v0, v0

    .line 35
    add-int/lit8 v2, p2, 0x10

    .line 36
    .line 37
    invoke-static {v0, v1, p1, v2}, LFb/a;->g(J[BI)V

    .line 38
    .line 39
    .line 40
    iget v0, p0, Lvb/b;->m:I

    .line 41
    .line 42
    int-to-long v0, v0

    .line 43
    add-int/lit8 v2, p2, 0x14

    .line 44
    .line 45
    invoke-static {v0, v1, p1, v2}, LFb/a;->g(J[BI)V

    .line 46
    .line 47
    .line 48
    iget-wide v0, p0, Lvb/b;->q:J

    .line 49
    .line 50
    add-int/lit8 v2, p2, 0x18

    .line 51
    .line 52
    invoke-static {v0, v1, p1, v2}, LFb/a;->h(J[BI)V

    .line 53
    .line 54
    .line 55
    iget-boolean v0, p0, Lvb/b;->o:Z

    .line 56
    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    iget-wide v0, p0, Lvb/b;->r:J

    .line 60
    .line 61
    add-int/lit8 v2, p2, 0x20

    .line 62
    .line 63
    invoke-static {v0, v1, p1, v2}, LFb/a;->h(J[BI)V

    .line 64
    .line 65
    .line 66
    iget-wide v0, p0, Lvb/b;->s:J

    .line 67
    .line 68
    add-int/lit8 p2, p2, 0x28

    .line 69
    .line 70
    invoke-static {v0, v1, p1, p2}, LFb/a;->h(J[BI)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    iget v0, p0, Lvb/b;->p:I

    .line 75
    .line 76
    int-to-long v0, v0

    .line 77
    add-int/lit8 v2, p2, 0x24

    .line 78
    .line 79
    invoke-static {v0, v1, p1, v2}, LFb/a;->g(J[BI)V

    .line 80
    .line 81
    .line 82
    iget-wide v0, p0, Lvb/b;->s:J

    .line 83
    .line 84
    add-int/lit8 p2, p2, 0x28

    .line 85
    .line 86
    invoke-static {v0, v1, p1, p2}, LFb/a;->h(J[BI)V

    .line 87
    .line 88
    .line 89
    :goto_0
    const/16 p1, 0x40

    .line 90
    .line 91
    return p1
.end method

.method public Y(Llb/i;)V
    .locals 1

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lvb/i;

    .line 3
    .line 4
    iput-object v0, p0, Lvb/b;->h:Lvb/i;

    .line 5
    .line 6
    iget-object v0, p0, Lvb/b;->x:Lvb/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lvb/b;->Y(Llb/i;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final b()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lvb/b;->q:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final c(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lvb/b;->q:J

    .line 2
    .line 3
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    instance-of v0, p1, Lvb/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lvb/b;

    .line 6
    .line 7
    iget-wide v0, p1, Lvb/b;->q:J

    .line 8
    .line 9
    iget-wide v2, p0, Lvb/b;->q:J

    .line 10
    .line 11
    cmp-long p1, v0, v2

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method

.method public g0(Llb/d;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic getDigest()Llb/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/b;->w0()Lvb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getResponse()Llb/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/b;->E0()Lvb/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final h0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lvb/b;->a:I

    .line 2
    .line 3
    return-void
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-wide v0, p0, Lvb/b;->q:J

    .line 2
    .line 3
    long-to-int v1, v0

    .line 4
    return v1
.end method

.method public i0([BI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lvb/b;->r0([BIZ)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public j0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lvb/b;->o:Z

    .line 2
    .line 3
    return v0
.end method

.method public k([BI)I
    .locals 8

    .line 1
    iput p2, p0, Lvb/b;->d:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lvb/b;->X0([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    invoke-virtual {p0, p1, v0}, Lvb/b;->W0([BI)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput v1, p0, Lvb/b;->f:I

    .line 13
    .line 14
    add-int/2addr v0, v1

    .line 15
    invoke-virtual {p0, v0}, Lvb/b;->L0(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/2addr v0, v1

    .line 20
    sub-int v1, v0, p2

    .line 21
    .line 22
    iput v1, p0, Lvb/b;->c:I

    .line 23
    .line 24
    iget-object v2, p0, Lvb/b;->x:Lvb/b;

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, p1, v0}, Lvb/b;->k([BI)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    add-int/2addr v2, v0

    .line 33
    int-to-long v3, v1

    .line 34
    add-int/lit8 v5, p2, 0x14

    .line 35
    .line 36
    invoke-static {v3, v4, p1, v5}, LFb/a;->g(J[BI)V

    .line 37
    .line 38
    .line 39
    sub-int/2addr v2, v0

    .line 40
    add-int/2addr v1, v2

    .line 41
    :cond_0
    iget-object v2, p0, Lvb/b;->h:Lvb/i;

    .line 42
    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    iget v4, p0, Lvb/b;->d:I

    .line 46
    .line 47
    iget v5, p0, Lvb/b;->c:I

    .line 48
    .line 49
    invoke-virtual {p0}, Lvb/b;->E0()Lvb/d;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    move-object v3, p1

    .line 54
    move-object v6, p0

    .line 55
    invoke-virtual/range {v2 .. v7}, Lvb/i;->b([BIILlb/b;Llb/b;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-virtual {p0}, Lvb/b;->z()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    new-array v0, v1, [B

    .line 65
    .line 66
    iput-object v0, p0, Lvb/b;->w:[B

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    invoke-static {p1, p2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 70
    .line 71
    .line 72
    :cond_2
    return v1
.end method

.method public final o0(I)V
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->b:I

    .line 2
    .line 3
    or-int/2addr p1, v0

    .line 4
    iput p1, p0, Lvb/b;->b:I

    .line 5
    .line 6
    return-void
.end method

.method public p0(Lvb/b;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lvb/b;->x:Lvb/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lvb/b;->p0(Lvb/b;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 v0, 0x4

    .line 11
    invoke-virtual {p1, v0}, Lvb/b;->o0(I)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lvb/b;->x:Lvb/b;

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1
.end method

.method public final q0(I)V
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->b:I

    .line 2
    .line 3
    not-int p1, p1

    .line 4
    and-int/2addr p1, v0

    .line 5
    iput p1, p0, Lvb/b;->b:I

    .line 6
    .line 7
    return-void
.end method

.method public r0([BIZ)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    iput p2, p0, Lvb/b;->d:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lvb/b;->O0([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    invoke-virtual {p0}, Lvb/b;->J0()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1, v0}, Lvb/b;->N0([BI)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    :goto_0
    add-int/2addr v0, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-virtual {p0, p1, v0}, Lvb/b;->M0([BI)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    sub-int v1, v0, p2

    .line 26
    .line 27
    iput v1, p0, Lvb/b;->c:I

    .line 28
    .line 29
    iget v2, p0, Lvb/b;->m:I

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lvb/b;->L0(I)I

    .line 34
    .line 35
    .line 36
    move-result p3

    .line 37
    :goto_2
    add-int/2addr v1, p3

    .line 38
    goto :goto_3

    .line 39
    :cond_1
    if-eqz p3, :cond_2

    .line 40
    .line 41
    if-nez v2, :cond_2

    .line 42
    .line 43
    iget p3, p0, Lvb/b;->n:I

    .line 44
    .line 45
    if-lez p3, :cond_2

    .line 46
    .line 47
    sub-int/2addr p3, v1

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    :goto_3
    invoke-virtual {p0, p1, p2, v1}, Lvb/b;->I0([BII)V

    .line 50
    .line 51
    .line 52
    iget p1, p0, Lvb/b;->m:I

    .line 53
    .line 54
    if-eqz p1, :cond_4

    .line 55
    .line 56
    iget-object p2, p0, Lvb/b;->x:Lvb/b;

    .line 57
    .line 58
    if-eqz p2, :cond_4

    .line 59
    .line 60
    rem-int/lit8 p1, p1, 0x8

    .line 61
    .line 62
    if-nez p1, :cond_3

    .line 63
    .line 64
    goto :goto_4

    .line 65
    :cond_3
    new-instance p1, Llb/h;

    .line 66
    .line 67
    const-string p2, "Chained command is not aligned"

    .line 68
    .line 69
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p1

    .line 73
    :cond_4
    :goto_4
    return v1
.end method

.method public reset()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lvb/b;->b:I

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lvb/b;->h:Lvb/i;

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    iput-wide v1, p0, Lvb/b;->s:J

    .line 10
    .line 11
    iput v0, p0, Lvb/b;->p:I

    .line 12
    .line 13
    return-void
.end method

.method public final s0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lvb/b;->r:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public t0()Ldb/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lvb/b;->i:Ldb/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p0, Lvb/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "UNKNOWN"

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_0
    const-string v0, "SMB2_OPLOCK_BREAK"

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :pswitch_1
    const-string v0, "SMB2_SET_INFO"

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_2
    const-string v0, "SMB2_QUERY_INFO"

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :pswitch_3
    const-string v0, "SMB2_CHANGE_NOTIFY"

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_4
    const-string v0, "SMB2_QUERY_DIRECTORY"

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :pswitch_5
    const-string v0, "SMB2_ECHO"

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_6
    const-string v0, "SMB2_CANCEL"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_7
    const-string v0, "SMB2_IOCTL"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_8
    const-string v0, "SMB2_LOCK"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :pswitch_9
    const-string v0, "SMB2_WRITE"

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_a
    const-string v0, "SMB2_READ"

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :pswitch_b
    const-string v0, "SMB2_FLUSH"

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :pswitch_c
    const-string v0, "SMB2_CLOSE"

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :pswitch_d
    const-string v0, "SMB2_CREATE"

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :pswitch_e
    const-string v0, "SMB2_TREE_DISCONNECT"

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :pswitch_f
    const-string v0, "SMB2_TREE_CONNECT"

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :pswitch_10
    const-string v0, "SMB2_LOGOFF"

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :pswitch_11
    const-string v0, "SMB2_SESSION_SETUP"

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :pswitch_12
    const-string v0, "SMB2_NEGOTIATE"

    .line 64
    .line 65
    :goto_0
    iget v1, p0, Lvb/b;->k:I

    .line 66
    .line 67
    if-nez v1, :cond_0

    .line 68
    .line 69
    const-string v1, "0"

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_0
    invoke-static {v1}, LLb/O;->a(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    :goto_1
    new-instance v2, Ljava/lang/String;

    .line 77
    .line 78
    new-instance v3, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v4, "command="

    .line 84
    .line 85
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v0, ",status="

    .line 92
    .line 93
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v0, ",flags=0x"

    .line 100
    .line 101
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget v0, p0, Lvb/b;->b:I

    .line 105
    .line 106
    const/4 v1, 0x4

    .line 107
    invoke-static {v0, v1}, LNb/e;->c(II)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v0, ",mid="

    .line 115
    .line 116
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    iget-wide v0, p0, Lvb/b;->q:J

    .line 120
    .line 121
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v0, ",wordCount="

    .line 125
    .line 126
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    iget v0, p0, Lvb/b;->e:I

    .line 130
    .line 131
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v0, ",byteCount="

    .line 135
    .line 136
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    iget v0, p0, Lvb/b;->f:I

    .line 140
    .line 141
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-direct {v2, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    return-object v2

    .line 152
    nop

    .line 153
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public u(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final u0()I
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public final v0()I
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public w0()Lvb/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lvb/b;->h:Lvb/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final x0()B
    .locals 1

    .line 1
    iget-byte v0, p0, Lvb/b;->t:B

    .line 2
    .line 3
    return v0
.end method

.method public final y0()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lvb/b;->u:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public z()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lvb/b;->v:Z

    .line 2
    .line 3
    return v0
.end method

.method public final z0()I
    .locals 1

    .line 1
    iget v0, p0, Lvb/b;->b:I

    .line 2
    .line 3
    return v0
.end method
