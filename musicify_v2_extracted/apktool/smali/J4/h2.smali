.class public final synthetic LJ4/h2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, LJ4/h2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/h2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LJ4/h2;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LJ4/h2;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, LJ4/h2;->e:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, LJ4/h2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/h2;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LN4/i$b;

    .line 9
    .line 10
    iget-object v1, p0, LJ4/h2;->e:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    iget-object v2, p0, LJ4/h2;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, LN4/a$a;

    .line 17
    .line 18
    iget-object p0, p0, LJ4/h2;->d:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, LN4/g;

    .line 21
    .line 22
    invoke-virtual {v2, v0, p0, v1}, LN4/a$a;->a(LN4/i$b;LN4/g;Ljava/util/ArrayList;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, LJ4/h2;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, LJ4/D;

    .line 29
    .line 30
    iget-object v1, p0, LJ4/h2;->d:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, LJ4/o2$b;

    .line 33
    .line 34
    iget-object v2, p0, LJ4/h2;->e:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v2, LJ4/q2;

    .line 37
    .line 38
    iget-object p0, p0, LJ4/h2;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LJ4/o2;

    .line 41
    .line 42
    :try_start_0
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 43
    .line 44
    const-wide/16 v4, 0x0

    .line 45
    .line 46
    invoke-virtual {v0, v4, v5, v3}, LZf/b;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, LJ4/B;

    .line 51
    .line 52
    invoke-virtual {p0, v2}, LJ4/o2;->e(LJ4/q2;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_0

    .line 57
    .line 58
    iget-object v3, v1, LJ4/o2$b;->b:LJ4/q2;

    .line 59
    .line 60
    iget-object v4, v1, LJ4/o2$b;->a:LJ4/k3;

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    invoke-virtual {v4, v3, v5}, LJ4/k3;->g(LJ4/q2;Z)LZf/a$a;

    .line 64
    .line 65
    .line 66
    :cond_0
    invoke-virtual {v0, v1}, LJ4/B;->Y(Lz3/F$c;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catch_0
    iget-object p0, p0, LJ4/o2;->a:LJ4/k3;

    .line 71
    .line 72
    invoke-virtual {p0, v2}, LJ4/k3;->h(LJ4/q2;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    return-void

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
