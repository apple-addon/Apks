.class public abstract LO0/i$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lo1/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO0/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation


# instance fields
.field public H:Z

.field public a:LO0/i$c;

.field public b:LUj/d;

.field public c:I

.field public d:I

.field public e:LO0/i$c;

.field public f:LO0/i$c;

.field public g:Lo1/m0;

.field public h:Lo1/d0;

.field public j:Z

.field public k:Z

.field public l:Z

.field public x:Z

.field public y:Li1/f$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p0, p0, LO0/i$c;->a:LO0/i$c;

    .line 5
    .line 6
    const/4 v0, -0x1

    .line 7
    iput v0, p0, LO0/i$c;->d:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final f2()LNj/G;
    .locals 3

    .line 1
    iget-object v0, p0, LO0/i$c;->b:LUj/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lo1/q0;->getCoroutineContext()Lei/e;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Lo1/q0;->getCoroutineContext()Lei/e;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget-object v2, LNj/r0$a;->a:LNj/r0$a;

    .line 22
    .line 23
    invoke-interface {v1, v2}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, LNj/r0;

    .line 28
    .line 29
    new-instance v2, LNj/t0;

    .line 30
    .line 31
    invoke-direct {v2, v1}, LNj/t0;-><init>(LNj/r0;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, LO0/i$c;->b:LUj/d;

    .line 43
    .line 44
    :cond_0
    return-object v0
.end method

.method public final g()LO0/i$c;
    .locals 0

    .line 1
    iget-object p0, p0, LO0/i$c;->a:LO0/i$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public g2()Z
    .locals 0

    .line 1
    instance-of p0, p0, LK/y;

    .line 2
    .line 3
    xor-int/lit8 p0, p0, 0x1

    .line 4
    .line 5
    return p0
.end method

.method public h2()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "node attached multiple times"

    .line 6
    .line 7
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, LO0/i$c;->h:Lo1/d0;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const-string v0, "attach invoked on a node without a coordinator"

    .line 16
    .line 17
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, LO0/i$c;->H:Z

    .line 22
    .line 23
    iput-boolean v0, p0, LO0/i$c;->l:Z

    .line 24
    .line 25
    return-void
.end method

.method public i2()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "Cannot detach a node that is not attached"

    .line 6
    .line 7
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-boolean v0, p0, LO0/i$c;->l:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const-string v0, "Must run runAttachLifecycle() before markAsDetached()"

    .line 15
    .line 16
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-boolean v0, p0, LO0/i$c;->x:Z

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    const-string v0, "Must run runDetachLifecycle() before markAsDetached()"

    .line 24
    .line 25
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_2
    const/4 v0, 0x0

    .line 29
    iput-boolean v0, p0, LO0/i$c;->H:Z

    .line 30
    .line 31
    iget-object v0, p0, LO0/i$c;->b:LUj/d;

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    new-instance v1, LO0/j;

    .line 36
    .line 37
    const-string v2, "The Modifier.Node was detached"

    .line 38
    .line 39
    const/4 v3, 0x2

    .line 40
    invoke-direct {v1, v2, v3}, LH0/m;-><init>(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    iput-object v0, p0, LO0/i$c;->b:LUj/d;

    .line 48
    .line 49
    :cond_3
    return-void
.end method

.method public j2()V
    .locals 0

    .line 1
    return-void
.end method

.method public k2()V
    .locals 0

    .line 1
    return-void
.end method

.method public l2()V
    .locals 0

    .line 1
    return-void
.end method

.method public m2()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "reset() called on an unattached node"

    .line 6
    .line 7
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, LO0/i$c;->l2()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public n2()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "Must run markAsAttached() prior to runAttachLifecycle"

    .line 6
    .line 7
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-boolean v0, p0, LO0/i$c;->l:Z

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const-string v0, "Must run runAttachLifecycle() only once after markAsAttached()"

    .line 15
    .line 16
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, LO0/i$c;->l:Z

    .line 21
    .line 22
    invoke-virtual {p0}, LO0/i$c;->j2()V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, LO0/i$c;->x:Z

    .line 27
    .line 28
    return-void
.end method

.method public o2()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "node detached multiple times"

    .line 6
    .line 7
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, LO0/i$c;->h:Lo1/d0;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const-string v0, "detach invoked on a node without a coordinator"

    .line 16
    .line 17
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iget-boolean v0, p0, LO0/i$c;->x:Z

    .line 21
    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    const-string v0, "Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()"

    .line 25
    .line 26
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    const/4 v0, 0x0

    .line 30
    iput-boolean v0, p0, LO0/i$c;->x:Z

    .line 31
    .line 32
    iget-object v0, p0, LO0/i$c;->y:Li1/f$a;

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0}, Li1/f$a;->invoke()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :cond_3
    invoke-virtual {p0}, LO0/i$c;->k2()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public p2(LO0/i$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/i$c;->a:LO0/i$c;

    .line 2
    .line 3
    return-void
.end method

.method public q2(Lo1/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/i$c;->h:Lo1/d0;

    .line 2
    .line 3
    return-void
.end method
