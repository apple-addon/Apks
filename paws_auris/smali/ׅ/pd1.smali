.class public final Lׅ/pd1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public A:Ljava/lang/Object;

.field public final synthetic B:I

.field public X:Ljava/lang/Object;

.field public x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/pd1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p3, p0, Lׅ/pd1;->B:I

    iput-object p4, p0, Lׅ/pd1;->A:Ljava/lang/Object;

    iput-object p1, p0, Lׅ/pd1;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/pd1;->x:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final В()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/pd1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ri2;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/ri2;->х:Lׅ/ui2;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/ui2;->d:Ljava/util/HashMap;

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/pd1;->X:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Ljava/lang/String;

    .line 12
    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lׅ/tj;

    .line 19
    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lׅ/pd1;->x:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v2, v0}, Lׅ/tj;->В(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    sget-object v0, Lׅ/ui2;->h:Lׅ/sn0;

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    new-array v2, v2, [Ljava/lang/Object;

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    aput-object v1, v2, v3

    .line 38
    .line 39
    const-string v1, "Discarded message for unknown namespace \'%s\'"

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception v1

    .line 46
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    throw v1
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/pd1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/pd1;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/rv2;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/rv2;->e:Ljava/util/HashMap;

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_0
    iget-object v0, v0, Lׅ/rv2;->e:Ljava/util/HashMap;

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/pd1;->X:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lׅ/tj;

    .line 24
    .line 25
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v1, p0, Lׅ/pd1;->x:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    invoke-interface {v0, v1}, Lׅ/tj;->В(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, p0, Lׅ/pd1;->X:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Ljava/lang/String;

    .line 39
    .line 40
    sget-object v1, Lׅ/rv2;->w:Lׅ/sn0;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    new-array v2, v2, [Ljava/lang/Object;

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    aput-object v0, v2, v3

    .line 47
    .line 48
    const-string v0, "Discarded message for unknown namespace \'%s\'"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    throw v0

    .line 57
    :pswitch_0
    invoke-direct {p0}, Lׅ/pd1;->В()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_1
    :try_start_2
    iget-object v0, p0, Lׅ/pd1;->A:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lׅ/s60;

    .line 64
    .line 65
    invoke-virtual {v0}, Lׅ/s60;->call()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 69
    goto :goto_1

    .line 70
    :catch_0
    const/4 v0, 0x0

    .line 71
    :goto_1
    iget-object v1, p0, Lׅ/pd1;->X:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, Lׅ/t60;

    .line 74
    .line 75
    iget-object v2, p0, Lׅ/pd1;->x:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, Landroid/os/Handler;

    .line 78
    .line 79
    new-instance v3, Lׅ/kk2;

    .line 80
    .line 81
    const/16 v4, 0x10

    .line 82
    .line 83
    invoke-direct {v3, v1, v4, v0}, Lׅ/kk2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
