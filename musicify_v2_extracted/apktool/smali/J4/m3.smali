.class public final synthetic LJ4/m3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/n3;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic c:LJ4/q2$e;

.field public final synthetic d:LC3/n;


# direct methods
.method public synthetic constructor <init>(LJ4/n3;Ljava/util/concurrent/atomic/AtomicReference;LJ4/q2$e;LC3/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/m3;->a:LJ4/n3;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/m3;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/m3;->c:LJ4/q2$e;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/m3;->d:LC3/n;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/m3;->a:LJ4/n3;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/n3;->k:LJ4/G2;

    .line 4
    .line 5
    iget-object v1, p0, LJ4/m3;->c:LJ4/q2$e;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LJ4/G2;->s(LJ4/q2$e;)LJ4/q2$c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LJ4/m3;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LJ4/m3;->d:LC3/n;

    .line 17
    .line 18
    invoke-virtual {p0}, LC3/n;->d()Z

    .line 19
    .line 20
    .line 21
    return-void
.end method
