.class public final synthetic LC3/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LZf/v;

.field public final synthetic b:LJ4/A2;

.field public final synthetic c:LJ4/v4;


# direct methods
.method public synthetic constructor <init>(LZf/v;LJ4/A2;LJ4/v4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC3/b0;->a:LZf/v;

    .line 5
    .line 6
    iput-object p2, p0, LC3/b0;->b:LJ4/A2;

    .line 7
    .line 8
    iput-object p3, p0, LC3/b0;->c:LJ4/v4;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LC3/b0;->a:LZf/v;

    .line 2
    .line 3
    iget-object v1, p0, LC3/b0;->b:LJ4/A2;

    .line 4
    .line 5
    iget-object p0, p0, LC3/b0;->c:LJ4/v4;

    .line 6
    .line 7
    :try_start_0
    iget-object v2, v0, LZf/b;->a:Ljava/lang/Object;

    .line 8
    .line 9
    instance-of v2, v2, LZf/b$b;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v1}, LJ4/A2;->run()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p0}, LZf/b;->l(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    invoke-virtual {v0, p0}, LZf/b;->m(Ljava/lang/Throwable;)Z

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method
