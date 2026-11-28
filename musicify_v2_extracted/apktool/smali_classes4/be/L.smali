.class public final synthetic Lbe/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lbe/P;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lbe/P;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbe/L;->a:Lbe/P;

    .line 5
    .line 6
    iput p2, p0, Lbe/L;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final synthetic run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lbe/L;->a:Lbe/P;

    .line 2
    .line 3
    iget-object v0, v0, Lbe/P;->f:Lbe/Q;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    iput v1, v0, Lbe/Q;->G:I

    .line 7
    .line 8
    iget-object v1, v0, Lbe/Q;->F:Ljava/util/List;

    .line 9
    .line 10
    iget p0, p0, Lbe/L;->b:I

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_0
    iget-object v0, v0, Lbe/Q;->F:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lbe/k0;

    .line 30
    .line 31
    invoke-virtual {v2, p0}, Lbe/k0;->c(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    monitor-exit v1

    .line 38
    return-void

    .line 39
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw p0
.end method
