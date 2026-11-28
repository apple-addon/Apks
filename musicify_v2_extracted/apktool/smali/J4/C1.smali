.class public final synthetic LJ4/C1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/R1;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic c:LJ4/q2$e;

.field public final synthetic d:LJ4/A1$a;

.field public final synthetic e:LC3/n;


# direct methods
.method public synthetic constructor <init>(LJ4/R1;Ljava/util/concurrent/atomic/AtomicReference;LJ4/q2$e;LJ4/A1$a;LC3/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/C1;->a:LJ4/R1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/C1;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/C1;->c:LJ4/q2$e;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/C1;->d:LJ4/A1$a;

    .line 11
    .line 12
    iput-object p5, p0, LJ4/C1;->e:LC3/n;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/C1;->a:LJ4/R1;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/R1;->x:LJ4/b2;

    .line 4
    .line 5
    iget-object v1, p0, LJ4/C1;->c:LJ4/q2$e;

    .line 6
    .line 7
    iget-object v2, p0, LJ4/C1;->d:LJ4/A1$a;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, LJ4/b2;->G(LJ4/q2$e;LJ4/A1$a;)LZf/q;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LJ4/C1;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LJ4/C1;->e:LC3/n;

    .line 19
    .line 20
    invoke-virtual {p0}, LC3/n;->d()Z

    .line 21
    .line 22
    .line 23
    return-void
.end method
