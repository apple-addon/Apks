.class public final LJ4/o1$b;
.super LK4/x$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final d:Landroid/os/Handler;

.field public final synthetic e:LJ4/o1;


# direct methods
.method public constructor <init>(LJ4/o1;Landroid/os/Looper;)V
    .locals 1

    .line 1
    iput-object p1, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    invoke-direct {p0}, LK4/x$a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/os/Handler;

    .line 7
    .line 8
    new-instance v0, LJ4/p1;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LJ4/p1;-><init>(LJ4/o1$b;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p1, p2, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LJ4/o1$b;->d:Landroid/os/Handler;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(LK4/x$d;)V
    .locals 11

    .line 1
    iget-object v0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 4
    .line 5
    new-instance v2, LJ4/o1$d;

    .line 6
    .line 7
    iget v9, v1, LJ4/o1$d;->g:I

    .line 8
    .line 9
    iget-object v6, v1, LJ4/o1$d;->d:Ljava/util/List;

    .line 10
    .line 11
    iget-object v10, v1, LJ4/o1$d;->h:Landroid/os/Bundle;

    .line 12
    .line 13
    iget-object v4, v1, LJ4/o1$d;->b:LK4/C;

    .line 14
    .line 15
    iget-object v5, v1, LJ4/o1$d;->c:LK4/z;

    .line 16
    .line 17
    iget-object v7, v1, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 18
    .line 19
    iget v8, v1, LJ4/o1$d;->f:I

    .line 20
    .line 21
    move-object v3, p1

    .line 22
    invoke-direct/range {v2 .. v10}, LJ4/o1$d;-><init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 26
    .line 27
    invoke-virtual {p0}, LJ4/o1$b;->o()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final b(Z)V
    .locals 4

    .line 1
    iget-object p0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, v0, LJ4/B;->e:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-ne v1, v2, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x0

    .line 25
    :goto_0
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 26
    .line 27
    .line 28
    new-instance v1, Landroid/os/Bundle;

    .line 29
    .line 30
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v2, "androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED"

    .line 34
    .line 35
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    new-instance p1, LJ4/r4;

    .line 43
    .line 44
    const-string v2, "androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED"

    .line 45
    .line 46
    sget-object v3, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-direct {p1, v2, v3}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, v0, LJ4/B;->d:LJ4/B$a;

    .line 52
    .line 53
    invoke-interface {v0, p0, p1, v1}, LJ4/B$a;->i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final c(Landroid/os/Bundle;)V
    .locals 9

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    .line 8
    :cond_0
    move-object v8, p1

    .line 9
    iget-object p1, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 10
    .line 11
    iget-object v0, p1, LJ4/o1;->n:LJ4/o1$d;

    .line 12
    .line 13
    move-object v1, v0

    .line 14
    new-instance v0, LJ4/o1$d;

    .line 15
    .line 16
    iget v6, v1, LJ4/o1$d;->f:I

    .line 17
    .line 18
    iget-object v4, v1, LJ4/o1$d;->d:Ljava/util/List;

    .line 19
    .line 20
    iget-object v5, v1, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 21
    .line 22
    move-object v2, v1

    .line 23
    iget-object v1, v2, LJ4/o1$d;->a:LK4/x$d;

    .line 24
    .line 25
    move-object v3, v2

    .line 26
    iget-object v2, v3, LJ4/o1$d;->b:LK4/C;

    .line 27
    .line 28
    move-object v7, v3

    .line 29
    iget-object v3, v7, LJ4/o1$d;->c:LK4/z;

    .line 30
    .line 31
    iget v7, v7, LJ4/o1$d;->g:I

    .line 32
    .line 33
    invoke-direct/range {v0 .. v8}, LJ4/o1$d;-><init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p1, LJ4/o1;->n:LJ4/o1$d;

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    iput-boolean v0, p1, LJ4/o1;->o:Z

    .line 40
    .line 41
    invoke-virtual {p0}, LJ4/o1$b;->o()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final d(LK4/z;)V
    .locals 11

    .line 1
    iget-object v0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 4
    .line 5
    new-instance v2, LJ4/o1$d;

    .line 6
    .line 7
    iget v9, v1, LJ4/o1$d;->g:I

    .line 8
    .line 9
    iget-object v7, v1, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 10
    .line 11
    iget v8, v1, LJ4/o1$d;->f:I

    .line 12
    .line 13
    iget-object v3, v1, LJ4/o1$d;->a:LK4/x$d;

    .line 14
    .line 15
    iget-object v4, v1, LJ4/o1$d;->b:LK4/C;

    .line 16
    .line 17
    iget-object v6, v1, LJ4/o1$d;->d:Ljava/util/List;

    .line 18
    .line 19
    iget-object v10, v1, LJ4/o1$d;->h:Landroid/os/Bundle;

    .line 20
    .line 21
    move-object v5, p1

    .line 22
    invoke-direct/range {v2 .. v10}, LJ4/o1$d;-><init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 26
    .line 27
    invoke-virtual {p0}, LJ4/o1$b;->o()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final e(LK4/C;)V
    .locals 11

    .line 1
    iget-object v0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 4
    .line 5
    invoke-static {p1}, LJ4/o1;->f(LK4/C;)LK4/C;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    new-instance v2, LJ4/o1$d;

    .line 10
    .line 11
    iget v9, v1, LJ4/o1$d;->g:I

    .line 12
    .line 13
    iget-object v7, v1, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 14
    .line 15
    iget v8, v1, LJ4/o1$d;->f:I

    .line 16
    .line 17
    iget-object v3, v1, LJ4/o1$d;->a:LK4/x$d;

    .line 18
    .line 19
    iget-object v5, v1, LJ4/o1$d;->c:LK4/z;

    .line 20
    .line 21
    iget-object v6, v1, LJ4/o1$d;->d:Ljava/util/List;

    .line 22
    .line 23
    iget-object v10, v1, LJ4/o1$d;->h:Landroid/os/Bundle;

    .line 24
    .line 25
    invoke-direct/range {v2 .. v10}, LJ4/o1$d;-><init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    iput-object v2, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 29
    .line 30
    invoke-virtual {p0}, LJ4/o1$b;->o()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final f(Ljava/util/ArrayList;)V
    .locals 11

    .line 1
    iget-object v0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 4
    .line 5
    invoke-static {p1}, LJ4/o1;->e(Ljava/util/ArrayList;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    new-instance v2, LJ4/o1$d;

    .line 10
    .line 11
    iget v9, v1, LJ4/o1$d;->g:I

    .line 12
    .line 13
    iget-object v5, v1, LJ4/o1$d;->c:LK4/z;

    .line 14
    .line 15
    iget-object v10, v1, LJ4/o1$d;->h:Landroid/os/Bundle;

    .line 16
    .line 17
    iget-object v3, v1, LJ4/o1$d;->a:LK4/x$d;

    .line 18
    .line 19
    iget-object v4, v1, LJ4/o1$d;->b:LK4/C;

    .line 20
    .line 21
    iget-object v7, v1, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 22
    .line 23
    iget v8, v1, LJ4/o1$d;->f:I

    .line 24
    .line 25
    invoke-direct/range {v2 .. v10}, LJ4/o1$d;-><init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    iput-object v2, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 29
    .line 30
    invoke-virtual {p0}, LJ4/o1$b;->o()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final g(Ljava/lang/CharSequence;)V
    .locals 11

    .line 1
    iget-object v0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 4
    .line 5
    new-instance v2, LJ4/o1$d;

    .line 6
    .line 7
    iget v9, v1, LJ4/o1$d;->g:I

    .line 8
    .line 9
    iget-object v6, v1, LJ4/o1$d;->d:Ljava/util/List;

    .line 10
    .line 11
    iget v8, v1, LJ4/o1$d;->f:I

    .line 12
    .line 13
    iget-object v3, v1, LJ4/o1$d;->a:LK4/x$d;

    .line 14
    .line 15
    iget-object v4, v1, LJ4/o1$d;->b:LK4/C;

    .line 16
    .line 17
    iget-object v5, v1, LJ4/o1$d;->c:LK4/z;

    .line 18
    .line 19
    iget-object v10, v1, LJ4/o1$d;->h:Landroid/os/Bundle;

    .line 20
    .line 21
    move-object v7, p1

    .line 22
    invoke-direct/range {v2 .. v10}, LJ4/o1$d;-><init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 26
    .line 27
    invoke-virtual {p0}, LJ4/o1$b;->o()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final h(I)V
    .locals 11

    .line 1
    iget-object v0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 4
    .line 5
    new-instance v2, LJ4/o1$d;

    .line 6
    .line 7
    iget v9, v1, LJ4/o1$d;->g:I

    .line 8
    .line 9
    iget-object v6, v1, LJ4/o1$d;->d:Ljava/util/List;

    .line 10
    .line 11
    iget-object v7, v1, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 12
    .line 13
    iget-object v3, v1, LJ4/o1$d;->a:LK4/x$d;

    .line 14
    .line 15
    iget-object v4, v1, LJ4/o1$d;->b:LK4/C;

    .line 16
    .line 17
    iget-object v5, v1, LJ4/o1$d;->c:LK4/z;

    .line 18
    .line 19
    iget-object v10, v1, LJ4/o1$d;->h:Landroid/os/Bundle;

    .line 20
    .line 21
    move v8, p1

    .line 22
    invoke-direct/range {v2 .. v10}, LJ4/o1$d;-><init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 26
    .line 27
    invoke-virtual {p0}, LJ4/o1$b;->o()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final i()V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, LJ4/B;->release()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final j(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    if-nez p2, :cond_1

    .line 5
    .line 6
    sget-object p2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 7
    .line 8
    :cond_1
    iget-object p0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 9
    .line 10
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, v0, LJ4/B;->e:Landroid/os/Handler;

    .line 22
    .line 23
    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-ne v1, v2, :cond_2

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 v1, 0x0

    .line 32
    :goto_0
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    new-instance v1, LJ4/r4;

    .line 40
    .line 41
    invoke-direct {v1, p1, p2}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, v0, LJ4/B;->d:LJ4/B$a;

    .line 45
    .line 46
    invoke-interface {p1, p0, v1, p2}, LJ4/B$a;->i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final k()V
    .locals 12

    .line 1
    iget-object v1, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    iget-boolean v0, v1, LJ4/o1;->l:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, LJ4/o1;->s0()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v2, v1, LJ4/o1;->n:LJ4/o1$d;

    .line 12
    .line 13
    iget-object v0, v1, LJ4/o1;->i:LK4/x;

    .line 14
    .line 15
    invoke-virtual {v0}, LK4/x;->c()LK4/C;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, LJ4/o1;->f(LK4/C;)LK4/C;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    iget-object v0, v1, LJ4/o1;->i:LK4/x;

    .line 24
    .line 25
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 26
    .line 27
    iget-object v0, v0, LK4/x$b;->e:LK4/A$h;

    .line 28
    .line 29
    invoke-virtual {v0}, LK4/A$h;->a()LK4/b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v3, -0x1

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    :try_start_0
    invoke-interface {v0}, LK4/b;->getRepeatMode()I

    .line 37
    .line 38
    .line 39
    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    move v9, v0

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception v0

    .line 43
    const-string v4, "Dead object in getRepeatMode."

    .line 44
    .line 45
    invoke-static {v4, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    move v9, v3

    .line 49
    :goto_0
    iget-object v0, v1, LJ4/o1;->i:LK4/x;

    .line 50
    .line 51
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 52
    .line 53
    iget-object v0, v0, LK4/x$b;->e:LK4/A$h;

    .line 54
    .line 55
    invoke-virtual {v0}, LK4/A$h;->a()LK4/b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    :try_start_1
    invoke-interface {v0}, LK4/b;->getShuffleMode()I

    .line 62
    .line 63
    .line 64
    move-result v3
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    .line 65
    :cond_2
    :goto_1
    move v10, v3

    .line 66
    goto :goto_2

    .line 67
    :catch_1
    move-exception v0

    .line 68
    const-string v4, "Dead object in getShuffleMode."

    .line 69
    .line 70
    invoke-static {v4, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :goto_2
    new-instance v3, LJ4/o1$d;

    .line 75
    .line 76
    iget-object v8, v2, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 77
    .line 78
    iget-object v4, v2, LJ4/o1$d;->a:LK4/x$d;

    .line 79
    .line 80
    iget-object v11, v2, LJ4/o1$d;->h:Landroid/os/Bundle;

    .line 81
    .line 82
    iget-object v6, v2, LJ4/o1$d;->c:LK4/z;

    .line 83
    .line 84
    iget-object v7, v2, LJ4/o1$d;->d:Ljava/util/List;

    .line 85
    .line 86
    invoke-direct/range {v3 .. v11}, LJ4/o1$d;-><init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V

    .line 87
    .line 88
    .line 89
    iput-object v3, v1, LJ4/o1;->n:LJ4/o1$d;

    .line 90
    .line 91
    iget-object v0, v1, LJ4/o1;->i:LK4/x;

    .line 92
    .line 93
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 94
    .line 95
    iget-object v0, v0, LK4/x$b;->e:LK4/A$h;

    .line 96
    .line 97
    invoke-virtual {v0}, LK4/A$h;->a()LK4/b;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    const/4 v2, 0x0

    .line 102
    if-eqz v0, :cond_3

    .line 103
    .line 104
    :try_start_2
    invoke-interface {v0}, LK4/b;->r()Z

    .line 105
    .line 106
    .line 107
    move-result v0
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_2

    .line 108
    goto :goto_3

    .line 109
    :catch_2
    move-exception v0

    .line 110
    const-string v3, "Dead object in isCaptioningEnabled."

    .line 111
    .line 112
    invoke-static {v3, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    :cond_3
    move v0, v2

    .line 116
    :goto_3
    invoke-virtual {p0, v0}, LJ4/o1$b;->b(Z)V

    .line 117
    .line 118
    .line 119
    iget-object p0, p0, LJ4/o1$b;->d:Landroid/os/Handler;

    .line 120
    .line 121
    const/4 v0, 0x1

    .line 122
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 123
    .line 124
    .line 125
    iget-object p0, v1, LJ4/o1;->n:LJ4/o1$d;

    .line 126
    .line 127
    invoke-virtual {v1, v2, p0}, LJ4/o1;->i(ZLJ4/o1$d;)V

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method public final l(I)V
    .locals 11

    .line 1
    iget-object v0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 4
    .line 5
    new-instance v2, LJ4/o1$d;

    .line 6
    .line 7
    iget v8, v1, LJ4/o1$d;->f:I

    .line 8
    .line 9
    iget-object v6, v1, LJ4/o1$d;->d:Ljava/util/List;

    .line 10
    .line 11
    iget-object v7, v1, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 12
    .line 13
    iget-object v3, v1, LJ4/o1$d;->a:LK4/x$d;

    .line 14
    .line 15
    iget-object v4, v1, LJ4/o1$d;->b:LK4/C;

    .line 16
    .line 17
    iget-object v5, v1, LJ4/o1$d;->c:LK4/z;

    .line 18
    .line 19
    iget-object v10, v1, LJ4/o1$d;->h:Landroid/os/Bundle;

    .line 20
    .line 21
    move v9, p1

    .line 22
    invoke-direct/range {v2 .. v10}, LJ4/o1$d;-><init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 26
    .line 27
    invoke-virtual {p0}, LJ4/o1$b;->o()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final o()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/o1$b;->d:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 12
    .line 13
    iget-wide v2, p0, LJ4/o1;->h:J

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method
