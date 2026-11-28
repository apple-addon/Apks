.class public final LIh/t$a;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "LAh/b;",
        ">;",
        "Ljava/lang/Runnable;",
        "LDh/e<",
        "LAh/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x3f2c4fd6dc101621L


# instance fields
.field public final a:LIh/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIh/t<",
            "*>;"
        }
    .end annotation
.end field

.field public b:J

.field public c:Z

.field public d:Z


# direct methods
.method public constructor <init>(LIh/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIh/t<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/t$a;->a:LIh/t;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, LAh/b;

    .line 2
    .line 3
    invoke-static {p0, p1}, LEh/b;->n(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LIh/t$a;->a:LIh/t;

    .line 7
    .line 8
    monitor-enter p1

    .line 9
    :try_start_0
    iget-boolean v0, p0, LIh/t$a;->d:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LIh/t$a;->a:LIh/t;

    .line 14
    .line 15
    iget-object p0, p0, LIh/t;->b:LIh/r;

    .line 16
    .line 17
    invoke-virtual {p0}, LIh/r;->j()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    monitor-exit p1

    .line 24
    return-void

    .line 25
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p0
.end method

.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LIh/t$a;->a:LIh/t;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, LIh/t;->j(LIh/t$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
