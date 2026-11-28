.class public final synthetic LJ4/f4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/G2;

.field public final synthetic b:LZf/v;

.field public final synthetic c:LC3/o;

.field public final synthetic d:LZf/q;


# direct methods
.method public synthetic constructor <init>(LJ4/G2;LZf/v;LC3/o;LZf/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/f4;->a:LJ4/G2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/f4;->b:LZf/v;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/f4;->c:LC3/o;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/f4;->d:LZf/q;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/f4;->c:LC3/o;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/f4;->d:LZf/q;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/f4;->a:LJ4/G2;

    .line 6
    .line 7
    invoke-virtual {v2}, LJ4/G2;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object p0, p0, LJ4/f4;->b:LZf/v;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, v3}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    :try_start_0
    invoke-interface {v0, v1}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v3}, LZf/b;->l(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    invoke-virtual {p0, v0}, LZf/b;->m(Ljava/lang/Throwable;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method
