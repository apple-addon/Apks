.class public final LKc/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LKc/b;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LKc/c;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LKc/b;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKc/b;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LKc/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LKc/b;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, LRe/R0;

    .line 9
    .line 10
    iget-object v0, p0, LRe/R0;->x:LRe/o4;

    .line 11
    .line 12
    invoke-static {v0}, LRe/R0;->g(LRe/u1;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, LRe/o4;->q0()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    const-wide/16 v2, 0x1

    .line 23
    .line 24
    cmp-long v0, v0, v2

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 29
    .line 30
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, LRe/O;->g()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LRe/I1;->x:LRe/W1;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, LRe/v;->a()V

    .line 41
    .line 42
    .line 43
    :cond_0
    new-instance v0, Ljava/lang/Thread;

    .line 44
    .line 45
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, LRe/p4;

    .line 49
    .line 50
    invoke-direct {v1}, LRe/p4;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p0, v1, LRe/p4;->b:Ljava/lang/Object;

    .line 54
    .line 55
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 63
    .line 64
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 65
    .line 66
    .line 67
    const-string v0, "registerTrigger called but app not eligible"

    .line 68
    .line 69
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 70
    .line 71
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :goto_0
    return-void

    .line 75
    :pswitch_0
    iget-object p0, p0, LKc/b;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p0, LKc/c;

    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    :goto_1
    :try_start_0
    iget-object v0, p0, LKc/c;->c:Ljava/lang/ref/ReferenceQueue;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/ref/ReferenceQueue;->remove()Ljava/lang/ref/Reference;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, LKc/c$a;

    .line 89
    .line 90
    invoke-virtual {p0, v0}, LKc/c;->b(LKc/c$a;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    nop

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
