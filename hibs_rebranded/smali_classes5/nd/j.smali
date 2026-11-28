.class public Lnd/j;
.super Lqd/a;
.source "SourceFile"

# interfaces
.implements Lnd/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lqd/a;",
        "Lnd/f<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public b:Lnd/f;


# direct methods
.method public constructor <init>(Lnd/f;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lqd/b;->getContext()Lqd/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lqd/a;-><init>(Lqd/f;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lnd/j;->b:Lnd/f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Object;Ljava/lang/Object;Lhd/f;)V
    .locals 1

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    iget-object v0, p0, Lnd/j;->b:Lnd/f;

    .line 3
    .line 4
    invoke-interface {v0, p1, p2, p3}, Lnd/f;->c(Ljava/lang/Object;Ljava/lang/Object;Lhd/f;)V

    .line 5
    .line 6
    .line 7
    monitor-exit p1

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p2

    .line 10
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw p2
.end method
