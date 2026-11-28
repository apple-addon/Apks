.class public final LKf/j;
.super LMe/e;
.source "MusicApp"


# instance fields
.field public final synthetic b:LVe/l;

.field public final synthetic c:LKf/f;

.field public final synthetic d:LKf/p;


# direct methods
.method public constructor <init>(LKf/p;LVe/l;LVe/l;LKf/f;)V
    .locals 0

    .line 1
    iput-object p3, p0, LKf/j;->b:LVe/l;

    .line 2
    .line 3
    iput-object p4, p0, LKf/j;->c:LKf/f;

    .line 4
    .line 5
    iput-object p1, p0, LKf/j;->d:LKf/p;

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
    iget-object v0, p0, LKf/j;->b:LVe/l;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, LKf/j;->d:LKf/p;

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
    new-instance v5, LKf/o;

    .line 27
    .line 28
    invoke-direct {v5, v1, v0}, LKf/o;-><init>(LKf/p;LVe/l;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v2, v3, v4, v5}, LLf/b;->r2(Ljava/lang/String;Landroid/os/Bundle;LKf/o;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catch_0
    move-exception v1

    .line 36
    sget-object v2, LKf/p;->d:LMe/d;

    .line 37
    .line 38
    iget-object p0, p0, LKf/j;->c:LKf/f;

    .line 39
    .line 40
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string v3, "checkAgeSignals(%s)"

    .line 45
    .line 46
    invoke-virtual {v2, v1, v3, p0}, LMe/d;->b(Landroid/util/AndroidException;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    new-instance p0, LKf/c;

    .line 50
    .line 51
    const/16 v1, -0x64

    .line 52
    .line 53
    invoke-direct {p0, v1}, LKf/c;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p0}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method
