.class public final LRe/Q2;
.super LRe/v;
.source "MusicApp"


# instance fields
.field public final synthetic e:LRe/K2;


# direct methods
.method public constructor <init>(LRe/K2;LRe/R0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/Q2;->e:LRe/K2;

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
    iget-object p0, p0, LRe/Q2;->e:LRe/K2;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/O;->g()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LRe/K2;->w()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "Inactivity, disconnecting from the service"

    .line 17
    .line 18
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, LRe/K2;->v()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
