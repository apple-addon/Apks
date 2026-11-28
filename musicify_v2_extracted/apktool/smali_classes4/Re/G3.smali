.class public final LRe/G3;
.super LRe/v;
.source "MusicApp"


# instance fields
.field public final synthetic e:LRe/H3;


# direct methods
.method public constructor <init>(LRe/H3;LRe/w1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/G3;->e:LRe/H3;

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
    iget-object p0, p0, LRe/G3;->e:LRe/H3;

    .line 2
    .line 3
    iget-object v0, p0, LRe/H3;->d:LRe/B3;

    .line 4
    .line 5
    invoke-virtual {v0}, LRe/O;->g()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LRe/H3;->d:LRe/B3;

    .line 9
    .line 10
    iget-object v1, v0, LRe/u1;->a:LRe/R0;

    .line 11
    .line 12
    iget-object v1, v1, LRe/R0;->H:Lse/a;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-virtual {p0, v1, v2, v3, v3}, LRe/H3;->a(JZZ)Z

    .line 23
    .line 24
    .line 25
    iget-object p0, v0, LRe/u1;->a:LRe/R0;

    .line 26
    .line 27
    iget-object v0, p0, LRe/R0;->Q:LRe/w;

    .line 28
    .line 29
    invoke-static {v0}, LRe/R0;->d(LRe/O;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LRe/R0;->H:Lse/a;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 38
    .line 39
    .line 40
    move-result-wide v1

    .line 41
    invoke-virtual {v0, v1, v2}, LRe/w;->m(J)V

    .line 42
    .line 43
    .line 44
    return-void
.end method
