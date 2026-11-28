.class public final synthetic Lqg/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lqg/i;

.field public final synthetic b:Ljava/lang/Runnable;

.field public final synthetic c:Lqg/j$a;


# direct methods
.method public synthetic constructor <init>(Lqg/i;Ljava/lang/Runnable;Lqg/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqg/g;->a:Lqg/i;

    .line 5
    .line 6
    iput-object p2, p0, Lqg/g;->b:Ljava/lang/Runnable;

    .line 7
    .line 8
    iput-object p3, p0, Lqg/g;->c:Lqg/j$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lqg/g;->a:Lqg/i;

    .line 2
    .line 3
    new-instance v1, LJ4/F2;

    .line 4
    .line 5
    iget-object v2, p0, Lqg/g;->c:Lqg/j$a;

    .line 6
    .line 7
    iget-object p0, p0, Lqg/g;->b:Ljava/lang/Runnable;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-direct {v1, p0, v3, v2}, LJ4/F2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, v0, Lqg/i;->a:Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
