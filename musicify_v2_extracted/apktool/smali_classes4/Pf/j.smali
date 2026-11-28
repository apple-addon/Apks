.class public final LPf/j;
.super LPf/h;
.source "MusicApp"


# instance fields
.field public final synthetic b:LOf/g;

.field public final synthetic c:LPf/p;


# direct methods
.method public constructor <init>(LPf/p;LVe/l;LOf/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LPf/j;->c:LPf/p;

    .line 2
    .line 3
    iput-object p3, p0, LPf/j;->b:LOf/g;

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
    .locals 7

    .line 1
    iget-object v0, p0, LPf/j;->c:LPf/p;

    .line 2
    .line 3
    iget-object v1, v0, LPf/p;->m:LPf/e;

    .line 4
    .line 5
    iget-object v2, v0, LPf/p;->d:Ljava/util/ArrayList;

    .line 6
    .line 7
    iget-object p0, p0, LPf/j;->b:LOf/g;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    iget-object v4, v0, LPf/p;->b:LPf/g;

    .line 11
    .line 12
    if-nez v1, :cond_3

    .line 13
    .line 14
    iget-boolean v1, v0, LPf/p;->g:Z

    .line 15
    .line 16
    if-nez v1, :cond_3

    .line 17
    .line 18
    const-string v1, "Initiate binding to the service."

    .line 19
    .line 20
    new-array v5, v3, [Ljava/lang/Object;

    .line 21
    .line 22
    invoke-virtual {v4, v1, v5}, LPf/g;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    new-instance p0, LPf/o;

    .line 29
    .line 30
    invoke-direct {p0, v0}, LPf/o;-><init>(LPf/p;)V

    .line 31
    .line 32
    .line 33
    iput-object p0, v0, LPf/p;->l:LPf/o;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    iput-boolean v1, v0, LPf/p;->g:Z

    .line 37
    .line 38
    iget-object v5, v0, LPf/p;->a:Landroid/content/Context;

    .line 39
    .line 40
    iget-object v6, v0, LPf/p;->h:Landroid/content/Intent;

    .line 41
    .line 42
    invoke-virtual {v5, v6, p0, v1}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-nez p0, :cond_2

    .line 47
    .line 48
    new-array p0, v3, [Ljava/lang/Object;

    .line 49
    .line 50
    const-string v1, "Failed to bind to the service."

    .line 51
    .line 52
    invoke-virtual {v4, v1, p0}, LPf/g;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-boolean v3, v0, LPf/p;->g:Z

    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, LPf/h;

    .line 72
    .line 73
    new-instance v3, LPf/q;

    .line 74
    .line 75
    invoke-direct {v3, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, v0, LPf/h;->a:LVe/l;

    .line 79
    .line 80
    if-eqz v0, :cond_0

    .line 81
    .line 82
    invoke-virtual {v0, v3}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 87
    .line 88
    .line 89
    :cond_2
    return-void

    .line 90
    :cond_3
    iget-boolean v0, v0, LPf/p;->g:Z

    .line 91
    .line 92
    if-eqz v0, :cond_4

    .line 93
    .line 94
    const-string v0, "Waiting to bind to the service."

    .line 95
    .line 96
    new-array v1, v3, [Ljava/lang/Object;

    .line 97
    .line 98
    invoke-virtual {v4, v0, v1}, LPf/g;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_4
    invoke-virtual {p0}, LPf/h;->run()V

    .line 106
    .line 107
    .line 108
    return-void
.end method
