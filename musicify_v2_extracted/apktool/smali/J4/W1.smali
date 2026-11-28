.class public final synthetic LJ4/W1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LJ4/W1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/W1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LJ4/W1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LJ4/W1;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, LJ4/W1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/W1;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LT1/c$a;

    .line 9
    .line 10
    iget-object v1, p0, LJ4/W1;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Loi/a;

    .line 13
    .line 14
    iget-object p0, p0, LJ4/W1;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    :try_start_0
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {v0, p0}, LT1/c$a;->a(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    invoke-virtual {v0, p0}, LT1/c$a;->c(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void

    .line 38
    :pswitch_0
    iget-object v0, p0, LJ4/W1;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, LJ4/b2;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, LJ4/W1;->c:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, LZf/q;

    .line 48
    .line 49
    invoke-static {v1}, LJ4/b2;->J(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, LJ4/u;

    .line 54
    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    iget-object p0, p0, LJ4/W1;->d:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, LJ4/q2$e;

    .line 60
    .line 61
    invoke-virtual {v0, p0, v1}, LJ4/b2;->E(LJ4/q2$e;LJ4/u;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    return-void

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
