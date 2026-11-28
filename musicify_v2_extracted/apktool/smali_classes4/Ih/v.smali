.class public final LIh/v;
.super LIh/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/v$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;>",
        "LIh/b<",
        "TT;TU;>;"
    }
.end annotation


# instance fields
.field public final c:LRh/b;


# direct methods
.method public constructor <init>(LIh/d;LRh/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LIh/b;-><init>(Lzh/c;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LIh/v;->c:LRh/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, LIh/v;->c:LRh/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v1, LRh/f;->a:LRh/f$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    new-instance v1, LIh/v$a;

    .line 14
    .line 15
    invoke-direct {v1, p1}, LQh/c;-><init>(Lzh/f;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, v1, LQh/c;->b:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object p0, p0, LIh/b;->b:Lzh/c;

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lzh/c;->g(Lzh/f;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p0

    .line 27
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p0, p1}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
