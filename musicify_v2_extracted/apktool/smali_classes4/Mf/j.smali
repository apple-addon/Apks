.class public final LMf/j;
.super LMf/o;
.source "MusicApp"


# instance fields
.field public final synthetic c:J

.field public final synthetic d:LVe/l;

.field public final synthetic e:LMf/p;


# direct methods
.method public constructor <init>(LMf/p;LVe/l;JLVe/l;)V
    .locals 0

    .line 1
    iput-wide p3, p0, LMf/j;->c:J

    .line 2
    .line 3
    iput-object p5, p0, LMf/j;->d:LVe/l;

    .line 4
    .line 5
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, LMf/j;->e:LMf/p;

    .line 9
    .line 10
    invoke-direct {p0, p1, p2}, LMf/o;-><init>(LMf/p;LVe/l;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 7

    .line 1
    iget-object v0, p0, LMf/j;->d:LVe/l;

    .line 2
    .line 3
    iget-wide v1, p0, LMf/j;->c:J

    .line 4
    .line 5
    iget-object v3, p0, LMf/j;->e:LMf/p;

    .line 6
    .line 7
    invoke-static {v3}, LMf/p;->c(LMf/p;)Z

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    const/4 v5, 0x0

    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    new-instance v0, LMf/a;

    .line 15
    .line 16
    const/4 v1, -0x2

    .line 17
    invoke-direct {v0, v1, v5}, LMf/a;-><init>(ILjava/lang/Exception;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, LMf/o;->a(Ljava/lang/Exception;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v4, v3, LMf/p;->c:LVe/l;

    .line 25
    .line 26
    iget-object v6, v4, LVe/l;->a:LVe/F;

    .line 27
    .line 28
    invoke-virtual {v6}, LVe/F;->o()Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_1

    .line 33
    .line 34
    iget-object v4, v4, LVe/l;->a:LVe/F;

    .line 35
    .line 36
    invoke-virtual {v4}, LVe/F;->k()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    const v6, 0x4f8e360

    .line 47
    .line 48
    .line 49
    if-ge v4, v6, :cond_1

    .line 50
    .line 51
    new-instance v0, LMf/a;

    .line 52
    .line 53
    const/16 v1, -0xe

    .line 54
    .line 55
    invoke-direct {v0, v1, v5}, LMf/a;-><init>(ILjava/lang/Exception;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, LMf/o;->a(Ljava/lang/Exception;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    :try_start_0
    iget-object p0, v3, LMf/p;->e:LRf/d;

    .line 63
    .line 64
    iget-object p0, p0, LRf/d;->n:LRf/y;

    .line 65
    .line 66
    invoke-static {v3, v1, v2}, LMf/p;->b(LMf/p;J)Landroid/os/Bundle;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    new-instance v5, LMf/n;

    .line 71
    .line 72
    invoke-direct {v5, v3, v0}, LMf/n;-><init>(LMf/p;LVe/l;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p0, v4, v5}, LRf/y;->c2(Landroid/os/Bundle;LMf/n;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :catch_0
    move-exception p0

    .line 80
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const-string v2, "warmUpIntegrityToken(%s)"

    .line 89
    .line 90
    iget-object v3, v3, LMf/p;->a:LRf/B;

    .line 91
    .line 92
    invoke-virtual {v3, p0, v2, v1}, LRf/B;->a(Landroid/os/RemoteException;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    new-instance v1, LMf/a;

    .line 96
    .line 97
    const/16 v2, -0x64

    .line 98
    .line 99
    invoke-direct {v1, v2, p0}, LMf/a;-><init>(ILjava/lang/Exception;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v1}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method
