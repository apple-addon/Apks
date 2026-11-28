.class public final LDf/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lx2/q;
.implements LI/o1;
.implements LDh/e;
.implements Lh/b;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(FFLI/s;)V
    .locals 1

    .line 2
    sget-object v0, LI/m1;->a:[I

    if-eqz p3, :cond_0

    .line 3
    new-instance v0, LI/k1;

    invoke-direct {v0, p1, p2, p3}, LI/k1;-><init>(FFLI/s;)V

    goto :goto_0

    .line 4
    :cond_0
    new-instance v0, LI/l1;

    invoke-direct {v0, p1, p2}, LI/l1;-><init>(FF)V

    .line 5
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, LI/p1;

    invoke-direct {p1, v0}, LI/p1;-><init>(LI/t;)V

    iput-object p1, p0, LDf/d;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LDf/d;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 0

    .line 1
    iget-object p0, p0, LDf/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LI/p1;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p0, p0, LDf/d;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/B;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/B;->d:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public b(LI/s;LI/s;LI/s;)J
    .locals 0

    .line 1
    iget-object p0, p0, LDf/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LI/p1;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, LI/p1;->b(LI/s;LI/s;LI/s;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method public c(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lh/a;

    .line 2
    .line 3
    iget-object p0, p0, LDf/d;->a:Ljava/lang/Object;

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
    iget-object v3, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->g0:Landroid/os/ResultReceiver;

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

.method public d(LI/s;LI/s;LI/s;)LI/s;
    .locals 0

    .line 1
    iget-object p0, p0, LDf/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LI/p1;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, LI/p1;->d(LI/s;LI/s;LI/s;)LI/s;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 0

    .line 1
    invoke-virtual {p2}, Lx2/V;->a()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p0, p0, LDf/d;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/google/android/material/snackbar/BaseTransientBottomBar;

    .line 8
    .line 9
    iput p1, p0, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->n:I

    .line 10
    .line 11
    invoke-virtual {p2}, Lx2/V;->b()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->o:I

    .line 16
    .line 17
    invoke-virtual {p2}, Lx2/V;->c()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->p:I

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->j()V

    .line 24
    .line 25
    .line 26
    return-object p2
.end method

.method public h(JLI/s;LI/s;LI/s;)LI/s;
    .locals 6

    .line 1
    iget-object p0, p0, LDf/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    check-cast v0, LI/p1;

    .line 5
    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move-object v5, p5

    .line 10
    invoke-virtual/range {v0 .. v5}, LI/p1;->h(JLI/s;LI/s;LI/s;)LI/s;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public i(JLI/s;LI/s;LI/s;)LI/s;
    .locals 6

    .line 1
    iget-object p0, p0, LDf/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    check-cast v0, LI/p1;

    .line 5
    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move-object v5, p5

    .line 10
    invoke-virtual/range {v0 .. v5}, LI/p1;->i(JLI/s;LI/s;LI/s;)LI/s;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
