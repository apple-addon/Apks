.class public final LRe/j2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LRe/I1;


# direct methods
.method public constructor <init>(LRe/I1;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/j2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    iput-object p3, p0, LRe/j2;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, LRe/j2;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p1, p0, LRe/j2;->d:LRe/I1;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LRe/j2;->d:LRe/I1;

    .line 2
    .line 3
    iget-object v0, v0, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    invoke-static {v0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {v2, v0}, LRe/K2;->B(Z)LRe/k4;

    .line 11
    .line 12
    .line 13
    move-result-object v6

    .line 14
    new-instance v1, LRe/i3;

    .line 15
    .line 16
    iget-object v3, p0, LRe/j2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    iget-object v4, p0, LRe/j2;->b:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v5, p0, LRe/j2;->c:Ljava/lang/String;

    .line 21
    .line 22
    invoke-direct/range {v1 .. v6}, LRe/i3;-><init>(LRe/K2;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;LRe/k4;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, v1}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
