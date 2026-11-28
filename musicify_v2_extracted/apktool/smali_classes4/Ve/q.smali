.class public final LVe/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/B;


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:LVe/b;

.field public final c:LVe/F;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;LVe/b;LVe/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVe/q;->a:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    iput-object p2, p0, LVe/q;->b:LVe/b;

    .line 7
    .line 8
    iput-object p3, p0, LVe/q;->c:LVe/F;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LVe/k;)V
    .locals 1

    .line 1
    new-instance v0, LVe/p;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LVe/p;-><init>(LVe/q;LVe/k;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LVe/q;->a:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
