.class public final LRe/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/i;

.field public final synthetic b:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;LRe/i;)V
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
    iput-object p2, p0, LRe/g1;->a:LRe/i;

    .line 5
    .line 6
    iput-object p1, p0, LRe/g1;->b:LRe/V0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LRe/g1;->b:LRe/V0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/V0;->f:LRe/c4;

    .line 4
    .line 5
    invoke-virtual {v1}, LRe/c4;->i0()V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LRe/g1;->a:LRe/i;

    .line 9
    .line 10
    iget-object v1, p0, LRe/i;->c:LRe/i4;

    .line 11
    .line 12
    invoke-virtual {v1}, LRe/i4;->a()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, LRe/i;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, LRe/c4;->T(Ljava/lang/String;)LRe/k4;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0, p0, v1}, LRe/c4;->p(LRe/i;LRe/k4;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, LRe/i;->a:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, LRe/c4;->T(Ljava/lang/String;)LRe/k4;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0, p0, v1}, LRe/c4;->N(LRe/i;LRe/k4;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method
