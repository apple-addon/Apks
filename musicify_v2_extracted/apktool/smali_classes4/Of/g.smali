.class public final LOf/g;
.super LPf/h;
.source "MusicApp"


# instance fields
.field public final synthetic b:LVe/l;

.field public final synthetic c:LOf/i;


# direct methods
.method public constructor <init>(LOf/i;LVe/l;LVe/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LOf/g;->c:LOf/i;

    .line 2
    .line 3
    iput-object p3, p0, LOf/g;->b:LVe/l;

    .line 4
    .line 5
    invoke-direct {p0, p2}, LPf/h;-><init>(LVe/l;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, LOf/g;->b:LVe/l;

    .line 2
    .line 3
    iget-object p0, p0, LOf/g;->c:LOf/i;

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p0, LOf/i;->a:LPf/p;

    .line 6
    .line 7
    iget-object v1, v1, LPf/p;->m:LPf/e;

    .line 8
    .line 9
    iget-object v2, p0, LOf/i;->b:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {}, LOf/j;->a()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    new-instance v4, LOf/h;

    .line 16
    .line 17
    invoke-direct {v4, p0, v0}, LOf/h;-><init>(LOf/i;LVe/l;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v1, v2, v3, v4}, LPf/e;->c3(Ljava/lang/String;Landroid/os/Bundle;LOf/h;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception v1

    .line 25
    sget-object v2, LOf/i;->c:LPf/g;

    .line 26
    .line 27
    iget-object p0, p0, LOf/i;->b:Ljava/lang/String;

    .line 28
    .line 29
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    const/4 v3, 0x6

    .line 37
    const-string v4, "PlayCore"

    .line 38
    .line 39
    invoke-static {v4, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    iget-object v2, v2, LPf/g;->a:Ljava/lang/String;

    .line 46
    .line 47
    const-string v3, "error requesting in-app review for %s"

    .line 48
    .line 49
    invoke-static {v2, v3, p0}, LPf/g;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 53
    .line 54
    invoke-direct {p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p0}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method
