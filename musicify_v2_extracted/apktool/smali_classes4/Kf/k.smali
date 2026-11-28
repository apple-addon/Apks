.class public final LKf/k;
.super LMe/e;
.source "MusicApp"


# instance fields
.field public final synthetic b:LVe/l;

.field public final synthetic c:LKf/q;

.field public final synthetic d:LKf/p;


# direct methods
.method public constructor <init>(LKf/p;LVe/l;LVe/l;LKf/q;)V
    .locals 0

    .line 1
    iput-object p3, p0, LKf/k;->b:LVe/l;

    .line 2
    .line 3
    iput-object p4, p0, LKf/k;->c:LKf/q;

    .line 4
    .line 5
    iput-object p1, p0, LKf/k;->d:LKf/p;

    .line 6
    .line 7
    invoke-direct {p0, p2}, LMe/e;-><init>(LVe/l;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    instance-of v0, p1, LMe/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance p1, LKf/c;

    .line 6
    .line 7
    const/4 v0, -0x5

    .line 8
    invoke-direct {p1, v0}, LKf/c;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1}, LMe/e;->a(Ljava/lang/Exception;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-super {p0, p1}, LMe/e;->a(Ljava/lang/Exception;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final b()V
    .locals 7

    .line 1
    iget-object v0, p0, LKf/k;->b:LVe/l;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, LKf/k;->d:LKf/p;

    .line 4
    .line 5
    iget-object v2, v1, LKf/p;->c:LMe/n;

    .line 6
    .line 7
    iget-object v2, v2, LMe/n;->m:LLf/b;

    .line 8
    .line 9
    iget-object v3, v1, LKf/p;->b:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    new-instance v4, Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v5, "playcore.version.code"

    .line 21
    .line 22
    const/4 v6, 0x4

    .line 23
    invoke-virtual {v4, v5, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    new-instance v5, LKf/n;

    .line 27
    .line 28
    iget-object p0, p0, LKf/k;->c:LKf/q;

    .line 29
    .line 30
    iget-object p0, p0, LKf/q;->a:Landroid/app/Activity;

    .line 31
    .line 32
    invoke-direct {v5, v1, v0, p0}, LKf/n;-><init>(LKf/p;LVe/l;Landroid/app/Activity;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v2, v3, v4, v5}, LLf/b;->E2(Ljava/lang/String;Landroid/os/Bundle;LKf/n;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catch_0
    move-exception p0

    .line 40
    sget-object v1, LKf/p;->d:LMe/d;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    new-array v2, v2, [Ljava/lang/Object;

    .line 44
    .line 45
    const-string v3, "requestAgeSignalsAccess failed."

    .line 46
    .line 47
    invoke-virtual {v1, p0, v3, v2}, LMe/d;->b(Landroid/util/AndroidException;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance p0, LKf/c;

    .line 51
    .line 52
    const/16 v1, -0x64

    .line 53
    .line 54
    invoke-direct {p0, v1}, LKf/c;-><init>(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p0}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method
