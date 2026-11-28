.class public final synthetic Lׅ/z32;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/a42;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/a42;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/z32;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/z32;->A:Lׅ/a42;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final В()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/z32;->A:Lׅ/a42;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const-wide v1, 0x7fffffffffffffffL

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    :try_start_0
    iput-wide v1, v0, Lׅ/a42;->А:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    const/4 v1, 0x0

    .line 13
    :try_start_1
    sget-object v2, Lׅ/p20;->D2:Lׅ/mt1;

    .line 14
    .line 15
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    sget-object v2, Lׅ/j3;->В:Lׅ/i3;

    .line 20
    .line 21
    invoke-virtual {v2}, Lׅ/i3;->B()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v2

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-enter v0

    .line 28
    :try_start_2
    iput-boolean v1, v0, Lׅ/a42;->A:Z

    .line 29
    .line 30
    invoke-virtual {v0}, Lׅ/a42;->В()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 31
    .line 32
    .line 33
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :catchall_1
    move-exception v1

    .line 36
    monitor-exit v0

    .line 37
    throw v1

    .line 38
    :goto_1
    monitor-enter v0

    .line 39
    :try_start_3
    iput-boolean v1, v0, Lׅ/a42;->A:Z

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/a42;->В()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 42
    .line 43
    .line 44
    monitor-exit v0

    .line 45
    throw v2

    .line 46
    :catchall_2
    move-exception v1

    .line 47
    monitor-exit v0

    .line 48
    throw v1

    .line 49
    :catchall_3
    move-exception v1

    .line 50
    monitor-exit v0

    .line 51
    throw v1
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/z32;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/z32;->A:Lׅ/a42;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-wide v1, v0, Lׅ/a42;->А:J

    .line 10
    .line 11
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v3

    .line 15
    cmp-long v5, v1, v3

    .line 16
    .line 17
    if-gtz v5, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lׅ/a42;->В()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v0

    .line 28
    throw v1

    .line 29
    :pswitch_0
    invoke-direct {p0}, Lׅ/z32;->В()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
