.class public final synthetic LJ4/A2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(LJ4/G2;LJ4/q2$e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    iput p2, p0, LJ4/A2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/A2;->b:Ljava/lang/Object;

    iput-object p3, p0, LJ4/A2;->c:Ljava/lang/Runnable;

    return-void
.end method

.method public synthetic constructor <init>(LO3/e;LO3/t;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LJ4/A2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/A2;->b:Ljava/lang/Object;

    iput-object p2, p0, LJ4/A2;->c:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, LJ4/A2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/A2;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LO3/e;

    .line 9
    .line 10
    iget-object v1, v0, LO3/e;->c:LO3/p;

    .line 11
    .line 12
    invoke-interface {v1}, LO3/p;->d()V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, LO3/e;->b:LO3/g;

    .line 16
    .line 17
    iget-object p0, p0, LJ4/A2;->c:Ljava/lang/Runnable;

    .line 18
    .line 19
    check-cast p0, LO3/t;

    .line 20
    .line 21
    iget-object v1, v0, LO3/g;->a:Ljava/lang/Object;

    .line 22
    .line 23
    monitor-enter v1

    .line 24
    :try_start_0
    invoke-virtual {v0}, LO3/g;->b()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, LO3/t;->run()V

    .line 28
    .line 29
    .line 30
    monitor-exit v1

    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    throw p0

    .line 35
    :pswitch_0
    iget-object v0, p0, LJ4/A2;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, LJ4/G2;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, LJ4/A2;->c:Ljava/lang/Runnable;

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
