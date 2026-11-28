.class public final LJ4/z1;
.super LJ4/q$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/z1$a;
    }
.end annotation


# instance fields
.field public final f:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LJ4/e1;",
            ">;"
        }
    .end annotation
.end field

.field public g:I


# direct methods
.method public constructor <init>(LJ4/e1;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.media3.session.IMediaController"

    .line 5
    .line 6
    invoke-virtual {p0, p0, v0}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LJ4/z1;->f:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    const/4 p1, -0x1

    .line 17
    iput p1, p0, LJ4/z1;->g:I

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final A(LJ4/z1$a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "LJ4/e1;",
            ">(",
            "LJ4/z1$a<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    :try_start_0
    iget-object p0, p0, LJ4/z1;->f:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, LJ4/e1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    :try_start_1
    invoke-virtual {p0}, LJ4/e1;->t0()LJ4/B;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v2, v2, LJ4/B;->e:Landroid/os/Handler;

    .line 24
    .line 25
    new-instance v3, LJ4/u1;

    .line 26
    .line 27
    invoke-direct {v3, p0, p1}, LJ4/u1;-><init>(LJ4/e1;LJ4/z1$a;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v2, v3}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 39
    .line 40
    .line 41
    throw p0
.end method

.method public final B()V
    .locals 1

    .line 1
    new-instance v0, LJ4/w1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final C3(ILandroid/os/Bundle;Z)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, LJ4/m4$a;

    .line 2
    .line 3
    new-instance v0, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    .line 8
    sget-object v1, LJ4/m4$a;->d:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1, p3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    sget-object p3, LJ4/m4$a;->e:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, p3, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, v0}, LJ4/z1;->Q2(ILandroid/os/Bundle;Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final G(ILjava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget v0, p0, LJ4/z1;->g:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    :goto_0
    return-void

    .line 10
    :cond_1
    :try_start_0
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 11
    .line 12
    new-instance v0, LUf/E$a;

    .line 13
    .line 14
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-ge v1, v2, :cond_2

    .line 23
    .line 24
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroid/os/Bundle;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget v3, p0, LJ4/z1;->g:I

    .line 34
    .line 35
    invoke-static {v3, v2}, LJ4/f;->i(ILandroid/os/Bundle;)LJ4/f;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 46
    .line 47
    .line 48
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    new-instance v0, LJ4/s1;

    .line 50
    .line 51
    invoke-direct {v0, p1, p2}, LJ4/s1;-><init>(ILUf/l0;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :catch_0
    move-exception p0

    .line 59
    const-string p1, "Ignoring malformed Bundle for CommandButton"

    .line 60
    .line 61
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final J2(ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    :try_start_0
    invoke-static {p2}, Lz3/F$a;->b(Landroid/os/Bundle;)Lz3/F$a;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    new-instance p2, LJ3/g;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    invoke-direct {p2, p1, v0}, LJ3/g;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p2}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception p0

    .line 19
    const-string p1, "Ignoring malformed Bundle for Commands"

    .line 20
    .line 21
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final L1(ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    :try_start_0
    invoke-static {p2}, LJ4/v4;->a(Landroid/os/Bundle;)LJ4/v4;

    .line 5
    .line 6
    .line 7
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    invoke-virtual {p0, p1, p2}, LJ4/z1;->j1(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catch_0
    move-exception p0

    .line 13
    const-string p1, "Ignoring malformed Bundle for SessionResult"

    .line 14
    .line 15
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final M2(ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget p1, p0, LJ4/z1;->g:I

    .line 5
    .line 6
    const/4 v0, -0x1

    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    :goto_0
    return-void

    .line 10
    :cond_1
    :try_start_0
    invoke-static {p1, p2}, LJ4/u4;->b(ILandroid/os/Bundle;)LJ4/u4;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    new-instance p2, LJ4/H0;

    .line 15
    .line 16
    invoke-direct {p2, p1}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p2}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catch_0
    move-exception p0

    .line 24
    const-string p1, "Ignoring malformed Bundle for SessionPositionInfo"

    .line 25
    .line 26
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final O2(IILandroid/os/Bundle;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string p0, "onChildrenChanged(): Ignoring empty parentId"

    .line 8
    .line 9
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    if-gez p2, :cond_1

    .line 14
    .line 15
    const-string p0, "onChildrenChanged(): Ignoring negative itemCount: "

    .line 16
    .line 17
    invoke-static {p2, p0}, LA3/f;->f(ILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    if-nez p3, :cond_2

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    :try_start_0
    invoke-static {p3}, LJ4/A1$a;->a(Landroid/os/Bundle;)LJ4/A1$a;

    .line 26
    .line 27
    .line 28
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    :goto_0
    new-instance p3, LJ4/x1;

    .line 30
    .line 31
    invoke-direct {p3, p4, p2, p1}, LJ4/x1;-><init>(Ljava/lang/String;ILJ4/A1$a;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p3}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catch_0
    move-exception p0

    .line 39
    const-string p1, "Ignoring malformed Bundle for LibraryParams"

    .line 40
    .line 41
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final P2(ILandroid/os/Bundle;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-static {p2}, LJ4/r4;->a(Landroid/os/Bundle;)LJ4/r4;

    .line 7
    .line 8
    .line 9
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    new-instance v0, LJ4/y1;

    .line 11
    .line 12
    invoke-direct {v0, p1, p2, p3}, LJ4/y1;-><init>(ILJ4/r4;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception p0

    .line 20
    const-string p1, "Ignoring malformed Bundle for SessionCommand"

    .line 21
    .line 22
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    :goto_0
    const-string p0, "Ignoring custom command with null args."

    .line 27
    .line 28
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final Q2(ILandroid/os/Bundle;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget p1, p0, LJ4/z1;->g:I

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    :try_start_0
    invoke-static {p1, p2}, LJ4/m4;->r(ILandroid/os/Bundle;)LJ4/m4;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    .line 16
    :try_start_1
    new-instance p2, LJ4/m4$a;

    .line 17
    .line 18
    sget-object v0, LJ4/m4$a;->d:Ljava/lang/String;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p3, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    sget-object v2, LJ4/m4$a;->e:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p3, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    invoke-direct {p2, v0, p3}, LJ4/m4$a;-><init>(ZZ)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 32
    .line 33
    .line 34
    new-instance p3, LJ4/t1;

    .line 35
    .line 36
    invoke-direct {p3, p1, p2}, LJ4/t1;-><init>(LJ4/m4;LJ4/m4$a;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p3}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catch_0
    move-exception p0

    .line 44
    const-string p1, "Ignoring malformed Bundle for BundlingExclusions"

    .line 45
    .line 46
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :catch_1
    move-exception p0

    .line 51
    const-string p1, "Ignoring malformed Bundle for PlayerInfo"

    .line 52
    .line 53
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    :goto_0
    return-void
.end method

.method public final R0(ILjava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget v0, p0, LJ4/z1;->g:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    :goto_0
    return-void

    .line 10
    :cond_1
    :try_start_0
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 11
    .line 12
    new-instance v0, LUf/E$a;

    .line 13
    .line 14
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-ge v1, v2, :cond_2

    .line 23
    .line 24
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroid/os/Bundle;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget v3, p0, LJ4/z1;->g:I

    .line 34
    .line 35
    invoke-static {v3, v2}, LJ4/f;->i(ILandroid/os/Bundle;)LJ4/f;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 46
    .line 47
    .line 48
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    new-instance v0, LJ4/q1;

    .line 50
    .line 51
    invoke-direct {v0, p1, p2}, LJ4/q1;-><init>(ILUf/l0;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :catch_0
    move-exception p0

    .line 59
    const-string p1, "Ignoring malformed Bundle for CommandButton"

    .line 60
    .line 61
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final W0(ILandroid/os/Bundle;)V
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget v0, p0, LJ4/z1;->g:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    :goto_0
    return-void

    .line 10
    :cond_1
    :try_start_0
    invoke-static {v0, p2}, LJ4/u;->a(ILandroid/os/Bundle;)LJ4/u;

    .line 11
    .line 12
    .line 13
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    invoke-virtual {p0, p1, p2}, LJ4/z1;->j1(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception p0

    .line 19
    const-string p1, "Ignoring malformed Bundle for LibraryResult"

    .line 20
    .line 21
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final Y2(ILandroid/os/Bundle;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-static {p2}, LJ4/s4;->a(Landroid/os/Bundle;)LJ4/s4;

    .line 7
    .line 8
    .line 9
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    .line 10
    :try_start_1
    invoke-static {p3}, Lz3/F$a;->b(Landroid/os/Bundle;)Lz3/F$a;

    .line 11
    .line 12
    .line 13
    move-result-object p2
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 14
    new-instance p3, LJ4/P;

    .line 15
    .line 16
    invoke-direct {p3, p1, p2}, LJ4/P;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p3}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catch_0
    move-exception p0

    .line 24
    const-string p1, "Ignoring malformed Bundle for Commands"

    .line 25
    .line 26
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :catch_1
    move-exception p0

    .line 31
    const-string p1, "Ignoring malformed Bundle for SessionCommands"

    .line 32
    .line 33
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public final j1(ILjava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(ITT;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    :try_start_0
    iget-object p0, p0, LJ4/z1;->f:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, LJ4/e1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    :try_start_1
    iget-object v2, p0, LJ4/e1;->b:LJ4/q4;

    .line 20
    .line 21
    invoke-virtual {v2, p1, p2}, LJ4/q4;->d(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, LJ4/e1;->t0()LJ4/B;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    new-instance v2, LJ4/U0;

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-direct {v2, p1, v3, p0}, LJ4/U0;-><init>(IILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, v2}, LJ4/B;->p0(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    .line 37
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 43
    .line 44
    .line 45
    throw p0
.end method

.method public final o0(ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    :try_start_0
    invoke-static {p2}, LJ4/m;->a(Landroid/os/Bundle;)LJ4/m;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    iget p2, p1, LJ4/m;->b:I

    .line 9
    .line 10
    iput p2, p0, LJ4/z1;->g:I

    .line 11
    .line 12
    new-instance p2, LJ4/G0;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-direct {p2, p1, v0}, LJ4/G0;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catch_0
    move-exception p1

    .line 23
    const-string p2, "Malformed Bundle for ConnectionResult. Disconnected from the session."

    .line 24
    .line 25
    invoke-static {p2, p1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, LJ4/z1;->B()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final t3(IILandroid/os/Bundle;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/RuntimeException;
        }
    .end annotation

    .line 1
    invoke-static {p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string p0, "onSearchResultChanged(): Ignoring empty query"

    .line 8
    .line 9
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    if-gez p2, :cond_1

    .line 14
    .line 15
    const-string p0, "onSearchResultChanged(): Ignoring negative itemCount: "

    .line 16
    .line 17
    invoke-static {p2, p0}, LA3/f;->f(ILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    if-nez p3, :cond_2

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    :try_start_0
    invoke-static {p3}, LJ4/A1$a;->a(Landroid/os/Bundle;)LJ4/A1$a;

    .line 26
    .line 27
    .line 28
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    :goto_0
    new-instance p3, LJ4/I;

    .line 30
    .line 31
    invoke-direct {p3, p4, p2, p1}, LJ4/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p3}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catch_0
    move-exception p0

    .line 39
    const-string p1, "Ignoring malformed Bundle for LibraryParams"

    .line 40
    .line 41
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final w(I)V
    .locals 0

    .line 1
    new-instance p1, LJ3/l;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final y(III)V
    .locals 0

    .line 1
    new-instance p1, LJ4/v1;

    .line 2
    .line 3
    invoke-direct {p1, p2, p3}, LJ4/v1;-><init>(II)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final z3(ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-static {p2}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const-string p0, "Ignoring null Bundle for extras"

    .line 8
    .line 9
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p2, LJ4/U;

    .line 14
    .line 15
    invoke-direct {p2, p1}, LJ4/U;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
