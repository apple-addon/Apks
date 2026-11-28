.class public final synthetic LJ4/Y1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/b2;

.field public final synthetic b:LZf/q;

.field public final synthetic c:LJ4/q2$e;


# direct methods
.method public synthetic constructor <init>(LJ4/b2;LZf/q;LJ4/q2$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/Y1;->a:LJ4/b2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/Y1;->b:LZf/q;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/Y1;->c:LJ4/q2$e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/Y1;->a:LJ4/b2;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/Y1;->b:LZf/q;

    .line 7
    .line 8
    invoke-static {v1}, LJ4/b2;->J(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LJ4/u;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, LJ4/Y1;->c:LJ4/q2$e;

    .line 17
    .line 18
    invoke-virtual {v0, p0, v1}, LJ4/b2;->E(LJ4/q2$e;LJ4/u;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
