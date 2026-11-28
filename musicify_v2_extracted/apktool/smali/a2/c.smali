.class public final La2/c;
.super LZ1/d;
.source "MusicApp"


# instance fields
.field public n0:LZ1/f$c;

.field public o0:I

.field public p0:Lc2/a;


# direct methods
.method public constructor <init>(LZ1/f;)V
    .locals 1

    .line 1
    sget-object v0, LZ1/f$d;->BARRIER:LZ1/f$d;

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, LZ1/d;-><init>(LZ1/f;LZ1/f$d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply()V
    .locals 3

    .line 1
    invoke-virtual {p0}, La2/c;->s()Lc2/j;

    .line 2
    .line 3
    .line 4
    sget-object v0, La2/c$a;->a:[I

    .line 5
    .line 6
    iget-object v1, p0, La2/c;->n0:LZ1/f$c;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    aget v0, v0, v1

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v2, 0x4

    .line 18
    if-eq v0, v2, :cond_1

    .line 19
    .line 20
    const/4 v2, 0x5

    .line 21
    if-eq v0, v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x6

    .line 24
    if-eq v0, v2, :cond_2

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x2

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v1, 0x1

    .line 31
    :cond_2
    :goto_0
    iget-object v0, p0, La2/c;->p0:Lc2/a;

    .line 32
    .line 33
    iput v1, v0, Lc2/a;->x0:I

    .line 34
    .line 35
    iget p0, p0, La2/c;->o0:I

    .line 36
    .line 37
    iput p0, v0, Lc2/a;->z0:I

    .line 38
    .line 39
    return-void
.end method

.method public final k(I)LZ1/a;
    .locals 0

    .line 1
    iput p1, p0, La2/c;->o0:I

    .line 2
    .line 3
    return-object p0
.end method

.method public final l(Ljava/lang/Float;)LZ1/a;
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/d;->k0:LZ1/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LZ1/f;->c(Ljava/lang/Float;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, La2/c;->o0:I

    .line 8
    .line 9
    return-object p0
.end method

.method public final s()Lc2/j;
    .locals 1

    .line 1
    iget-object v0, p0, La2/c;->p0:Lc2/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lc2/a;

    .line 6
    .line 7
    invoke-direct {v0}, Lc2/a;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, La2/c;->p0:Lc2/a;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, La2/c;->p0:Lc2/a;

    .line 13
    .line 14
    return-object p0
.end method
