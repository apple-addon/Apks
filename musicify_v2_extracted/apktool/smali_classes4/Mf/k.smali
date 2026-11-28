.class public final LMf/k;
.super LMf/o;
.source "MusicApp"


# instance fields
.field public final synthetic c:LMf/v;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:LVe/l;

.field public final synthetic g:LMf/p;


# direct methods
.method public constructor <init>(LMf/p;LVe/l;LMf/v;JJLVe/l;)V
    .locals 0

    .line 1
    iput-object p3, p0, LMf/k;->c:LMf/v;

    .line 2
    .line 3
    iput-wide p4, p0, LMf/k;->d:J

    .line 4
    .line 5
    iput-wide p6, p0, LMf/k;->e:J

    .line 6
    .line 7
    iput-object p8, p0, LMf/k;->f:LVe/l;

    .line 8
    .line 9
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, LMf/k;->g:LMf/p;

    .line 13
    .line 14
    invoke-direct {p0, p1, p2}, LMf/o;-><init>(LMf/p;LVe/l;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 9

    .line 1
    iget-object v2, p0, LMf/k;->c:LMf/v;

    .line 2
    .line 3
    iget-object v7, p0, LMf/k;->f:LVe/l;

    .line 4
    .line 5
    iget-object v1, p0, LMf/k;->g:LMf/p;

    .line 6
    .line 7
    invoke-static {v1}, LMf/p;->c(LMf/p;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v8, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v0, LMf/a;

    .line 15
    .line 16
    const/4 v1, -0x2

    .line 17
    invoke-direct {v0, v1, v8}, LMf/a;-><init>(ILjava/lang/Exception;)V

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
    iget-object v0, v1, LMf/p;->c:LVe/l;

    .line 25
    .line 26
    iget-object v3, v0, LVe/l;->a:LVe/F;

    .line 27
    .line 28
    invoke-virtual {v3}, LVe/F;->o()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    iget-object v0, v0, LVe/l;->a:LVe/F;

    .line 35
    .line 36
    invoke-virtual {v0}, LVe/F;->k()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const v3, 0x4f8e360

    .line 47
    .line 48
    .line 49
    if-ge v0, v3, :cond_1

    .line 50
    .line 51
    new-instance v0, LMf/a;

    .line 52
    .line 53
    const/16 v1, -0xe

    .line 54
    .line 55
    invoke-direct {v0, v1, v8}, LMf/a;-><init>(ILjava/lang/Exception;)V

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
    iget-object v0, v1, LMf/p;->e:LRf/d;

    .line 63
    .line 64
    iget-object v0, v0, LRf/d;->n:LRf/y;

    .line 65
    .line 66
    iget-wide v3, p0, LMf/k;->d:J

    .line 67
    .line 68
    iget-wide v5, p0, LMf/k;->e:J

    .line 69
    .line 70
    invoke-static/range {v1 .. v6}, LMf/p;->a(LMf/p;LMf/v;JJ)Landroid/os/Bundle;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    new-instance v4, LMf/m;

    .line 75
    .line 76
    invoke-direct {v4, v1, v7}, LMf/m;-><init>(LMf/p;LVe/l;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v0, v3, v4}, LRf/y;->C1(Landroid/os/Bundle;LMf/m;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :catch_0
    move-exception v0

    .line 84
    iget-wide v3, p0, LMf/k;->d:J

    .line 85
    .line 86
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    iget-object v2, v2, LMf/v;->a:LRf/o;

    .line 91
    .line 92
    filled-new-array {v8, v2, p0}, [Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    const-string v2, "requestExpressIntegrityToken(%s, %s, %s)"

    .line 97
    .line 98
    iget-object v1, v1, LMf/p;->a:LRf/B;

    .line 99
    .line 100
    invoke-virtual {v1, v0, v2, p0}, LRf/B;->a(Landroid/os/RemoteException;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    new-instance p0, LMf/a;

    .line 104
    .line 105
    const/16 v1, -0x64

    .line 106
    .line 107
    invoke-direct {p0, v1, v0}, LMf/a;-><init>(ILjava/lang/Exception;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v7, p0}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method
