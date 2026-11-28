.class public final synthetic LRe/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/f;


# instance fields
.field public synthetic a:LRe/k0;

.field public synthetic b:J


# virtual methods
.method public final onFailure(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object p1, p0, LRe/i0;->a:LRe/k0;

    .line 2
    .line 3
    iget-object p1, p1, LRe/k0;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 4
    .line 5
    iget-wide v0, p0, LRe/i0;->b:J

    .line 6
    .line 7
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
