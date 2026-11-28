.class public final LSb/r5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:LSb/i5;


# direct methods
.method public constructor <init>(LSb/i5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/r5;->a:LSb/i5;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 3

    .line 1
    iget-object p0, p0, LSb/r5;->a:LSb/i5;

    .line 2
    .line 3
    iget-object v0, p0, LSb/i5;->e:Lz0/C0;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LSb/i5;->f:LSb/l5;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iput-object v1, p0, LSb/i5;->f:LSb/l5;

    .line 17
    .line 18
    iget-object v0, p0, LSb/i5;->m:Landroid/os/Handler;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iput-object v1, p0, LSb/i5;->m:Landroid/os/Handler;

    .line 26
    .line 27
    iget-object v0, p0, LSb/i5;->k:LNj/J0;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    iput-object v1, p0, LSb/i5;->k:LNj/J0;

    .line 35
    .line 36
    iget-object v0, p0, LSb/i5;->l:LNj/J0;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 41
    .line 42
    .line 43
    :cond_3
    iput-object v1, p0, LSb/i5;->l:LNj/J0;

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    :try_start_0
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v2, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_4

    .line 55
    .line 56
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v2, p0}, Llh/b;->l(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v1

    .line 65
    goto :goto_1

    .line 66
    :catch_0
    :cond_4
    :goto_0
    iput-boolean v0, p0, LSb/i5;->g:Z

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :goto_1
    iput-boolean v0, p0, LSb/i5;->g:Z

    .line 70
    .line 71
    throw v1

    .line 72
    :goto_2
    iget-object v0, p0, LSb/i5;->j:LNj/J0;

    .line 73
    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 77
    .line 78
    .line 79
    :cond_5
    iput-object v1, p0, LSb/i5;->j:LNj/J0;

    .line 80
    .line 81
    iget-object v0, p0, LSb/i5;->i:LUj/d;

    .line 82
    .line 83
    if-eqz v0, :cond_6

    .line 84
    .line 85
    invoke-static {v0, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 86
    .line 87
    .line 88
    :cond_6
    iput-object v1, p0, LSb/i5;->i:LUj/d;

    .line 89
    .line 90
    return-void
.end method
