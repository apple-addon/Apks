.class public abstract LQb/g;
.super LSb/e;
.source "SourceFile"

# interfaces
.implements LQb/c;


# instance fields
.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LSb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, LQb/g;->j:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, LQb/g;->k:I

    .line 9
    .line 10
    iput v0, p0, LQb/g;->l:I

    .line 11
    .line 12
    iput v0, p0, LQb/g;->m:I

    .line 13
    .line 14
    iput v0, p0, LQb/g;->n:I

    .line 15
    .line 16
    iput v0, p0, LQb/g;->o:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a(LSb/a;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LQb/g;->c(LSb/a;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, LQb/g;->j:I

    .line 5
    .line 6
    const/16 v1, 0xc

    .line 7
    .line 8
    const/16 v2, 0xd

    .line 9
    .line 10
    const/4 v3, 0x2

    .line 11
    const/4 v4, 0x3

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    if-eq v0, v3, :cond_1

    .line 15
    .line 16
    if-eq v0, v4, :cond_1

    .line 17
    .line 18
    if-ne v0, v2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, LSb/b;

    .line 22
    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Unexpected ptype: "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v1, p0, LQb/g;->j:I

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-direct {p1, v0}, LSb/b;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1

    .line 46
    :cond_1
    :goto_0
    if-eq v0, v3, :cond_2

    .line 47
    .line 48
    if-ne v0, v4, :cond_3

    .line 49
    .line 50
    :cond_2
    invoke-virtual {p1}, LSb/a;->e()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iput v0, p0, LQb/g;->n:I

    .line 55
    .line 56
    invoke-virtual {p1}, LSb/a;->f()I

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, LSb/a;->f()I

    .line 60
    .line 61
    .line 62
    :cond_3
    iget v0, p0, LQb/g;->j:I

    .line 63
    .line 64
    if-eq v0, v4, :cond_5

    .line 65
    .line 66
    if-ne v0, v2, :cond_4

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    invoke-virtual {p0, p1}, LQb/g;->d(LSb/a;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_5
    :goto_1
    invoke-virtual {p1}, LSb/a;->e()I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    iput p1, p0, LQb/g;->o:I

    .line 78
    .line 79
    :goto_2
    return-void
.end method

.method public b(LSb/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LSb/a;->s()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    invoke-virtual {p1, v1}, LSb/a;->a(I)V

    .line 8
    .line 9
    .line 10
    iget v1, p0, LQb/g;->j:I

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, LSb/a;->s()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p1, v2}, LSb/a;->k(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v2}, LSb/a;->m(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, LQb/g;->g()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {p1, v2}, LSb/a;->m(I)V

    .line 30
    .line 31
    .line 32
    move v2, v1

    .line 33
    :cond_0
    invoke-virtual {p0, p1}, LQb/g;->f(LSb/a;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, LSb/a;->s()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    sub-int/2addr v1, v0

    .line 41
    iput v1, p0, LQb/g;->l:I

    .line 42
    .line 43
    iget v1, p0, LQb/g;->j:I

    .line 44
    .line 45
    if-nez v1, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1, v2}, LSb/a;->x(I)V

    .line 48
    .line 49
    .line 50
    iget v1, p0, LQb/g;->l:I

    .line 51
    .line 52
    sub-int/2addr v1, v2

    .line 53
    iput v1, p0, LQb/g;->n:I

    .line 54
    .line 55
    invoke-virtual {p1, v1}, LSb/a;->k(I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-virtual {p1, v0}, LSb/a;->x(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, LQb/g;->e(LSb/a;)V

    .line 62
    .line 63
    .line 64
    iget v1, p0, LQb/g;->l:I

    .line 65
    .line 66
    add-int/2addr v0, v1

    .line 67
    invoke-virtual {p1, v0}, LSb/a;->x(I)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public c(LSb/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LSb/a;->g()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x5

    .line 6
    if-ne v0, v1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, LSb/a;->g()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {p1}, LSb/a;->g()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, LQb/g;->j:I

    .line 19
    .line 20
    invoke-virtual {p1}, LSb/a;->g()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, LQb/g;->k:I

    .line 25
    .line 26
    invoke-virtual {p1}, LSb/a;->e()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/16 v1, 0x10

    .line 31
    .line 32
    if-ne v0, v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, LSb/a;->f()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iput v0, p0, LQb/g;->l:I

    .line 39
    .line 40
    invoke-virtual {p1}, LSb/a;->f()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_0

    .line 45
    .line 46
    invoke-virtual {p1}, LSb/a;->e()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    iput p1, p0, LQb/g;->m:I

    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    new-instance p1, LSb/b;

    .line 54
    .line 55
    const-string v0, "DCERPC authentication not supported"

    .line 56
    .line 57
    invoke-direct {p1, v0}, LSb/b;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p1

    .line 61
    :cond_1
    new-instance p1, LSb/b;

    .line 62
    .line 63
    const-string v0, "Data representation not supported"

    .line 64
    .line 65
    invoke-direct {p1, v0}, LSb/b;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p1

    .line 69
    :cond_2
    new-instance p1, LSb/b;

    .line 70
    .line 71
    const-string v0, "DCERPC version not supported"

    .line 72
    .line 73
    invoke-direct {p1, v0}, LSb/b;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p1
.end method

.method public abstract d(LSb/a;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation
.end method

.method public e(LSb/a;)V
    .locals 2

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-virtual {p1, v0}, LSb/a;->n(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, LSb/a;->n(I)V

    .line 7
    .line 8
    .line 9
    iget v1, p0, LQb/g;->j:I

    .line 10
    .line 11
    invoke-virtual {p1, v1}, LSb/a;->n(I)V

    .line 12
    .line 13
    .line 14
    iget v1, p0, LQb/g;->k:I

    .line 15
    .line 16
    invoke-virtual {p1, v1}, LSb/a;->n(I)V

    .line 17
    .line 18
    .line 19
    const/16 v1, 0x10

    .line 20
    .line 21
    invoke-virtual {p1, v1}, LSb/a;->k(I)V

    .line 22
    .line 23
    .line 24
    iget v1, p0, LQb/g;->l:I

    .line 25
    .line 26
    invoke-virtual {p1, v1}, LSb/a;->m(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, LQb/g;->m:I

    .line 33
    .line 34
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public abstract f(LSb/a;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation
.end method

.method public abstract g()I
.end method

.method public h()LQb/e;
    .locals 2

    .line 1
    iget v0, p0, LQb/g;->o:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LQb/e;

    .line 6
    .line 7
    iget v1, p0, LQb/g;->o:I

    .line 8
    .line 9
    invoke-direct {v0, v1}, LQb/e;-><init>(I)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return-object v0
.end method

.method public i(I)Z
    .locals 1

    .line 1
    iget v0, p0, LQb/g;->k:I

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public j(I)V
    .locals 1

    .line 1
    iget v0, p0, LQb/g;->k:I

    .line 2
    .line 3
    or-int/2addr p1, v0

    .line 4
    iput p1, p0, LQb/g;->k:I

    .line 5
    .line 6
    return-void
.end method

.method public k(I)V
    .locals 1

    .line 1
    iget v0, p0, LQb/g;->k:I

    .line 2
    .line 3
    not-int p1, p1

    .line 4
    and-int/2addr p1, v0

    .line 5
    iput p1, p0, LQb/g;->k:I

    .line 6
    .line 7
    return-void
.end method
