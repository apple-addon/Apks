.class public final Lׅ/g11;
.super Landroid/content/BroadcastReceiver;
.source "_"


# instance fields
.field public B:Ljava/lang/Object;

.field public А:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public constructor <init>(Lׅ/k21;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/g11;->В:I

    .line 2
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    iput-object p1, p0, Lׅ/g11;->B:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/vb1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/g11;->В:I

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    iput-object p1, p0, Lׅ/g11;->А:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    iget p1, p0, Lׅ/g11;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/net/Uri;->getSchemeSpecificPart()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    const-string p2, "com.google.android.gms"

    .line 19
    .line 20
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget-object p1, p0, Lׅ/g11;->А:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lׅ/vb1;

    .line 30
    .line 31
    iget-object p1, p1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 32
    .line 33
    const/4 p1, 0x0

    .line 34
    throw p1

    .line 35
    :pswitch_0
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0, p1}, Lׅ/g11;->В(Landroid/content/BroadcastReceiver$PendingResult;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lׅ/g11;->B:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Lׅ/k21;

    .line 45
    .line 46
    const/16 p2, 0x17

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const-wide/16 v0, 0xfa

    .line 53
    .line 54
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public В(Landroid/content/BroadcastReceiver$PendingResult;)V
    .locals 2

    .line 1
    :try_start_0
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 2
    :try_start_1
    iget-object v0, p0, Lׅ/g11;->А:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, Landroid/content/BroadcastReceiver$PendingResult;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    iput-object p1, p0, Lׅ/g11;->А:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    .line 16
    :try_start_2
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_1
    move-exception p1

    .line 19
    goto :goto_2

    .line 20
    :goto_1
    monitor-exit p0

    .line 21
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 22
    :goto_2
    const-string v0, "PSForegroundProtectorReceiver"

    .line 23
    .line 24
    const-string v1, ""

    .line 25
    .line 26
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 27
    .line 28
    .line 29
    return-void
.end method
