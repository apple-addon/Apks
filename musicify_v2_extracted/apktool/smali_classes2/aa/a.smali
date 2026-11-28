.class public final Laa/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ9/a;


# instance fields
.field public final a:LY9/f;

.field public final b:Lpa/e;

.field public final c:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(LY9/f;Lpa/e;Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    const-string v0, "wranglerPlayerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "remoteClient"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "listeners"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Laa/a;->a:LY9/f;

    .line 20
    .line 21
    iput-object p2, p0, Laa/a;->b:Lpa/e;

    .line 22
    .line 23
    invoke-static {p3}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Laa/a;->c:Ljava/util/ArrayList;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final a(LZ9/a$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Laa/a;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Laa/a;->c:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p0

    .line 12
    monitor-exit v0

    .line 13
    throw p0
.end method

.method public final b()V
    .locals 5

    .line 1
    iget-object p0, p0, Laa/a;->b:Lpa/e;

    .line 2
    .line 3
    iget-object v0, p0, Lpa/e;->e:Lsa/f;

    .line 4
    .line 5
    invoke-virtual {v0}, Lsa/f;->c()V

    .line 6
    .line 7
    .line 8
    iget v0, p0, Lpa/e;->g:I

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lpa/e;->a:Landroid/content/Context;

    .line 14
    .line 15
    const-string v2, "audio"

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v2, "null cannot be cast to non-null type android.media.AudioManager"

    .line 22
    .line 23
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast v0, Landroid/media/AudioManager;

    .line 27
    .line 28
    iget v2, p0, Lpa/e;->g:I

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x3

    .line 32
    invoke-virtual {v0, v4, v2, v3}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 33
    .line 34
    .line 35
    iput v1, p0, Lpa/e;->g:I

    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Laa/a;->b:Lpa/e;

    .line 2
    .line 3
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 4
    .line 5
    iget-object p0, p0, Lsa/f;->j:Lpa/a;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lpa/a;->h:Ljava/lang/String;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final d()[Lwc/a;
    .locals 6

    .line 1
    iget-object p0, p0, Laa/a;->b:Lpa/e;

    .line 2
    .line 3
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 4
    .line 5
    iget-object p0, p0, Lsa/f;->g:[Lwc/a;

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    array-length v1, p0

    .line 13
    const/4 v2, 0x0

    .line 14
    move v3, v2

    .line 15
    :goto_0
    if-ge v3, v1, :cond_1

    .line 16
    .line 17
    aget-object v4, p0, v3

    .line 18
    .line 19
    iget-boolean v5, v4, Lwc/a;->g:Z

    .line 20
    .line 21
    if-nez v5, :cond_0

    .line 22
    .line 23
    invoke-interface {v0, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    new-array p0, v2, [Lwc/a;

    .line 30
    .line 31
    invoke-interface {v0, p0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, [Lwc/a;

    .line 36
    .line 37
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Laa/a;->b:Lpa/e;

    .line 2
    .line 3
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 4
    .line 5
    iget-object p0, p0, Lsa/f;->j:Lpa/a;

    .line 6
    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lpa/a;->i:Ljava/lang/String;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object p0

    .line 15
    :cond_1
    :goto_0
    const-string p0, ""

    .line 16
    .line 17
    return-object p0
.end method

.method public final f(LZ9/a$a;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Laa/a;->c:Ljava/util/ArrayList;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object p0, p0, Laa/a;->c:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    monitor-exit v0

    .line 18
    throw p0
.end method

.method public final k()Z
    .locals 1

    .line 1
    iget-object p0, p0, Laa/a;->b:Lpa/e;

    .line 2
    .line 3
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 4
    .line 5
    iget-object p0, p0, Lsa/f;->d:Lsa/f$a;

    .line 6
    .line 7
    sget-object v0, Lsa/f$a;->Connected:Lsa/f$a;

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final setVolume(F)V
    .locals 3

    .line 1
    const v0, -0x42333333    # -0.1f

    .line 2
    .line 3
    .line 4
    cmpl-float v0, p1, v0

    .line 5
    .line 6
    if-ltz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Laa/a;->a:LY9/f;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 14
    .line 15
    sget-object v0, LXj/b;->b:LXj/b;

    .line 16
    .line 17
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, LY9/q;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-direct {v1, p0, p1, v2}, LY9/q;-><init>(LY9/f;FLkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x3

    .line 28
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method
