.class public final LMf/m;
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
    iput-object p1, p0, LMf/m;->i:LMf/p;

    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, LMf/l;-><init>(LMf/p;LVe/l;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, LRf/B;

    .line 10
    .line 11
    const-string p2, "OnRequestIntegrityTokenCallback"

    .line 12
    .line 13
    invoke-direct {p1, p2}, LRf/B;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LMf/m;->h:LRf/B;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final k(Landroid/os/Bundle;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LMf/l;->k(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    new-array v0, v0, [Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v1, p0, LMf/m;->h:LRf/B;

    .line 8
    .line 9
    const-string v2, "onRequestExpressIntegrityToken"

    .line 10
    .line 11
    invoke-virtual {v1, v2, v0}, LRf/B;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LMf/m;->i:LMf/p;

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
    const-string v0, "request.token.sid"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 33
    .line 34
    .line 35
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const-string v2, "UID: ["

    .line 44
    .line 45
    const-string v3, "]  PID: ["

    .line 46
    .line 47
    const-string v4, "] "

    .line 48
    .line 49
    invoke-static {v2, v0, v3, v1, v4}, LB3/b;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "IntegrityDialogWrapper"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    const-string v0, "token"

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_1

    .line 65
    .line 66
    new-instance v0, LMf/r;

    .line 67
    .line 68
    invoke-direct {v0, p1}, LMf/r;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, LVe/l;->d(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 76
    .line 77
    const-string p1, "Null token"

    .line 78
    .line 79
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p0
.end method
