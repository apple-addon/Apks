.class public final LRe/e4;
.super LRe/v;
.source "MusicApp"


# instance fields
.field public final synthetic e:LRe/c4;


# direct methods
.method public constructor <init>(LRe/c4;LRe/w1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/e4;->e:LRe/c4;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LRe/v;-><init>(LRe/w1;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 4

    .line 1
    iget-object p0, p0, LRe/e4;->e:LRe/c4;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LRe/c4;->Q:Ljava/util/LinkedList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/LinkedList;->pollFirst()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    iput-wide v1, p0, LRe/c4;->k0:J

    .line 32
    .line 33
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v2, "Sending trigger URI notification to app"

    .line 38
    .line 39
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 40
    .line 41
    invoke-virtual {v1, v0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance v1, Landroid/content/Intent;

    .line 45
    .line 46
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v2, "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LRe/c4;->x:LRe/R0;

    .line 58
    .line 59
    iget-object v0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 60
    .line 61
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 62
    .line 63
    const/16 v3, 0x22

    .line 64
    .line 65
    if-ge v2, v3, :cond_0

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-static {}, Lee/l;->a()Landroid/app/BroadcastOptions;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-static {v2}, Lee/m;->a(Landroid/app/BroadcastOptions;)Landroid/app/BroadcastOptions;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v2}, Lee/n;->a(Landroid/app/BroadcastOptions;)Landroid/os/Bundle;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-static {v0, v1, v2}, Lee/o;->b(Landroid/content/Context;Landroid/content/Intent;Landroid/os/Bundle;)V

    .line 84
    .line 85
    .line 86
    :cond_1
    :goto_0
    invoke-virtual {p0}, LRe/c4;->J()V

    .line 87
    .line 88
    .line 89
    return-void
.end method
