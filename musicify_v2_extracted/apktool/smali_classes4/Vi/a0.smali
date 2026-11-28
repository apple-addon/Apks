.class public final LVi/a0;
.super LVi/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LVi/d<",
        "LFi/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LEi/l;

.field public final b:Z

.field public final c:LQi/i;

.field public final d:LNi/b;

.field public final e:Z


# direct methods
.method public constructor <init>(LEi/l;ZLQi/i;LNi/b;Z)V
    .locals 1

    .line 1
    const-string v0, "containerContext"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containerApplicabilityType"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LVi/a0;->a:LEi/l;

    .line 15
    .line 16
    iput-boolean p2, p0, LVi/a0;->b:Z

    .line 17
    .line 18
    iput-object p3, p0, LVi/a0;->c:LQi/i;

    .line 19
    .line 20
    iput-object p4, p0, LVi/a0;->d:LNi/b;

    .line 21
    .line 22
    iput-boolean p5, p0, LVi/a0;->e:Z

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final e()LNi/c;
    .locals 0

    .line 1
    iget-object p0, p0, LVi/a0;->c:LQi/i;

    .line 2
    .line 3
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 4
    .line 5
    iget-object p0, p0, LQi/c;->q:LNi/c;

    .line 6
    .line 7
    return-object p0
.end method

.method public final f(Luj/H;)Ldj/d;
    .locals 1

    .line 1
    sget-object p0, Luj/m0;->a:Lwj/i;

    .line 2
    .line 3
    invoke-virtual {p1}, Luj/z;->n0()Luj/Y;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Luj/Y;->d()LEi/h;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    instance-of p1, p0, LEi/e;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    check-cast p0, LEi/e;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p0, v0

    .line 20
    :goto_0
    if-eqz p0, :cond_1

    .line 21
    .line 22
    invoke-static {p0}, Lgj/h;->g(LEi/k;)Ldj/d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    return-object v0
.end method
