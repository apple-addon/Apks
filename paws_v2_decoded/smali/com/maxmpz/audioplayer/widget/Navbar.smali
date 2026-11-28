.class public Lcom/maxmpz/audioplayer/widget/Navbar;
.super Lׅ/zv0;
.source "_"

# interfaces
.implements Lׅ/g21;
.implements Lׅ/v11;
.implements Lׅ/ug0;
.implements Lׅ/wy0;
.implements Lׅ/f32;


# instance fields
.field public e0:Lcom/maxmpz/widget/list/PowerList;

.field public final f0:Lׅ/i;

.field public g0:Lׅ/u62;

.field public h0:Lׅ/cw0;

.field public i0:Lׅ/cw0;

.field public j0:Z

.field public k0:Z

.field public l0:I

.field public m0:Z

.field public n0:Z

.field public o0:Z

.field public final p0:Lׅ/en0;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/maxmpz/audioplayer/widget/Navbar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 2
    invoke-direct {p0, p1, p2}, Lׅ/zv0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x1

    .line 3
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->o0:Z

    .line 4
    new-instance p2, Lׅ/en0;

    const/16 v0, 0x20

    const/4 v1, 0x0

    .line 5
    invoke-direct {p2, v0, v1}, Lׅ/en0;-><init>(II)V

    .line 6
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->p0:Lׅ/en0;

    .line 7
    sget-boolean p2, Lׅ/i;->j:Z

    .line 8
    instance-of p2, p1, Landroid/app/Application;

    if-nez p2, :cond_0

    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    .line 10
    :cond_0
    const-string p2, "__AAProvider"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lׅ/i;

    .line 11
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->f0:Lׅ/i;

    return-void
.end method


# virtual methods
.method public final bridge synthetic A0()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lׅ/bw0;->В:Lׅ/bw0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final A1(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->e0:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-boolean v1, p0, Lׅ/zv0;->w:Z

    .line 7
    .line 8
    if-eqz v1, :cond_5

    .line 9
    .line 10
    iget-boolean v1, v0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->n0:Z

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v2, :cond_4

    .line 19
    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    if-eqz v1, :cond_3

    .line 23
    .line 24
    iput-boolean v3, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->n0:Z

    .line 25
    .line 26
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    iget-object v1, v1, Lׅ/sd;->X:Lׅ/j;

    .line 31
    .line 32
    invoke-virtual {v1}, Lׅ/j;->В()V

    .line 33
    .line 34
    .line 35
    :cond_2
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->Р()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    const/4 v0, 0x1

    .line 40
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->n0:Z

    .line 41
    .line 42
    :cond_4
    :goto_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->j0:Z

    .line 43
    .line 44
    if-eqz v0, :cond_5

    .line 45
    .line 46
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->k0:Z

    .line 47
    .line 48
    iget-object v1, p0, Lׅ/zv0;->N:Lcom/maxmpz/widget/StateBus;

    .line 49
    .line 50
    const v2, 0x7f0d00a2

    .line 51
    .line 52
    .line 53
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Lׅ/m22;

    .line 58
    .line 59
    invoke-virtual {p0, v3, v1, v0, p1}, Lcom/maxmpz/audioplayer/widget/Navbar;->z1(ILׅ/m22;ZZ)V

    .line 60
    .line 61
    .line 62
    :cond_5
    :goto_1
    return-void
.end method

.method public final C0()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final G0(Z)[I
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final synthetic O(Lׅ/s51;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final O0(Lׅ/s51;)V
    .locals 6

    .line 1
    iget v3, p1, Lׅ/s51;->В:I

    .line 2
    .line 3
    if-ltz v3, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/zv0;->N:Lcom/maxmpz/widget/StateBus;

    .line 6
    .line 7
    const v0, 0x7f0d00a2

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lׅ/m22;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lׅ/m22;->В(Z)Landroid/net/Uri$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :goto_0
    move-object v5, p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    invoke-static {p0, v0}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const v0, 0x7f0d0037

    .line 39
    .line 40
    .line 41
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const v2, 0x7f0d0230

    .line 46
    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    move-object v1, p0

    .line 50
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void
.end method

.method public final synthetic P(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic V0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final a0(Lׅ/sd;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->e0:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    instance-of v2, v2, Lׅ/px0;

    .line 12
    .line 13
    if-eqz v2, :cond_3

    .line 14
    .line 15
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->p0:Lׅ/en0;

    .line 16
    .line 17
    iget v3, v2, Lׅ/en0;->B:I

    .line 18
    .line 19
    if-lez v3, :cond_2

    .line 20
    .line 21
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 27
    .line 28
    :goto_0
    if-eqz v3, :cond_1

    .line 29
    .line 30
    invoke-virtual {v3}, Lׅ/sd;->L()Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    iget-wide v3, v3, Lׅ/sd;->o:J

    .line 37
    .line 38
    const-wide/16 v5, 0x0

    .line 39
    .line 40
    cmp-long v7, v3, v5

    .line 41
    .line 42
    if-gez v7, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-virtual {v2}, Lׅ/en0;->clear()V

    .line 46
    .line 47
    .line 48
    :cond_2
    :goto_1
    invoke-virtual {p1}, Lׅ/sd;->u()Lׅ/k32;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 53
    .line 54
    iget-object v2, p1, Lׅ/k32;->A:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v2, Lׅ/aj0;

    .line 57
    .line 58
    iget-object v3, p1, Lׅ/k32;->X:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v3, Lׅ/a61;

    .line 61
    .line 62
    iget-object p1, p1, Lׅ/k32;->x:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p1, Lׅ/x61;

    .line 65
    .line 66
    invoke-virtual {v0, v2, v3, p1}, Lׅ/l32;->Х(Lׅ/aj0;Lׅ/a61;Lׅ/x61;)V

    .line 67
    .line 68
    .line 69
    const/4 p1, 0x1

    .line 70
    invoke-virtual {v1, p1, p1}, Lׅ/ej0;->р(ZZ)V

    .line 71
    .line 72
    .line 73
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->o0:Z

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widget/Navbar;->A1(Z)V

    .line 76
    .line 77
    .line 78
    :cond_3
    return-void
.end method

.method public final b()Lcom/maxmpz/widget/StateBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zv0;->N:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic f(Lׅ/s51;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final g0(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p2, :cond_2

    .line 3
    .line 4
    iget-object p2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    if-eq v0, p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/sd;->i0()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object p2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 18
    .line 19
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 22
    .line 23
    :cond_1
    return-void

    .line 24
    :cond_2
    iget-object p2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 25
    .line 26
    if-eqz p2, :cond_3

    .line 27
    .line 28
    invoke-virtual {p2}, Lׅ/sd;->i0()V

    .line 29
    .line 30
    .line 31
    :cond_3
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 32
    .line 33
    return-void
.end method

.method public final getViewCache()Lׅ/u62;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->g0:Lׅ/u62;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(Lׅ/sd;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 2
    .line 3
    const-string v1, "Navbar"

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "onPageLoadFailed active mNextPage="

    .line 10
    .line 11
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 26
    .line 27
    if-ne p1, v0, :cond_1

    .line 28
    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v2, "onPageLoadFailed mCurrentPage="

    .line 32
    .line 33
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    const-string v2, "onPageLoadFailed IGNORE stale page="

    .line 50
    .line 51
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p1, " mCurrentPage="

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 63
    .line 64
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string p1, " mNextPage="

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 73
    .line 74
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final k()Lׅ/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->f0:Lׅ/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zv0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/zv0;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/zv0;->Q:Lcom/maxmpz/widget/StateBus;

    .line 5
    .line 6
    const v1, 0x7f0d0308

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->o0:Z

    .line 14
    .line 15
    const v0, 0x7f0d00a0

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lׅ/zv0;->N:Lcom/maxmpz/widget/StateBus;

    .line 19
    .line 20
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const v0, 0x7f0d00a2

    .line 27
    .line 28
    .line 29
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lׅ/m22;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-virtual {p0, v1, v0, v1, v1}, Lcom/maxmpz/audioplayer/widget/Navbar;->z1(ILׅ/m22;ZZ)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 3

    .line 1
    const v0, 0x7f0d008e

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-ne p2, v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/zv0;->N:Lcom/maxmpz/widget/StateBus;

    .line 8
    .line 9
    const p2, 0x7f0d00a2

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lׅ/m22;

    .line 17
    .line 18
    invoke-virtual {p0, v1, p1, v1, v1}, Lcom/maxmpz/audioplayer/widget/Navbar;->z1(ILׅ/m22;ZZ)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const v0, 0x7f0d0096

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    if-ne p2, v0, :cond_2

    .line 27
    .line 28
    if-ne p3, v2, :cond_1

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    :cond_1
    check-cast p5, Lׅ/m22;

    .line 32
    .line 33
    invoke-virtual {p0, p4, p5, v1, v2}, Lcom/maxmpz/audioplayer/widget/Navbar;->z1(ILׅ/m22;ZZ)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    const v0, 0x7f0d0044

    .line 38
    .line 39
    .line 40
    if-ne p2, v0, :cond_5

    .line 41
    .line 42
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->e0:Lcom/maxmpz/widget/list/PowerList;

    .line 43
    .line 44
    if-eqz p1, :cond_4

    .line 45
    .line 46
    iget-boolean p2, p1, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 47
    .line 48
    if-eqz p2, :cond_4

    .line 49
    .line 50
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->n0:Z

    .line 51
    .line 52
    iget-object p2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 53
    .line 54
    if-eqz p2, :cond_3

    .line 55
    .line 56
    iget-object p2, p2, Lׅ/sd;->X:Lׅ/j;

    .line 57
    .line 58
    invoke-virtual {p2}, Lׅ/j;->В()V

    .line 59
    .line 60
    .line 61
    :cond_3
    invoke-virtual {p1}, Lcom/maxmpz/widget/list/PowerList;->Р()V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_4
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->n0:Z

    .line 66
    .line 67
    return-void

    .line 68
    :cond_5
    const v0, 0x7f0d0049

    .line 69
    .line 70
    .line 71
    if-ne p2, v0, :cond_6

    .line 72
    .line 73
    invoke-virtual {p0, p3, p5, v1}, Lcom/maxmpz/audioplayer/widget/Navbar;->y1(ILjava/lang/Object;Z)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_6
    const v0, 0x7f0d0048

    .line 78
    .line 79
    .line 80
    if-ne p2, v0, :cond_b

    .line 81
    .line 82
    if-ne p3, v2, :cond_7

    .line 83
    .line 84
    const/4 p1, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_7
    const/4 p1, 0x0

    .line 87
    :goto_0
    iget-object p2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 88
    .line 89
    const/high16 p3, 0x20000

    .line 90
    .line 91
    and-int/2addr p3, p4

    .line 92
    if-eqz p3, :cond_8

    .line 93
    .line 94
    const/4 p3, 0x1

    .line 95
    goto :goto_1

    .line 96
    :cond_8
    const/4 p3, 0x0

    .line 97
    :goto_1
    if-nez p1, :cond_9

    .line 98
    .line 99
    if-nez p3, :cond_9

    .line 100
    .line 101
    if-nez p2, :cond_a

    .line 102
    .line 103
    :cond_9
    if-eqz p2, :cond_a

    .line 104
    .line 105
    invoke-virtual {p2}, Lׅ/sd;->a()Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    xor-int/2addr p1, v2

    .line 110
    const/4 p2, 0x0

    .line 111
    invoke-virtual {p0, v1, p2, p1}, Lcom/maxmpz/audioplayer/widget/Navbar;->y1(ILjava/lang/Object;Z)V

    .line 112
    .line 113
    .line 114
    :cond_a
    return-void

    .line 115
    :cond_b
    const v0, 0x7f0d0307

    .line 116
    .line 117
    .line 118
    if-ne p2, v0, :cond_d

    .line 119
    .line 120
    if-ne p3, v2, :cond_c

    .line 121
    .line 122
    const/4 v1, 0x1

    .line 123
    :cond_c
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->o0:Z

    .line 124
    .line 125
    return-void

    .line 126
    :cond_d
    invoke-super/range {p0 .. p5}, Lׅ/zv0;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/zv0;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/sd;->i0()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lׅ/sd;->i0()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final onItemClick(Lׅ/s51;)V
    .locals 10

    .line 1
    iget p1, p1, Lׅ/s51;->В:I

    .line 2
    .line 3
    if-ltz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lׅ/cw0;->w0(I)J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    const-wide/16 v3, -0x1

    .line 14
    .line 15
    cmp-long p1, v1, v3

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    :cond_0
    move-object v3, p0

    .line 20
    goto :goto_2

    .line 21
    :cond_1
    iget-object p1, p0, Lׅ/zv0;->N:Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    const v1, 0x7f0d00a2

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lׅ/m22;

    .line 31
    .line 32
    iget-object v1, v0, Lׅ/cw0;->b:Landroid/net/Uri;

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, ""

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const/4 v1, 0x0

    .line 56
    :goto_0
    iget-object v2, p0, Lׅ/zv0;->L:Lcom/maxmpz/widget/StateBus;

    .line 57
    .line 58
    const v3, 0x7f0d0089

    .line 59
    .line 60
    .line 61
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-nez v4, :cond_4

    .line 66
    .line 67
    iget-boolean v4, p0, Lׅ/zv0;->v:Z

    .line 68
    .line 69
    if-eqz v4, :cond_3

    .line 70
    .line 71
    const/4 v4, 0x1

    .line 72
    invoke-virtual {p0, v4}, Lׅ/zv0;->u1(Z)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-nez v2, :cond_4

    .line 80
    .line 81
    :cond_3
    move-object v3, p0

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    const/4 v8, 0x0

    .line 84
    const/4 v9, 0x0

    .line 85
    const v4, 0x7f0d004e

    .line 86
    .line 87
    .line 88
    const/4 v5, 0x0

    .line 89
    const/4 v6, 0x1

    .line 90
    const/4 v7, 0x0

    .line 91
    move-object v3, p0

    .line 92
    invoke-virtual/range {v3 .. v9}, Lׅ/zv0;->v1(IIZZZLandroid/net/Uri;)V

    .line 93
    .line 94
    .line 95
    :goto_1
    if-eqz p1, :cond_5

    .line 96
    .line 97
    if-eqz v1, :cond_5

    .line 98
    .line 99
    iget v1, v3, Lcom/maxmpz/audioplayer/widget/Navbar;->l0:I

    .line 100
    .line 101
    iget p1, p1, Lׅ/m22;->X:I

    .line 102
    .line 103
    if-ne v1, p1, :cond_5

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_5
    invoke-virtual {v0}, Lׅ/sd;->k0()V

    .line 107
    .line 108
    .line 109
    :goto_2
    return-void
.end method

.method public final u0(IIZ)Z
    .locals 8

    .line 1
    const/4 v6, 0x1

    .line 2
    if-nez p3, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const v2, 0x7f0d0034

    .line 6
    .line 7
    .line 8
    if-nez p2, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    const v2, 0x7f0d00cb

    .line 26
    .line 27
    .line 28
    move-object v1, p0

    .line 29
    move v3, p1

    .line 30
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return v6

    .line 34
    :cond_2
    iget-boolean v3, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->m0:Z

    .line 35
    .line 36
    if-eqz v3, :cond_4

    .line 37
    .line 38
    const/4 v3, -0x1

    .line 39
    const/4 v7, 0x0

    .line 40
    if-ne p2, v3, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const/4 v4, 0x0

    .line 51
    const/4 v5, 0x0

    .line 52
    const v2, 0x7f0d00dd

    .line 53
    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    move-object v1, p0

    .line 57
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return v7

    .line 61
    :cond_3
    if-ne p2, v6, :cond_4

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const/4 v4, 0x0

    .line 72
    const/4 v5, 0x0

    .line 73
    const v2, 0x7f0d00dc

    .line 74
    .line 75
    .line 76
    const/4 v3, 0x0

    .line 77
    move-object v1, p0

    .line 78
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return v7

    .line 82
    :cond_4
    :goto_0
    return v6
.end method

.method public final synthetic x(Lcom/maxmpz/widget/list/PowerList;Lׅ/aj0;Lׅ/aj0;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final x1(Lׅ/cw0;Lׅ/ii1;Lׅ/m22;Z)Lׅ/cw0;
    .locals 0

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    new-instance p1, Lׅ/cw0;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2, p0}, Lׅ/sd;-><init>(Lׅ/g21;Lׅ/ii1;Lׅ/v11;)V

    .line 6
    .line 7
    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    iget p2, p3, Lׅ/m22;->y:I

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p2, -0x1

    .line 14
    :goto_0
    invoke-virtual {p1, p2}, Lׅ/sd;->G(I)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-virtual {p1, p2}, Lׅ/sd;->p0(Lׅ/ii1;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lׅ/sd;->k0()V

    .line 22
    .line 23
    .line 24
    :goto_1
    if-eqz p3, :cond_3

    .line 25
    .line 26
    iget-object p2, p3, Lׅ/m22;->i:Landroid/net/Uri;

    .line 27
    .line 28
    iput-object p2, p1, Lׅ/cw0;->b:Landroid/net/Uri;

    .line 29
    .line 30
    iget p2, p3, Lׅ/m22;->X:I

    .line 31
    .line 32
    iput p2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->l0:I

    .line 33
    .line 34
    if-eqz p4, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-static {p2}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

    .line 45
    .line 46
    invoke-virtual {p2}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->isActivityStarted()Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_2

    .line 51
    .line 52
    const/4 p2, 0x1

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/4 p2, 0x0

    .line 55
    :goto_2
    invoke-virtual {p1, p3, p2}, Lׅ/cw0;->s0(Lׅ/m22;Z)V

    .line 56
    .line 57
    .line 58
    :cond_3
    return-object p1
.end method

.method public final y1(ILjava/lang/Object;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_3

    .line 6
    .line 7
    :cond_0
    const-string v1, "settings"

    .line 8
    .line 9
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    instance-of v2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 14
    .line 15
    if-eqz v2, :cond_b

    .line 16
    .line 17
    check-cast p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 18
    .line 19
    iget-object p1, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 20
    .line 21
    array-length p3, p1

    .line 22
    const/4 v0, 0x1

    .line 23
    if-ne p3, v0, :cond_10

    .line 24
    .line 25
    iget-object p3, p0, Lׅ/zv0;->b0:Lׅ/bf1;

    .line 26
    .line 27
    invoke-virtual {p2, p3}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->В(Lׅ/bf1;)Lׅ/ae1;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    instance-of v1, v1, Lׅ/ie1;

    .line 32
    .line 33
    if-eqz v1, :cond_10

    .line 34
    .line 35
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->e0:Lcom/maxmpz/widget/list/PowerList;

    .line 36
    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_1
    invoke-virtual {p2, p3}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->В(Lׅ/bf1;)Lׅ/ae1;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    instance-of p3, p3, Lׅ/ie1;

    .line 46
    .line 47
    if-nez p3, :cond_2

    .line 48
    .line 49
    goto/16 :goto_3

    .line 50
    .line 51
    :cond_2
    iget-object p2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 52
    .line 53
    if-eqz p2, :cond_10

    .line 54
    .line 55
    invoke-virtual {p2}, Landroid/content/ContentValues;->size()I

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    if-nez p3, :cond_3

    .line 60
    .line 61
    goto/16 :goto_3

    .line 62
    .line 63
    :cond_3
    array-length p3, p1

    .line 64
    if-eq p3, v0, :cond_4

    .line 65
    .line 66
    goto/16 :goto_3

    .line 67
    .line 68
    :cond_4
    const/4 p3, 0x0

    .line 69
    aget-wide v0, p1, p3

    .line 70
    .line 71
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->p0:Lׅ/en0;

    .line 72
    .line 73
    invoke-virtual {p1, v0, v1}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    check-cast p3, Lׅ/vg0;

    .line 78
    .line 79
    if-nez p3, :cond_5

    .line 80
    .line 81
    new-instance p3, Lׅ/vg0;

    .line 82
    .line 83
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v0, v1, p3}, Lׅ/en0;->Х(JLjava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    :cond_5
    const-string p1, "title_tag"

    .line 90
    .line 91
    invoke-virtual {p2, p1}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iput-object p1, p3, Lׅ/vg0;->B:Ljava/lang/String;

    .line 96
    .line 97
    const-string p1, "album_tag"

    .line 98
    .line 99
    invoke-virtual {p2, p1}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const-string v0, "artist_tag"

    .line 104
    .line 105
    invoke-virtual {p2, v0}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    if-nez p1, :cond_6

    .line 110
    .line 111
    if-eqz p2, :cond_9

    .line 112
    .line 113
    :cond_6
    if-nez p1, :cond_7

    .line 114
    .line 115
    iput-object p2, p3, Lׅ/vg0;->А:Ljava/lang/String;

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_7
    if-eqz p2, :cond_8

    .line 119
    .line 120
    const-string v0, " - "

    .line 121
    .line 122
    invoke-static {p2, v0, p1}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iput-object p1, p3, Lׅ/vg0;->А:Ljava/lang/String;

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_8
    const-string p1, ""

    .line 130
    .line 131
    iput-object p1, p3, Lׅ/vg0;->А:Ljava/lang/String;

    .line 132
    .line 133
    :cond_9
    :goto_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 134
    .line 135
    if-eqz p1, :cond_a

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_a
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 139
    .line 140
    :goto_1
    if-eqz p1, :cond_10

    .line 141
    .line 142
    invoke-virtual {p1}, Lׅ/sd;->L()Z

    .line 143
    .line 144
    .line 145
    move-result p2

    .line 146
    if-eqz p2, :cond_10

    .line 147
    .line 148
    iget-object p2, p1, Lׅ/sd;->р:Lׅ/aj0;

    .line 149
    .line 150
    check-cast p2, Lׅ/P;

    .line 151
    .line 152
    invoke-virtual {p2}, Lׅ/aj0;->g()Z

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    if-eqz p2, :cond_10

    .line 157
    .line 158
    invoke-virtual {p1}, Lׅ/cw0;->A()V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_b
    if-eqz p2, :cond_d

    .line 163
    .line 164
    if-nez v1, :cond_d

    .line 165
    .line 166
    instance-of v2, p2, Lׅ/rg1;

    .line 167
    .line 168
    if-eqz v2, :cond_10

    .line 169
    .line 170
    instance-of v2, p2, Lׅ/lh1;

    .line 171
    .line 172
    if-nez v2, :cond_c

    .line 173
    .line 174
    instance-of v2, p2, Lׅ/bf1;

    .line 175
    .line 176
    if-nez v2, :cond_c

    .line 177
    .line 178
    instance-of p2, p2, Lׅ/yg1;

    .line 179
    .line 180
    if-nez p2, :cond_c

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_c
    return-void

    .line 184
    :cond_d
    :goto_2
    if-nez v1, :cond_e

    .line 185
    .line 186
    and-int/lit8 p1, p1, 0x5

    .line 187
    .line 188
    :cond_e
    if-eqz p3, :cond_f

    .line 189
    .line 190
    invoke-virtual {v0}, Lׅ/sd;->k0()V

    .line 191
    .line 192
    .line 193
    :cond_f
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->e0:Lcom/maxmpz/widget/list/PowerList;

    .line 194
    .line 195
    if-eqz v1, :cond_10

    .line 196
    .line 197
    if-eqz p1, :cond_10

    .line 198
    .line 199
    invoke-virtual {p1}, Lcom/maxmpz/widget/list/PowerList;->j0()V

    .line 200
    .line 201
    .line 202
    :cond_10
    :goto_3
    return-void
.end method

.method public final z1(ILׅ/m22;ZZ)V
    .locals 14

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->isActivityStarted()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v9, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->e0:Lcom/maxmpz/widget/list/PowerList;

    .line 18
    .line 19
    const/4 v10, 0x1

    .line 20
    if-eqz v1, :cond_c

    .line 21
    .line 22
    iget-boolean v2, p0, Lׅ/zv0;->w:Z

    .line 23
    .line 24
    if-eqz v2, :cond_c

    .line 25
    .line 26
    if-eqz v9, :cond_c

    .line 27
    .line 28
    iget-boolean v2, v9, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 29
    .line 30
    if-eqz v2, :cond_c

    .line 31
    .line 32
    if-eq p1, v10, :cond_c

    .line 33
    .line 34
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 35
    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    goto/16 :goto_5

    .line 39
    .line 40
    :cond_0
    const/4 v11, 0x0

    .line 41
    iput-boolean v11, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->j0:Z

    .line 42
    .line 43
    const/4 v12, 0x0

    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    new-instance v0, Lׅ/ii1;

    .line 47
    .line 48
    iget-object v1, p0, Lׅ/zv0;->b0:Lׅ/bf1;

    .line 49
    .line 50
    invoke-virtual {v1}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-direct {v0, v2, v1}, Lׅ/ii1;-><init>(Lׅ/rg1;Landroid/net/Uri;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v12, v0, v12, v11}, Lcom/maxmpz/audioplayer/widget/Navbar;->x1(Lׅ/cw0;Lׅ/ii1;Lׅ/m22;Z)Lׅ/cw0;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 70
    .line 71
    iput v11, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->l0:I

    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    iget-object v2, v0, Lׅ/m22;->Z:Lׅ/ie1;

    .line 75
    .line 76
    iget v3, v0, Lׅ/m22;->X:I

    .line 77
    .line 78
    iget v4, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->l0:I

    .line 79
    .line 80
    if-eq v3, v4, :cond_2

    .line 81
    .line 82
    const/4 v5, 0x1

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    const/4 v5, 0x0

    .line 85
    :goto_0
    iget-object v6, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 86
    .line 87
    if-eqz p4, :cond_3

    .line 88
    .line 89
    iget-boolean v7, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->o0:Z

    .line 90
    .line 91
    if-eqz v7, :cond_3

    .line 92
    .line 93
    if-eqz v1, :cond_3

    .line 94
    .line 95
    const/4 v7, 0x1

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    const/4 v7, 0x0

    .line 98
    :goto_1
    if-eqz v6, :cond_5

    .line 99
    .line 100
    if-eqz v5, :cond_5

    .line 101
    .line 102
    if-eqz v4, :cond_5

    .line 103
    .line 104
    invoke-virtual {v0}, Lׅ/m22;->х()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    const/4 v4, 0x3

    .line 109
    if-eq v1, v4, :cond_4

    .line 110
    .line 111
    const/4 v4, 0x4

    .line 112
    if-eq v1, v4, :cond_4

    .line 113
    .line 114
    invoke-virtual {v0}, Lׅ/m22;->х()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    const/4 v4, 0x5

    .line 119
    if-ne v1, v4, :cond_5

    .line 120
    .line 121
    :cond_4
    const/4 v1, 0x1

    .line 122
    goto :goto_2

    .line 123
    :cond_5
    const/4 v1, 0x0

    .line 124
    :goto_2
    if-eqz v6, :cond_6

    .line 125
    .line 126
    iget v4, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->l0:I

    .line 127
    .line 128
    if-eq v3, v4, :cond_6

    .line 129
    .line 130
    instance-of v3, v2, Lׅ/jh1;

    .line 131
    .line 132
    if-eqz v3, :cond_6

    .line 133
    .line 134
    const/4 v3, 0x1

    .line 135
    goto :goto_3

    .line 136
    :cond_6
    const/4 v3, 0x0

    .line 137
    :goto_3
    iget-boolean v4, v0, Lׅ/m22;->d:Z

    .line 138
    .line 139
    iput-boolean v4, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->m0:Z

    .line 140
    .line 141
    if-eqz v6, :cond_8

    .line 142
    .line 143
    invoke-virtual {v6}, Lׅ/sd;->a()Z

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    if-eqz v4, :cond_8

    .line 148
    .line 149
    if-nez v1, :cond_8

    .line 150
    .line 151
    if-nez v3, :cond_8

    .line 152
    .line 153
    if-eqz v5, :cond_7

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_7
    invoke-virtual {v6, v0, v7}, Lׅ/cw0;->s0(Lׅ/m22;Z)V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :cond_8
    :goto_4
    iget-object v3, v0, Lׅ/m22;->j:Landroid/net/Uri;

    .line 161
    .line 162
    new-instance v4, Lׅ/ii1;

    .line 163
    .line 164
    invoke-direct {v4, v2, v3}, Lׅ/ii1;-><init>(Lׅ/rg1;Landroid/net/Uri;)V

    .line 165
    .line 166
    .line 167
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->p0:Lׅ/en0;

    .line 168
    .line 169
    if-nez v1, :cond_a

    .line 170
    .line 171
    invoke-virtual {p0, v6, v4, v0, v7}, Lcom/maxmpz/audioplayer/widget/Navbar;->x1(Lׅ/cw0;Lׅ/ii1;Lׅ/m22;Z)Lׅ/cw0;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 176
    .line 177
    if-nez v1, :cond_9

    .line 178
    .line 179
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->h0:Lׅ/cw0;

    .line 180
    .line 181
    invoke-virtual {v0, v2}, Lׅ/cw0;->Х(Lׅ/en0;)V

    .line 182
    .line 183
    .line 184
    :cond_9
    return-void

    .line 185
    :cond_a
    invoke-virtual {p0, v12, v4, v0, v11}, Lcom/maxmpz/audioplayer/widget/Navbar;->x1(Lׅ/cw0;Lׅ/ii1;Lׅ/m22;Z)Lׅ/cw0;

    .line 186
    .line 187
    .line 188
    move-result-object v13

    .line 189
    iput-object v13, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 190
    .line 191
    invoke-virtual {v13, v2}, Lׅ/cw0;->Х(Lׅ/en0;)V

    .line 192
    .line 193
    .line 194
    iget-object v0, v9, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 195
    .line 196
    invoke-virtual {v13}, Lׅ/sd;->u()Lׅ/k32;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    iget-object v1, v6, Lׅ/sd;->р:Lׅ/aj0;

    .line 201
    .line 202
    check-cast v1, Lׅ/P;

    .line 203
    .line 204
    iget v4, v1, Lׅ/P;->r:I

    .line 205
    .line 206
    iget-object v1, v13, Lׅ/sd;->р:Lׅ/aj0;

    .line 207
    .line 208
    check-cast v1, Lׅ/P;

    .line 209
    .line 210
    iget v5, v1, Lׅ/P;->r:I

    .line 211
    .line 212
    const/4 v6, 0x0

    .line 213
    const/4 v2, 0x0

    .line 214
    const-class v1, Lcom/maxmpz/widget/list/PowerListGenericPivotTransitionBase$PowerListForwardGenericPivotTransition;

    .line 215
    .line 216
    move-object v8, p0

    .line 217
    invoke-virtual/range {v0 .. v8}, Lׅ/l32;->X(Ljava/lang/Class;Lׅ/x22;Lׅ/k32;IIZZLׅ/f32;)Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-eqz v0, :cond_b

    .line 222
    .line 223
    iget-object v0, v9, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 224
    .line 225
    const v1, 0x3eb33333    # 0.35f

    .line 226
    .line 227
    .line 228
    invoke-virtual {v0, v10, v7, v11, v1}, Lׅ/l32;->A(ZZZF)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :cond_b
    invoke-virtual {v13}, Lׅ/sd;->i0()V

    .line 233
    .line 234
    .line 235
    iput-object v12, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->i0:Lׅ/cw0;

    .line 236
    .line 237
    return-void

    .line 238
    :cond_c
    :goto_5
    iput-boolean v10, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->j0:Z

    .line 239
    .line 240
    move/from16 v0, p3

    .line 241
    .line 242
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->k0:Z

    .line 243
    .line 244
    return-void
.end method

.method public final Х()Lcom/maxmpz/widget/list/PowerList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/Navbar;->e0:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    return-object v0
.end method

.method public final с()Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method
