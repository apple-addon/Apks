.class public final synthetic LJ4/l2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/o2;

.field public final synthetic b:LJ4/q2;

.field public final synthetic c:LJ4/c2;

.field public final synthetic d:Z

.field public final synthetic e:LT1/c$a;


# direct methods
.method public synthetic constructor <init>(LJ4/o2;LJ4/q2;LJ4/c2;ZLT1/c$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/l2;->a:LJ4/o2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/l2;->b:LJ4/q2;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/l2;->c:LJ4/c2;

    .line 9
    .line 10
    iput-boolean p4, p0, LJ4/l2;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, LJ4/l2;->e:LT1/c$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/l2;->b:LJ4/q2;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/l2;->c:LJ4/c2;

    .line 4
    .line 5
    iget-boolean v2, p0, LJ4/l2;->d:Z

    .line 6
    .line 7
    iget-object v3, p0, LJ4/l2;->e:LT1/c$a;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/l2;->a:LJ4/o2;

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p0, v0, v1, v2}, LJ4/o2;->f(LJ4/q2;LJ4/c2;Z)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v3, p0}, LT1/c$a;->a(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception p0

    .line 20
    invoke-virtual {v3, p0}, LT1/c$a;->c(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
