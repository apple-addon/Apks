.class public final synthetic Lbe/O;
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
    iput-object p1, p0, Lbe/O;->a:Lbe/P;

    .line 5
    .line 6
    iput p2, p0, Lbe/O;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lbe/O;->a:Lbe/P;

    .line 2
    .line 3
    iget-object v1, v0, Lbe/P;->f:Lbe/Q;

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    iput v2, v1, Lbe/Q;->y:I

    .line 7
    .line 8
    iput v2, v1, Lbe/Q;->z:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput-object v2, v1, Lbe/Q;->u:Lbe/d;

    .line 12
    .line 13
    iput-object v2, v1, Lbe/Q;->v:Ljava/lang/String;

    .line 14
    .line 15
    const-wide/16 v3, 0x0

    .line 16
    .line 17
    iput-wide v3, v1, Lbe/Q;->w:D

    .line 18
    .line 19
    invoke-virtual {v1}, Lbe/Q;->n()V

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    iput-boolean v3, v1, Lbe/Q;->x:Z

    .line 24
    .line 25
    iput-object v2, v1, Lbe/Q;->A:Lbe/y;

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    iput v2, v1, Lbe/Q;->G:I

    .line 29
    .line 30
    iget-object v2, v1, Lbe/Q;->F:Ljava/util/List;

    .line 31
    .line 32
    iget p0, p0, Lbe/O;->b:I

    .line 33
    .line 34
    monitor-enter v2

    .line 35
    :try_start_0
    iget-object v1, v1, Lbe/Q;->F:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Lbe/k0;

    .line 52
    .line 53
    invoke-virtual {v3, p0}, Lbe/k0;->d(I)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p0

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    iget-object p0, v0, Lbe/P;->f:Lbe/Q;

    .line 61
    .line 62
    invoke-virtual {p0}, Lbe/Q;->h()V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lbe/Q;->l:Lbe/P;

    .line 66
    .line 67
    iget-object v1, p0, Lke/f;->g:Landroid/os/Looper;

    .line 68
    .line 69
    const-string v2, "castDeviceControllerListenerKey"

    .line 70
    .line 71
    invoke-static {v1, v0, v2}, Lle/i;->a(Landroid/os/Looper;Ljava/lang/Object;Ljava/lang/String;)Lle/h;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object v0, v0, Lle/h;->c:Lle/h$a;

    .line 76
    .line 77
    const-string v1, "Key must not be null"

    .line 78
    .line 79
    invoke-static {v0, v1}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const/16 v1, 0x20df

    .line 83
    .line 84
    invoke-virtual {p0, v0, v1}, Lke/f;->c(Lle/h$a;I)LVe/F;

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :goto_1
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 89
    throw p0
.end method
