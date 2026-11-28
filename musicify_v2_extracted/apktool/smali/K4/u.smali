.class public final LK4/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LK4/g$j;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:Ld/b;

.field public final synthetic e:LK4/g$i;


# direct methods
.method public constructor <init>(LK4/g$i;LK4/g$j;Ljava/lang/String;Landroid/os/Bundle;Ld/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK4/u;->e:LK4/g$i;

    .line 5
    .line 6
    iput-object p2, p0, LK4/u;->a:LK4/g$j;

    .line 7
    .line 8
    iput-object p3, p0, LK4/u;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LK4/u;->c:Landroid/os/Bundle;

    .line 11
    .line 12
    iput-object p5, p0, LK4/u;->d:Ld/b;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LK4/u;->a:LK4/g$j;

    .line 2
    .line 3
    iget-object v0, v0, LK4/g$j;->a:Landroid/os/Messenger;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LK4/u;->e:LK4/g$i;

    .line 10
    .line 11
    iget-object v2, v1, LK4/g$i;->a:LK4/g;

    .line 12
    .line 13
    iget-object v2, v2, LK4/g;->e:LF/a;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LK4/g$c;

    .line 20
    .line 21
    iget-object v2, p0, LK4/u;->b:Ljava/lang/String;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const-string p0, "search for callback that isn\'t registered query="

    .line 26
    .line 27
    invoke-static {p0, v2}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object v1, v1, LK4/g$i;->a:LK4/g;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    new-instance v3, LK4/i;

    .line 37
    .line 38
    iget-object v4, p0, LK4/u;->d:Ld/b;

    .line 39
    .line 40
    invoke-direct {v3, v2, v4}, LK4/i;-><init>(Ljava/lang/Object;Ld/b;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, v1, LK4/g;->f:LK4/g$c;

    .line 44
    .line 45
    iget-object p0, p0, LK4/u;->c:Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-virtual {v1, v2, p0, v3}, LK4/g;->g(Ljava/lang/String;Landroid/os/Bundle;LK4/i;)V

    .line 48
    .line 49
    .line 50
    const/4 p0, 0x0

    .line 51
    iput-object p0, v1, LK4/g;->f:LK4/g$c;

    .line 52
    .line 53
    invoke-virtual {v3}, LK4/g$g;->b()Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_1

    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string v0, "onSearch must call detach() or sendResult() before returning for query="

    .line 63
    .line 64
    invoke-static {v0, v2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0
.end method
