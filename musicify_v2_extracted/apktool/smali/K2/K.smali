.class public final LK2/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/n4;
.implements Lh/b;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object v0, LK2/n0;->b:LK2/n0;

    .line 4
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v0

    iput-object v0, p0, LK2/K;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/K;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()LK2/k0;
    .locals 0

    .line 1
    iget-object p0, p0, LK2/K;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LQj/y0;

    .line 4
    .line 5
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LK2/k0;

    .line 10
    .line 11
    return-object p0
.end method

.method public b(LK2/k0;)V
    .locals 5

    .line 1
    const-string v0, "newState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object v0, p0, LK2/K;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LQj/y0;

    .line 9
    .line 10
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    move-object v2, v1

    .line 15
    check-cast v2, LK2/k0;

    .line 16
    .line 17
    instance-of v3, v2, LK2/a0;

    .line 18
    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    sget-object v3, LK2/n0;->b:LK2/n0;

    .line 24
    .line 25
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    :goto_0
    if-eqz v3, :cond_2

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    instance-of v3, v2, LK2/d;

    .line 33
    .line 34
    if-eqz v3, :cond_3

    .line 35
    .line 36
    iget v3, v2, LK2/k0;->a:I

    .line 37
    .line 38
    iget v4, p1, LK2/k0;->a:I

    .line 39
    .line 40
    if-le v4, v3, :cond_4

    .line 41
    .line 42
    :goto_1
    move-object v2, p1

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    instance-of v3, v2, LK2/W;

    .line 45
    .line 46
    if-eqz v3, :cond_5

    .line 47
    .line 48
    :cond_4
    :goto_2
    invoke-virtual {v0, v1, v2}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    return-void

    .line 55
    :cond_5
    new-instance p0, Lai/n;

    .line 56
    .line 57
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 58
    .line 59
    .line 60
    throw p0
.end method

.method public c(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lh/a;

    .line 2
    .line 3
    iget-object p0, p0, LK2/K;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p1, Lh/a;->b:Landroid/content/Intent;

    .line 11
    .line 12
    const-string v1, "ProxyBillingActivityV2"

    .line 13
    .line 14
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/C;->e(Ljava/lang/String;Landroid/content/Intent;)Lcom/android/billingclient/api/d;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget v2, v2, Lcom/android/billingclient/api/d;->a:I

    .line 19
    .line 20
    iget-object v3, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->c0:Landroid/os/ResultReceiver;

    .line 21
    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    invoke-virtual {v3, v2, v0}, Landroid/os/ResultReceiver;->send(ILandroid/os/Bundle;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    const/4 v0, -0x1

    .line 36
    iget p1, p1, Lh/a;->a:I

    .line 37
    .line 38
    if-ne p1, v0, :cond_2

    .line 39
    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    :cond_2
    const/4 p1, 0x5

    .line 43
    invoke-static {v1, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 44
    .line 45
    .line 46
    :cond_3
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LK2/K;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LRe/c4;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object p0, v1, LRe/c4;->x:LRe/R0;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 16
    .line 17
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 18
    .line 19
    .line 20
    const-string p1, "AppId not known when logging event"

    .line 21
    .line 22
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 23
    .line 24
    invoke-virtual {p0, p2, p1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :cond_1
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, LRe/Y0;

    .line 33
    .line 34
    invoke-direct {v1, p0, p1, p2, p3}, LRe/Y0;-><init>(LK2/K;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
