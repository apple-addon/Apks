.class public final synthetic LJ4/E1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/E1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/E1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/E1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, LJ4/E1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/E1;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LL3/m;

    .line 9
    .line 10
    iget-object p0, p0, LJ4/E1;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LL3/g;

    .line 13
    .line 14
    iget-object v0, v0, LL3/m;->c:LL3/i$a;

    .line 15
    .line 16
    iget-object v0, v0, LL3/i$a;->a:LL3/i;

    .line 17
    .line 18
    iget-object v0, v0, LL3/i;->b:LM3/b;

    .line 19
    .line 20
    iget-object p0, p0, LL3/g;->m:Landroid/net/Uri;

    .line 21
    .line 22
    invoke-virtual {v0, p0}, LM3/b;->q(Landroid/net/Uri;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, LJ4/E1;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, LK3/q;

    .line 29
    .line 30
    iget-object p0, p0, LJ4/E1;->c:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, LI3/e;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    monitor-enter p0

    .line 38
    monitor-exit p0

    .line 39
    iget-object v0, v0, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 40
    .line 41
    sget v1, LC3/d0;->a:I

    .line 42
    .line 43
    iget-object v0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 44
    .line 45
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 46
    .line 47
    invoke-interface {v0, p0}, LJ3/a;->r(LI3/e;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_1
    iget-object v0, p0, LJ4/E1;->b:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, LZf/v;

    .line 54
    .line 55
    iget-object p0, p0, LJ4/E1;->c:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p0, LZf/q;

    .line 58
    .line 59
    iget-object v0, v0, LZf/b;->a:Ljava/lang/Object;

    .line 60
    .line 61
    instance-of v0, v0, LZf/b$b;

    .line 62
    .line 63
    if-eqz v0, :cond_0

    .line 64
    .line 65
    const/4 v0, 0x0

    .line 66
    invoke-interface {p0, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 67
    .line 68
    .line 69
    :cond_0
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
