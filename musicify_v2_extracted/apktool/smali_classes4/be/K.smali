.class public final synthetic Lbe/K;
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
    iput-object p1, p0, Lbe/K;->a:Lbe/P;

    .line 5
    .line 6
    iput p2, p0, Lbe/K;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final synthetic run()V
    .locals 4

    .line 1
    iget v0, p0, Lbe/K;->b:I

    .line 2
    .line 3
    iget-object p0, p0, Lbe/K;->a:Lbe/P;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-object p0, p0, Lbe/P;->f:Lbe/Q;

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    iput v0, p0, Lbe/Q;->G:I

    .line 12
    .line 13
    iput-boolean v1, p0, Lbe/Q;->n:Z

    .line 14
    .line 15
    iput-boolean v1, p0, Lbe/Q;->o:Z

    .line 16
    .line 17
    iget-object v2, p0, Lbe/Q;->F:Ljava/util/List;

    .line 18
    .line 19
    monitor-enter v2

    .line 20
    :try_start_0
    iget-object p0, p0, Lbe/Q;->F:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lbe/k0;

    .line 37
    .line 38
    invoke-virtual {v0}, Lbe/k0;->a()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    monitor-exit v2

    .line 45
    return-void

    .line 46
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p0

    .line 48
    :cond_1
    iget-object v2, p0, Lbe/P;->f:Lbe/Q;

    .line 49
    .line 50
    iput v1, v2, Lbe/Q;->G:I

    .line 51
    .line 52
    iget-object v1, v2, Lbe/Q;->F:Ljava/util/List;

    .line 53
    .line 54
    monitor-enter v1

    .line 55
    :try_start_1
    iget-object v2, v2, Lbe/Q;->F:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    check-cast v3, Lbe/k0;

    .line 72
    .line 73
    invoke-virtual {v3, v0}, Lbe/k0;->b(I)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :catchall_1
    move-exception p0

    .line 78
    goto :goto_3

    .line 79
    :cond_2
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 80
    iget-object p0, p0, Lbe/P;->f:Lbe/Q;

    .line 81
    .line 82
    invoke-virtual {p0}, Lbe/Q;->h()V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :goto_3
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 87
    throw p0
.end method
