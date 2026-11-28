.class public LZ6/n$K$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n$K;->onSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/n$K;


# direct methods
.method public constructor <init>(LZ6/n$K;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 2
    .line 3
    iget-object v1, v0, LZ6/n$K;->e:LZ6/n;

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "read failed: "

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object p1, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 23
    .line 24
    iget-object v3, p1, LZ6/n$K;->c:[B

    .line 25
    .line 26
    iget v4, p1, LZ6/n$K;->a:I

    .line 27
    .line 28
    iget v5, p1, LZ6/n$K;->d:I

    .line 29
    .line 30
    iget-object v6, p1, LZ6/n$K;->b:LZ6/d;

    .line 31
    .line 32
    invoke-static/range {v1 .. v6}, LZ6/n;->G(LZ6/n;Ljava/lang/String;[BIILZ6/d;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onSuccess([B)V
    .locals 8

    .line 1
    const/4 v0, 0x6

    .line 2
    aget-byte v0, p1, v0

    .line 3
    .line 4
    and-int/lit16 v0, v0, 0xff

    .line 5
    .line 6
    iget-object v1, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 7
    .line 8
    iget-object v1, v1, LZ6/n$K;->e:LZ6/n;

    .line 9
    .line 10
    invoke-static {v1}, LZ6/n;->C(LZ6/n;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    monitor-enter v1

    .line 15
    :try_start_0
    iget-object v2, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 16
    .line 17
    iget v3, v2, LZ6/n$K;->a:I

    .line 18
    .line 19
    iget-object v2, v2, LZ6/n$K;->e:LZ6/n;

    .line 20
    .line 21
    invoke-static {v2}, LZ6/n;->D(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eq v3, v2, :cond_2

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object p1, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 34
    .line 35
    iget-object p1, p1, LZ6/n$K;->e:LZ6/n;

    .line 36
    .line 37
    invoke-static {p1}, LZ6/n;->E(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    :goto_0
    const-string p1, "UsbHidDeviceManager"

    .line 48
    .line 49
    const-string v0, "startImageTransfer() success ignored, transfer generation changed"

    .line 50
    .line 51
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 55
    .line 56
    iget-object p1, p1, LZ6/n$K;->b:LZ6/d;

    .line 57
    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    const-string v0, "cancelled by newer generation"

    .line 61
    .line 62
    invoke-interface {p1, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    monitor-exit v1

    .line 66
    return-void

    .line 67
    :cond_2
    if-nez v0, :cond_3

    .line 68
    .line 69
    const-string p1, "UsbHidDeviceManager"

    .line 70
    .line 71
    const-string v0, "startImageTransfer() got invalid transfer_id 0"

    .line 72
    .line 73
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 77
    .line 78
    iget-object v2, p1, LZ6/n$K;->e:LZ6/n;

    .line 79
    .line 80
    const-string v3, "invalid transfer_id 0"

    .line 81
    .line 82
    iget-object v4, p1, LZ6/n$K;->c:[B

    .line 83
    .line 84
    iget v5, p1, LZ6/n$K;->a:I

    .line 85
    .line 86
    iget v6, p1, LZ6/n$K;->d:I

    .line 87
    .line 88
    iget-object v7, p1, LZ6/n$K;->b:LZ6/d;

    .line 89
    .line 90
    invoke-static/range {v2 .. v7}, LZ6/n;->G(LZ6/n;Ljava/lang/String;[BIILZ6/d;)V

    .line 91
    .line 92
    .line 93
    monitor-exit v1

    .line 94
    return-void

    .line 95
    :cond_3
    iget-object v2, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 96
    .line 97
    iget-object v2, v2, LZ6/n$K;->e:LZ6/n;

    .line 98
    .line 99
    invoke-static {v2}, LZ6/n;->I(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 107
    .line 108
    iget-object v0, v0, LZ6/n$K;->e:LZ6/n;

    .line 109
    .line 110
    invoke-static {v0}, LZ6/n;->J(LZ6/n;)Ljava/util/concurrent/ArrayBlockingQueue;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_4

    .line 119
    .line 120
    iget-object v0, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 121
    .line 122
    iget-object v0, v0, LZ6/n$K;->e:LZ6/n;

    .line 123
    .line 124
    invoke-static {v0}, LZ6/n;->K(LZ6/n;)V

    .line 125
    .line 126
    .line 127
    :cond_4
    iget-object v0, p0, LZ6/n$K$a;->a:LZ6/n$K;

    .line 128
    .line 129
    iget-object v0, v0, LZ6/n$K;->b:LZ6/d;

    .line 130
    .line 131
    if-eqz v0, :cond_5

    .line 132
    .line 133
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 134
    .line 135
    .line 136
    :cond_5
    monitor-exit v1

    .line 137
    return-void

    .line 138
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 139
    throw p1
.end method
