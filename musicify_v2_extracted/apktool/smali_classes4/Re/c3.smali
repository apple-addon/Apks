.class public final LRe/c3;
.super LRe/v;
.source "MusicApp"


# instance fields
.field public final synthetic e:LRe/K2;


# direct methods
.method public constructor <init>(LRe/K2;LRe/R0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/c3;->e:LRe/K2;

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
    .locals 1

    .line 1
    iget-object p0, p0, LRe/c3;->e:LRe/K2;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "Tasks have been queued for a long time"

    .line 8
    .line 9
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
