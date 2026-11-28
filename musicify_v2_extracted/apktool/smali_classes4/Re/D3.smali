.class public final LRe/D3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:LRe/B3;


# direct methods
.method public constructor <init>(LRe/B3;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, LRe/D3;->a:J

    .line 5
    .line 6
    iput-object p1, p0, LRe/D3;->b:LRe/B3;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, LRe/D3;->b:LRe/B3;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/O;->g()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LRe/B3;->p()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-wide v6, p0, LRe/D3;->a:J

    .line 14
    .line 15
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 20
    .line 21
    const-string v2, "Activity paused, time"

    .line 22
    .line 23
    invoke-virtual {v1, p0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v2, LRe/F3;

    .line 27
    .line 28
    iget-object v3, v0, LRe/B3;->g:LRe/C3;

    .line 29
    .line 30
    iget-object p0, v3, LRe/C3;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, LRe/B3;

    .line 33
    .line 34
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 35
    .line 36
    iget-object v1, v1, LRe/R0;->H:Lse/a;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 42
    .line 43
    .line 44
    move-result-wide v4

    .line 45
    invoke-direct/range {v2 .. v7}, LRe/F3;-><init>(LRe/C3;JJ)V

    .line 46
    .line 47
    .line 48
    iput-object v2, v3, LRe/C3;->a:Ljava/lang/Object;

    .line 49
    .line 50
    iget-object p0, p0, LRe/B3;->c:Lcom/google/android/gms/internal/measurement/j0;

    .line 51
    .line 52
    const-wide/16 v3, 0x7d0

    .line 53
    .line 54
    invoke-virtual {p0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 55
    .line 56
    .line 57
    iget-object p0, v0, LRe/u1;->a:LRe/R0;

    .line 58
    .line 59
    iget-object p0, p0, LRe/R0;->g:LRe/j;

    .line 60
    .line 61
    invoke-virtual {p0}, LRe/j;->t()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-eqz p0, :cond_0

    .line 66
    .line 67
    iget-object p0, v0, LRe/B3;->f:LRe/H3;

    .line 68
    .line 69
    iget-object p0, p0, LRe/H3;->c:LRe/G3;

    .line 70
    .line 71
    invoke-virtual {p0}, LRe/v;->a()V

    .line 72
    .line 73
    .line 74
    :cond_0
    return-void
.end method
