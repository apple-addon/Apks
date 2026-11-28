.class public final LJ4/i4$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/q2$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/i4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LJ4/q;

.field public final b:I


# direct methods
.method public constructor <init>(LJ4/q;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/i4$a;->a:LJ4/q;

    .line 5
    .line 6
    iput p2, p0, LJ4/i4$a;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final a(ILjava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "LJ4/f;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, LJ4/i4$a;->b:I

    .line 4
    .line 5
    const/4 v3, 0x7

    .line 6
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 7
    .line 8
    if-lt v2, v3, :cond_1

    .line 9
    .line 10
    sget-object v3, LUf/E;->b:LUf/E$b;

    .line 11
    .line 12
    new-instance v3, LUf/E$a;

    .line 13
    .line 14
    invoke-direct {v3}, LUf/E$a;-><init>()V

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-ge v1, v4, :cond_0

    .line 22
    .line 23
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, LJ4/f;

    .line 28
    .line 29
    invoke-virtual {v4, v2}, LJ4/f;->o(I)Landroid/os/Bundle;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v3, v4}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    add-int/2addr v1, v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v3}, LUf/E$a;->g()LUf/l0;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-interface {p0, p1, p2}, LJ4/q;->R0(ILjava/util/List;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    const/16 v3, 0x9

    .line 47
    .line 48
    invoke-static {p2, v0, v0, v3}, LJ4/f;->j(Ljava/util/List;ZZI)LUf/l0;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    sget-object v3, LUf/E;->b:LUf/E$b;

    .line 53
    .line 54
    new-instance v3, LUf/E$a;

    .line 55
    .line 56
    invoke-direct {v3}, LUf/E$a;-><init>()V

    .line 57
    .line 58
    .line 59
    :goto_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-ge v1, v4, :cond_2

    .line 64
    .line 65
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v4, LJ4/f;

    .line 70
    .line 71
    invoke-virtual {v4, v2}, LJ4/f;->o(I)Landroid/os/Bundle;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v3, v4}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    add-int/2addr v1, v0

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-virtual {v3}, LUf/E$a;->g()LUf/l0;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-interface {p0, p1, p2}, LJ4/q;->G(ILjava/util/List;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public final b(ILJ4/u4;ZZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p3, p4}, LJ4/u4;->a(ZZ)LJ4/u4;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2, p5}, LJ4/u4;->c(I)Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 10
    .line 11
    invoke-interface {p0, p1, p2}, LJ4/q;->M2(ILandroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final c(ILJ4/v4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LJ4/v4;->b()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 6
    .line 7
    invoke-interface {p0, p1, p2}, LJ4/q;->L1(ILandroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final d(ILJ4/s4;Lz3/F$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LJ4/s4;->b()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p3}, Lz3/F$a;->c()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 10
    .line 11
    invoke-interface {p0, p1, p2, p3}, LJ4/q;->Y2(ILandroid/os/Bundle;Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final e(ILJ4/r4;Landroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LJ4/r4;->b()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 6
    .line 7
    invoke-interface {p0, p1, p2, p3}, LJ4/q;->P2(ILandroid/os/Bundle;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, LJ4/i4$a;

    .line 12
    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    check-cast p1, LJ4/i4$a;

    .line 17
    .line 18
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 19
    .line 20
    invoke-interface {p0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iget-object p1, p1, LJ4/i4$a;->a:LJ4/q;

    .line 25
    .line 26
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0

    .line 35
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 36
    return p0
.end method

.method public final f(ILandroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LJ4/q;->z3(ILandroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(IILJ4/A1$a;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p3}, LJ4/A1$a;->b()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    :goto_0
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 10
    .line 11
    invoke-interface {p0, p1, p2, p3, p4}, LJ4/q;->O2(IILandroid/os/Bundle;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final h(ILz3/F$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lz3/F$a;->c()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 6
    .line 7
    invoke-interface {p0, p1, p2}, LJ4/q;->J2(ILandroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final i(IILJ4/A1$a;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p3}, LJ4/A1$a;->b()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    :goto_0
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 10
    .line 11
    invoke-interface {p0, p1, p2, p3, p4}, LJ4/q;->t3(IILandroid/os/Bundle;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final j(ILJ4/m4;Lz3/F$a;ZZ)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, LJ4/i4$a;->b:I

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    move v3, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v3, v0

    .line 10
    :goto_0
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 11
    .line 12
    .line 13
    if-nez p4, :cond_2

    .line 14
    .line 15
    const/16 v3, 0x11

    .line 16
    .line 17
    invoke-virtual {p3, v3}, Lz3/F$a;->a(I)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v3, v0

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    :goto_1
    move v3, v1

    .line 27
    :goto_2
    if-nez p5, :cond_3

    .line 28
    .line 29
    const/16 v4, 0x1e

    .line 30
    .line 31
    invoke-virtual {p3, v4}, Lz3/F$a;->a(I)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-nez v4, :cond_4

    .line 36
    .line 37
    :cond_3
    move v0, v1

    .line 38
    :cond_4
    const/4 v4, 0x2

    .line 39
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 40
    .line 41
    if-lt v2, v4, :cond_6

    .line 42
    .line 43
    invoke-virtual {p2, p3, p4, p5}, LJ4/m4;->q(Lz3/F$a;ZZ)LJ4/m4;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    instance-of p3, p0, LJ4/z1;

    .line 48
    .line 49
    if-eqz p3, :cond_5

    .line 50
    .line 51
    new-instance p3, Landroid/os/Bundle;

    .line 52
    .line 53
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance p4, LJ4/m4$b;

    .line 57
    .line 58
    invoke-direct {p4, p2}, LJ4/m4$b;-><init>(LJ4/m4;)V

    .line 59
    .line 60
    .line 61
    sget-object p2, LJ4/m4;->o0:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p3, p2, p4}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 64
    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_5
    invoke-virtual {p2, v2}, LJ4/m4;->t(I)Landroid/os/Bundle;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    :goto_3
    new-instance p2, LJ4/m4$a;

    .line 72
    .line 73
    new-instance p2, Landroid/os/Bundle;

    .line 74
    .line 75
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 76
    .line 77
    .line 78
    sget-object p4, LJ4/m4$a;->d:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {p2, p4, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    sget-object p4, LJ4/m4$a;->e:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p2, p4, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    invoke-interface {p0, p1, p3, p2}, LJ4/q;->Q2(ILandroid/os/Bundle;Landroid/os/Bundle;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_6
    invoke-virtual {p2, p3, p4, v1}, LJ4/m4;->q(Lz3/F$a;ZZ)LJ4/m4;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {p2, v2}, LJ4/m4;->t(I)Landroid/os/Bundle;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-interface {p0, p1, p2, v3}, LJ4/q;->C3(ILandroid/os/Bundle;Z)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public final k(ILJ4/u;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LJ4/u<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Landroid/os/Bundle;

    .line 3
    .line 4
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 5
    .line 6
    .line 7
    sget-object v2, LJ4/u;->g:Ljava/lang/String;

    .line 8
    .line 9
    iget v3, p2, LJ4/u;->a:I

    .line 10
    .line 11
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    sget-object v2, LJ4/u;->h:Ljava/lang/String;

    .line 15
    .line 16
    iget-wide v3, p2, LJ4/u;->b:J

    .line 17
    .line 18
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p2, LJ4/u;->e:LJ4/A1$a;

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2}, LJ4/A1$a;->b()Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    sget-object v3, LJ4/u;->i:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v2, p2, LJ4/u;->f:LJ4/t4;

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-virtual {v2}, LJ4/t4;->b()Landroid/os/Bundle;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    sget-object v3, LJ4/u;->l:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    sget-object v2, LJ4/u;->k:Ljava/lang/String;

    .line 48
    .line 49
    iget v3, p2, LJ4/u;->d:I

    .line 50
    .line 51
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p2, LJ4/u;->c:Ljava/lang/Object;

    .line 55
    .line 56
    if-nez p2, :cond_2

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    if-eq v3, v0, :cond_6

    .line 60
    .line 61
    sget-object v2, LJ4/u;->j:Ljava/lang/String;

    .line 62
    .line 63
    const/4 v4, 0x2

    .line 64
    const/4 v5, 0x0

    .line 65
    iget v6, p0, LJ4/i4$a;->b:I

    .line 66
    .line 67
    if-eq v3, v4, :cond_5

    .line 68
    .line 69
    const/4 v4, 0x3

    .line 70
    if-eq v3, v4, :cond_3

    .line 71
    .line 72
    const/4 p2, 0x4

    .line 73
    if-eq v3, p2, :cond_6

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    new-instance v3, Lz3/i;

    .line 77
    .line 78
    check-cast p2, LUf/E;

    .line 79
    .line 80
    sget-object v4, LUf/E;->b:LUf/E$b;

    .line 81
    .line 82
    new-instance v4, LUf/E$a;

    .line 83
    .line 84
    invoke-direct {v4}, LUf/E$a;-><init>()V

    .line 85
    .line 86
    .line 87
    move v7, v5

    .line 88
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    if-ge v7, v8, :cond_4

    .line 93
    .line 94
    invoke-interface {p2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    check-cast v8, Lz3/w;

    .line 99
    .line 100
    invoke-virtual {v8, v6, v5}, Lz3/w;->d(IZ)Landroid/os/Bundle;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    invoke-virtual {v4, v8}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    add-int/2addr v7, v0

    .line 108
    goto :goto_0

    .line 109
    :cond_4
    invoke-virtual {v4}, LUf/E$a;->g()LUf/l0;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-direct {v3, p2}, Lz3/i;-><init>(Ljava/util/List;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_5
    check-cast p2, Lz3/w;

    .line 121
    .line 122
    invoke-virtual {p2, v6, v5}, Lz3/w;->d(IZ)Landroid/os/Bundle;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    invoke-virtual {v1, v2, p2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 127
    .line 128
    .line 129
    :goto_1
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 130
    .line 131
    invoke-interface {p0, p1, v1}, LJ4/q;->W0(ILandroid/os/Bundle;)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 136
    .line 137
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 138
    .line 139
    .line 140
    throw p0
.end method

.method public final w(I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LJ4/q;->w(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y(III)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LJ4/i4$a;->a:LJ4/q;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, LJ4/q;->y(III)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
