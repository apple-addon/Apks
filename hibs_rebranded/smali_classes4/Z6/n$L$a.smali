.class public LZ6/n$L$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n$L;->onSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/n$L;


# direct methods
.method public constructor <init>(LZ6/n$L;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$L$a;->a:LZ6/n$L;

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
    .locals 4

    .line 1
    iget-object v0, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 2
    .line 3
    iget-object v0, v0, LZ6/n$L;->f:LZ6/n;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "read failed: "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v1, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 23
    .line 24
    iget-object v2, v1, LZ6/n$L;->b:LZ6/q;

    .line 25
    .line 26
    iget-object v3, v1, LZ6/n$L;->e:LZ6/q;

    .line 27
    .line 28
    iget v1, v1, LZ6/n$L;->a:I

    .line 29
    .line 30
    invoke-static {v0, p1, v2, v3, v1}, LZ6/n;->O(LZ6/n;Ljava/lang/String;LZ6/q;LZ6/q;I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onSuccess([B)V
    .locals 4

    .line 1
    iget-object p1, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 2
    .line 3
    iget-object p1, p1, LZ6/n$L;->f:LZ6/n;

    .line 4
    .line 5
    invoke-static {p1}, LZ6/n;->C(LZ6/n;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    monitor-enter p1

    .line 10
    :try_start_0
    iget-object v0, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 11
    .line 12
    iget v1, v0, LZ6/n$L;->a:I

    .line 13
    .line 14
    iget-object v0, v0, LZ6/n$L;->f:LZ6/n;

    .line 15
    .line 16
    invoke-static {v0}, LZ6/n;->D(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eq v1, v0, :cond_0

    .line 25
    .line 26
    const-string v0, "UsbHidDeviceManager"

    .line 27
    .line 28
    const-string v1, "sendImageData() success ignored, transfer generation changed"

    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    monitor-exit p1

    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto/16 :goto_1

    .line 37
    .line 38
    :cond_0
    iget-object v0, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 39
    .line 40
    iget-object v0, v0, LZ6/n$L;->f:LZ6/n;

    .line 41
    .line 42
    invoke-static {v0}, LZ6/n;->I(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    const-string v0, "UsbHidDeviceManager"

    .line 53
    .line 54
    const-string v1, "sendImageData() imageTransferId is 0, transfer already reset"

    .line 55
    .line 56
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 60
    .line 61
    iget-object v0, v0, LZ6/n$L;->b:LZ6/q;

    .line 62
    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    const-string v1, "imageTransferId is 0"

    .line 66
    .line 67
    invoke-interface {v0, v1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    monitor-exit p1

    .line 71
    return-void

    .line 72
    :cond_2
    iget-object v0, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 73
    .line 74
    iget-object v0, v0, LZ6/n$L;->b:LZ6/q;

    .line 75
    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    invoke-interface {v0}, LZ6/q;->onSuccess()V

    .line 79
    .line 80
    .line 81
    :cond_3
    iget-object v0, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 82
    .line 83
    iget-object v0, v0, LZ6/n$L;->f:LZ6/n;

    .line 84
    .line 85
    invoke-static {v0}, LZ6/n;->L(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 93
    .line 94
    iget-object v0, v0, LZ6/n$L;->f:LZ6/n;

    .line 95
    .line 96
    invoke-static {v0}, LZ6/n;->M(LZ6/n;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_4

    .line 105
    .line 106
    iget-object v0, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 107
    .line 108
    iget-object v0, v0, LZ6/n$L;->f:LZ6/n;

    .line 109
    .line 110
    invoke-static {v0}, LZ6/n;->L(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    iget-object v1, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 119
    .line 120
    iget-object v2, v1, LZ6/n$L;->c:[B

    .line 121
    .line 122
    array-length v2, v2

    .line 123
    iget v3, v1, LZ6/n$L;->d:I

    .line 124
    .line 125
    add-int/2addr v2, v3

    .line 126
    add-int/lit8 v2, v2, -0x1

    .line 127
    .line 128
    div-int/2addr v2, v3

    .line 129
    if-ge v0, v2, :cond_4

    .line 130
    .line 131
    iget-object v0, v1, LZ6/n$L;->f:LZ6/n;

    .line 132
    .line 133
    iget-object v2, v1, LZ6/n$L;->b:LZ6/q;

    .line 134
    .line 135
    iget-object v3, v1, LZ6/n$L;->e:LZ6/q;

    .line 136
    .line 137
    iget v1, v1, LZ6/n$L;->a:I

    .line 138
    .line 139
    invoke-static {v0, v2, v3, v1}, LZ6/n;->N(LZ6/n;LZ6/q;LZ6/q;I)V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_4
    const-string v0, "UsbHidDeviceManager"

    .line 144
    .line 145
    const-string v1, "sendImageData() sent all image data, Next, endAlbumArtTransfer()..."

    .line 146
    .line 147
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, LZ6/n$L$a;->a:LZ6/n$L;

    .line 151
    .line 152
    iget-object v1, v0, LZ6/n$L;->f:LZ6/n;

    .line 153
    .line 154
    iget-object v0, v0, LZ6/n$L;->e:LZ6/q;

    .line 155
    .line 156
    invoke-virtual {v1, v0}, LZ6/n;->i0(LZ6/q;)V

    .line 157
    .line 158
    .line 159
    :goto_0
    monitor-exit p1

    .line 160
    return-void

    .line 161
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 162
    throw v0
.end method
