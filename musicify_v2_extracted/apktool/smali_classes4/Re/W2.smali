.class public final LRe/W2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/k4;

.field public final synthetic b:Z

.field public final synthetic c:LRe/i4;

.field public final synthetic d:LRe/K2;


# direct methods
.method public constructor <init>(LRe/K2;LRe/k4;ZLRe/i4;)V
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
    iput-object p2, p0, LRe/W2;->a:LRe/k4;

    .line 5
    .line 6
    iput-boolean p3, p0, LRe/W2;->b:Z

    .line 7
    .line 8
    iput-object p4, p0, LRe/W2;->c:LRe/i4;

    .line 9
    .line 10
    iput-object p1, p0, LRe/W2;->d:LRe/K2;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/W2;->d:LRe/K2;

    .line 2
    .line 3
    iget-object v1, v0, LRe/K2;->d:LRe/U;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "Discarding data. Failed to set user property"

    .line 12
    .line 13
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v2, p0, LRe/W2;->a:LRe/k4;

    .line 20
    .line 21
    iget-boolean v3, p0, LRe/W2;->b:Z

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object p0, p0, LRe/W2;->c:LRe/i4;

    .line 28
    .line 29
    :goto_0
    invoke-virtual {v0, v1, p0, v2}, LRe/K2;->q(LRe/U;Loe/a;LRe/k4;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, LRe/K2;->A()V

    .line 33
    .line 34
    .line 35
    return-void
.end method
