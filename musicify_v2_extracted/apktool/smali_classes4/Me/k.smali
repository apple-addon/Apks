.class public final LMe/k;
.super LMe/e;
.source "MusicApp"


# instance fields
.field public final synthetic b:Landroid/os/IBinder;

.field public final synthetic c:LMe/m;


# direct methods
.method public constructor <init>(LMe/m;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    iput-object p2, p0, LMe/k;->b:Landroid/os/IBinder;

    .line 2
    .line 3
    iput-object p1, p0, LMe/k;->c:LMe/m;

    .line 4
    .line 5
    invoke-direct {p0}, LMe/e;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 5

    .line 1
    sget v0, LLf/b$a;->f:I

    .line 2
    .line 3
    iget-object v0, p0, LMe/k;->b:Landroid/os/IBinder;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string v1, "com.google.android.play.agesignals.protocol.IAgeSignalsService"

    .line 10
    .line 11
    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    instance-of v2, v1, LLf/b;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    move-object v0, v1

    .line 20
    check-cast v0, LLf/b;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    new-instance v1, LLf/b$a$a;

    .line 24
    .line 25
    invoke-direct {v1, v0}, LMe/a;-><init>(Landroid/os/IBinder;)V

    .line 26
    .line 27
    .line 28
    move-object v0, v1

    .line 29
    :goto_0
    iget-object p0, p0, LMe/k;->c:LMe/m;

    .line 30
    .line 31
    iget-object p0, p0, LMe/m;->a:LMe/n;

    .line 32
    .line 33
    iput-object v0, p0, LMe/n;->m:LLf/b;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    new-array v1, v0, [Ljava/lang/Object;

    .line 37
    .line 38
    iget-object v2, p0, LMe/n;->b:LMe/d;

    .line 39
    .line 40
    const-string v3, "linkToDeath"

    .line 41
    .line 42
    invoke-virtual {v2, v3, v1}, LMe/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :try_start_0
    iget-object v1, p0, LMe/n;->m:LLf/b;

    .line 46
    .line 47
    invoke-interface {v1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object v3, p0, LMe/n;->j:LMe/f;

    .line 52
    .line 53
    invoke-interface {v1, v3, v0}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catch_0
    move-exception v1

    .line 58
    new-array v3, v0, [Ljava/lang/Object;

    .line 59
    .line 60
    const-string v4, "linkToDeath failed"

    .line 61
    .line 62
    invoke-virtual {v2, v1, v4, v3}, LMe/d;->b(Landroid/util/AndroidException;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :goto_1
    iput-boolean v0, p0, LMe/n;->g:Z

    .line 66
    .line 67
    iget-object p0, p0, LMe/n;->d:Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_2

    .line 78
    .line 79
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Ljava/lang/Runnable;

    .line 84
    .line 85
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_2
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 90
    .line 91
    .line 92
    return-void
.end method
