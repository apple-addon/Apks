.class public final LRf/a;
.super LRf/C;
.source "MusicApp"


# instance fields
.field public final synthetic b:Landroid/os/IBinder;

.field public final synthetic c:LRf/c;


# direct methods
.method public constructor <init>(LRf/c;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    iput-object p2, p0, LRf/a;->b:Landroid/os/IBinder;

    .line 2
    .line 3
    iput-object p1, p0, LRf/a;->c:LRf/c;

    .line 4
    .line 5
    invoke-direct {p0}, LRf/C;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 5

    .line 1
    iget-object v0, p0, LRf/a;->c:LRf/c;

    .line 2
    .line 3
    iget-object v0, v0, LRf/c;->a:LRf/d;

    .line 4
    .line 5
    iget-object v1, v0, LRf/d;->i:LE5/c;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget v1, LRf/x;->f:I

    .line 11
    .line 12
    iget-object p0, p0, LRf/a;->b:Landroid/os/IBinder;

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string v1, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService"

    .line 19
    .line 20
    invoke-interface {p0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    instance-of v2, v1, LRf/y;

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    move-object p0, v1

    .line 29
    check-cast p0, LRf/y;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    new-instance v1, LRf/w;

    .line 33
    .line 34
    invoke-direct {v1, p0}, LRf/w;-><init>(Landroid/os/IBinder;)V

    .line 35
    .line 36
    .line 37
    move-object p0, v1

    .line 38
    :goto_0
    iput-object p0, v0, LRf/d;->n:LRf/y;

    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    new-array v1, p0, [Ljava/lang/Object;

    .line 42
    .line 43
    iget-object v2, v0, LRf/d;->b:LRf/B;

    .line 44
    .line 45
    const-string v3, "linkToDeath"

    .line 46
    .line 47
    invoke-virtual {v2, v3, v1}, LRf/B;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :try_start_0
    iget-object v1, v0, LRf/d;->n:LRf/y;

    .line 51
    .line 52
    invoke-interface {v1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget-object v3, v0, LRf/d;->k:LRf/D;

    .line 57
    .line 58
    invoke-interface {v1, v3, p0}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :catch_0
    move-exception v1

    .line 63
    new-array v3, p0, [Ljava/lang/Object;

    .line 64
    .line 65
    const-string v4, "linkToDeath failed"

    .line 66
    .line 67
    invoke-virtual {v2, v1, v4, v3}, LRf/B;->a(Landroid/os/RemoteException;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :goto_1
    iput-boolean p0, v0, LRf/d;->g:Z

    .line 71
    .line 72
    iget-object p0, v0, LRf/d;->d:Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Ljava/lang/Runnable;

    .line 89
    .line 90
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_2
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 95
    .line 96
    .line 97
    return-void
.end method
