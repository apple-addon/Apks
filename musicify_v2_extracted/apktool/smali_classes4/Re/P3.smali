.class public final LRe/P3;
.super LRe/v;
.source "MusicApp"


# instance fields
.field public final synthetic e:LRe/Q3;


# direct methods
.method public constructor <init>(LRe/Q3;LRe/w1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/P3;->e:LRe/Q3;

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
    .locals 2

    .line 1
    iget-object p0, p0, LRe/P3;->e:LRe/Q3;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/Q3;->p()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "Starting upload from DelayedRunnable"

    .line 11
    .line 12
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, LRe/T3;->b:LRe/c4;

    .line 18
    .line 19
    invoke-virtual {p0}, LRe/c4;->k0()V

    .line 20
    .line 21
    .line 22
    return-void
.end method
