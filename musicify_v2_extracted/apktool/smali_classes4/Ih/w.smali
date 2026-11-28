.class public final LIh/w;
.super Lzh/m;
.source "MusicApp"

# interfaces
.implements LGh/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/w$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;>",
        "Lzh/m<",
        "TU;>;",
        "LGh/a<",
        "TU;>;"
    }
.end annotation


# instance fields
.field public final a:LIh/d;

.field public final b:LRh/b;


# direct methods
.method public constructor <init>(LIh/d;)V
    .locals 1

    .line 1
    sget-object v0, LRh/b;->INSTANCE:LRh/b;

    .line 2
    .line 3
    invoke-direct {p0}, Lzh/m;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LIh/w;->a:LIh/d;

    .line 7
    .line 8
    iput-object v0, p0, LIh/w;->b:LRh/b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final c()LIh/v;
    .locals 2

    .line 1
    new-instance v0, LIh/v;

    .line 2
    .line 3
    iget-object v1, p0, LIh/w;->a:LIh/d;

    .line 4
    .line 5
    iget-object p0, p0, LIh/w;->b:LRh/b;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, LIh/v;-><init>(LIh/d;LRh/b;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final k(Lzh/o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TU;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LIh/w;->b:LRh/b;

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
    new-instance v1, LIh/w$a;

    .line 14
    .line 15
    invoke-direct {v1, p1, v0}, LIh/w$a;-><init>(Lzh/o;Ljava/util/Collection;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LIh/w;->a:LIh/d;

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Lzh/c;->g(Lzh/f;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, LEh/c;->INSTANCE:LEh/c;

    .line 29
    .line 30
    invoke-interface {p1, v0}, Lzh/o;->a(LAh/b;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1, p0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
