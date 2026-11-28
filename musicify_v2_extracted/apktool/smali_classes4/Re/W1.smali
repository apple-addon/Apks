.class public final LRe/W1;
.super LRe/v;
.source "MusicApp"


# instance fields
.field public final synthetic e:LRe/I1;


# direct methods
.method public constructor <init>(LRe/I1;LRe/w1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/W1;->e:LRe/I1;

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
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    iget-object p0, p0, LRe/W1;->e:LRe/I1;

    .line 4
    .line 5
    invoke-virtual {p0}, LRe/O;->h()LRe/I1;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v1, LRe/V1;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p0, v1, LRe/V1;->a:LRe/I1;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 20
    .line 21
    .line 22
    return-void
.end method
