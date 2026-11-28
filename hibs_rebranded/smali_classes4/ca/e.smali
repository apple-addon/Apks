.class public Lca/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lca/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lca/d;"
    }
.end annotation


# instance fields
.field public volatile a:Z

.field public b:Lca/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lca/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public c:Ljava/lang/Object;

.field public d:Lca/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lca/a<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lca/b;Ljava/lang/Object;Lca/a;)V
    .locals 0
    .param p2    # Ljava/lang/Object;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lca/b<",
            "TT;>;",
            "Ljava/lang/Object;",
            "Lca/a<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lca/e;->b:Lca/b;

    .line 5
    .line 6
    iput-object p2, p0, Lca/e;->c:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, Lca/e;->d:Lca/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public declared-synchronized cancel()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lca/e;->a:Z

    .line 4
    .line 5
    iget-object v0, p0, Lca/e;->b:Lca/b;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lca/e;->d:Lca/a;

    .line 10
    .line 11
    iget-object v2, p0, Lca/e;->c:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {v0, v1, v2}, Lca/b;->c(Lca/a;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lca/e;->b:Lca/b;

    .line 18
    .line 19
    iput-object v0, p0, Lca/e;->d:Lca/a;

    .line 20
    .line 21
    iput-object v0, p0, Lca/e;->c:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    monitor-exit p0

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit p0

    .line 29
    throw v0
.end method

.method public isCanceled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lca/e;->a:Z

    .line 2
    .line 3
    return v0
.end method
