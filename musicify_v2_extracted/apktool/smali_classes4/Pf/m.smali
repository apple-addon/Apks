.class public final LPf/m;
.super LPf/h;
.source "MusicApp"


# instance fields
.field public final synthetic b:Landroid/os/IBinder;

.field public final synthetic c:LPf/o;


# direct methods
.method public constructor <init>(LPf/o;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    iput-object p1, p0, LPf/m;->c:LPf/o;

    .line 2
    .line 3
    iput-object p2, p0, LPf/m;->b:Landroid/os/IBinder;

    .line 4
    .line 5
    invoke-direct {p0}, LPf/h;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, LPf/m;->c:LPf/o;

    .line 2
    .line 3
    sget v1, LPf/d;->f:I

    .line 4
    .line 5
    iget-object p0, p0, LPf/m;->b:Landroid/os/IBinder;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-string v1, "com.google.android.play.core.inappreview.protocol.IInAppReviewService"

    .line 12
    .line 13
    invoke-interface {p0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    instance-of v2, v1, LPf/e;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    move-object p0, v1

    .line 22
    check-cast p0, LPf/e;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance v1, LPf/c;

    .line 26
    .line 27
    invoke-direct {v1, p0}, LPf/c;-><init>(Landroid/os/IBinder;)V

    .line 28
    .line 29
    .line 30
    move-object p0, v1

    .line 31
    :goto_0
    check-cast p0, LPf/e;

    .line 32
    .line 33
    iget-object v0, v0, LPf/o;->a:LPf/p;

    .line 34
    .line 35
    iput-object p0, v0, LPf/p;->m:LPf/e;

    .line 36
    .line 37
    iget-object p0, v0, LPf/p;->b:LPf/g;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    new-array v2, v1, [Ljava/lang/Object;

    .line 41
    .line 42
    const-string v3, "linkToDeath"

    .line 43
    .line 44
    invoke-virtual {p0, v3, v2}, LPf/g;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :try_start_0
    iget-object p0, v0, LPf/p;->m:LPf/e;

    .line 48
    .line 49
    invoke-interface {p0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    iget-object v2, v0, LPf/p;->j:LPf/i;

    .line 54
    .line 55
    invoke-interface {p0, v2, v1}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :catch_0
    new-array p0, v1, [Ljava/lang/Object;

    .line 60
    .line 61
    iget-object v2, v0, LPf/p;->b:LPf/g;

    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    const/4 v3, 0x6

    .line 67
    const-string v4, "PlayCore"

    .line 68
    .line 69
    invoke-static {v4, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_2

    .line 74
    .line 75
    iget-object v2, v2, LPf/g;->a:Ljava/lang/String;

    .line 76
    .line 77
    const-string v3, "linkToDeath failed"

    .line 78
    .line 79
    invoke-static {v2, v3, p0}, LPf/g;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    :cond_2
    :goto_1
    iput-boolean v1, v0, LPf/p;->g:Z

    .line 83
    .line 84
    iget-object p0, v0, LPf/p;->d:Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_3

    .line 95
    .line 96
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Ljava/lang/Runnable;

    .line 101
    .line 102
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_3
    iget-object p0, v0, LPf/p;->d:Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 109
    .line 110
    .line 111
    return-void
.end method
