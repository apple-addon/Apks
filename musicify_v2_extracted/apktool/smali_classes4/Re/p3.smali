.class public final LRe/p3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/n3;Lje/b;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRe/p3;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/p3;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/p3;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/concurrent/Future;Ljava/lang/Runnable;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LRe/p3;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRe/p3;->b:Ljava/lang/Object;

    iput-object p2, p0, LRe/p3;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/p3;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LRe/p3;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LRe/p3;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Ljava/util/concurrent/Future;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/concurrent/Future;->isDone()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    invoke-interface {v1, p0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 26
    .line 27
    .line 28
    sget p0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 29
    .line 30
    const/4 p0, 0x5

    .line 31
    const-string v1, "BillingClient"

    .line 32
    .line 33
    invoke-static {v1, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 34
    .line 35
    .line 36
    check-cast v0, Ljava/lang/Runnable;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void

    .line 44
    :pswitch_0
    check-cast v0, LRe/n3;

    .line 45
    .line 46
    iget-object p0, v0, LRe/n3;->c:LRe/K2;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    iput-object v2, p0, LRe/K2;->d:LRe/U;

    .line 50
    .line 51
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 52
    .line 53
    iget-object p0, p0, LRe/R0;->g:LRe/j;

    .line 54
    .line 55
    sget-object v3, LRe/I;->o1:LRe/S;

    .line 56
    .line 57
    invoke-virtual {p0, v2, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_1

    .line 62
    .line 63
    check-cast v1, Lje/b;

    .line 64
    .line 65
    iget p0, v1, Lje/b;->b:I

    .line 66
    .line 67
    const/16 v1, 0x1e61

    .line 68
    .line 69
    if-ne p0, v1, :cond_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    iget-object p0, v0, LRe/n3;->c:LRe/K2;

    .line 73
    .line 74
    invoke-virtual {p0}, LRe/K2;->z()V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
