.class public final LMf/n;
.super LMf/l;
.source "MusicApp"


# instance fields
.field public final h:LRf/B;

.field public final synthetic i:LMf/p;


# direct methods
.method public constructor <init>(LMf/p;LVe/l;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMf/n;->i:LMf/p;

    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, LMf/l;-><init>(LMf/p;LVe/l;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, LRf/B;

    .line 10
    .line 11
    const-string p2, "OnWarmUpIntegrityTokenCallback"

    .line 12
    .line 13
    invoke-direct {p1, p2}, LRf/B;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LMf/n;->h:LRf/B;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final d3(Landroid/os/Bundle;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LMf/l;->d3(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    new-array v0, v0, [Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v1, p0, LMf/n;->h:LRf/B;

    .line 8
    .line 9
    const-string v2, "onWarmUpExpressIntegrityToken"

    .line 10
    .line 11
    invoke-virtual {v1, v2, v0}, LRf/B;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LMf/n;->i:LMf/p;

    .line 15
    .line 16
    iget-object v0, v0, LMf/p;->d:LKf/f;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LKf/f;->e(Landroid/os/Bundle;)LMf/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object p0, p0, LMf/l;->f:LVe/l;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    const-string v0, "warm.up.sid"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p0, p1}, LVe/l;->d(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
