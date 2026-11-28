.class public final synthetic LK3/l;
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
    iput p2, p0, LK3/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK3/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LK3/l;->c:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, LK3/l;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LK3/l;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lpg/t;

    .line 9
    .line 10
    iget-object p0, p0, LK3/l;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LPg/b;

    .line 13
    .line 14
    iget-object v1, v0, Lpg/t;->b:LPg/b;

    .line 15
    .line 16
    sget-object v2, Lpg/t;->d:Lpg/s;

    .line 17
    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    monitor-enter v0

    .line 21
    :try_start_0
    iget-object v1, v0, Lpg/t;->a:LPg/a$a;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    iput-object v2, v0, Lpg/t;->a:LPg/a$a;

    .line 25
    .line 26
    iput-object p0, v0, Lpg/t;->b:LPg/b;

    .line 27
    .line 28
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    invoke-interface {v1, p0}, LPg/a$a;->d(LPg/b;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw p0

    .line 36
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string v0, "provide() can be called only once."

    .line 39
    .line 40
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :pswitch_0
    iget-object v0, p0, LK3/l;->b:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, LK3/q;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    sget v1, LC3/d0;->a:I

    .line 52
    .line 53
    iget-object v0, v0, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 54
    .line 55
    iget-object p0, p0, LK3/l;->c:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p0, LC4/f;

    .line 58
    .line 59
    iget-object v0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 60
    .line 61
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 62
    .line 63
    invoke-interface {v0, p0}, LJ3/a;->v(LC4/f;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
