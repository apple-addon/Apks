.class public final synthetic LJ4/m2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/o2;

.field public final synthetic b:I

.field public final synthetic c:LJ4/q2;

.field public final synthetic d:LJ4/c2;


# direct methods
.method public synthetic constructor <init>(LJ4/o2;ILJ4/q2;LJ4/c2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/m2;->a:LJ4/o2;

    .line 5
    .line 6
    iput p2, p0, LJ4/m2;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LJ4/m2;->c:LJ4/q2;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/m2;->d:LJ4/c2;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/m2;->c:LJ4/q2;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/m2;->d:LJ4/c2;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/m2;->a:LJ4/o2;

    .line 6
    .line 7
    iget v3, v2, LJ4/o2;->k:I

    .line 8
    .line 9
    iget p0, p0, LJ4/m2;->b:I

    .line 10
    .line 11
    if-ne p0, v3, :cond_1

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    invoke-virtual {v2, p0}, LJ4/o2;->d(Z)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    :try_start_0
    invoke-virtual {v2, v0, v1, p0}, LJ4/o2;->f(LJ4/q2;LJ4/c2;Z)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catch_0
    move-exception p0

    .line 23
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v1, 0x1f

    .line 26
    .line 27
    if-lt v0, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p0}, LJ4/d2;->a(Ljava/lang/IllegalStateException;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    iget-object p0, v2, LJ4/o2;->a:LJ4/k3;

    .line 36
    .line 37
    iget-object v0, p0, LJ4/k3;->c:Landroid/os/Handler;

    .line 38
    .line 39
    new-instance v1, LGf/A;

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    invoke-direct {v1, p0, v2}, LGf/A;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    throw p0

    .line 50
    :cond_1
    :goto_0
    return-void
.end method
