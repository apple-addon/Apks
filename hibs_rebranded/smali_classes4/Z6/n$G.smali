.class public LZ6/n$G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->J0(LZ6/e$d;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "LZ6/p;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Loa/c;

.field public final synthetic b:I

.field public final synthetic c:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$G;->c:LZ6/n;

    .line 2
    .line 3
    iput p2, p0, LZ6/n$G;->b:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private a()V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n$G;->a:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LZ6/n$G;->a:Loa/c;

    .line 10
    .line 11
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public b(LZ6/p;)V
    .locals 4

    .line 1
    iget-object v0, p0, LZ6/n$G;->c:LZ6/n;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, LZ6/n$G;->b:I

    .line 5
    .line 6
    iget-object v2, p0, LZ6/n$G;->c:LZ6/n;

    .line 7
    .line 8
    invoke-static {v2}, LZ6/n;->h(LZ6/n;)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-ne v1, v2, :cond_2

    .line 13
    .line 14
    iget-object v1, p0, LZ6/n$G;->c:LZ6/n;

    .line 15
    .line 16
    invoke-static {v1}, LZ6/n;->F(LZ6/n;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 17
    .line 18
    .line 19
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_0
    :try_start_1
    iget-object v1, p0, LZ6/n$G;->c:LZ6/n;

    .line 24
    .line 25
    invoke-virtual {p1}, LZ6/p;->c()Landroid/hardware/usb/UsbInterface;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {v1, p1}, LZ6/n;->R(LZ6/n;Landroid/hardware/usb/UsbInterface;)Landroid/hardware/usb/UsbInterface;

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LZ6/n$G;->c:LZ6/n;

    .line 33
    .line 34
    invoke-static {p1}, LZ6/n;->F(LZ6/n;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, LZ6/n$G;->c:LZ6/n;

    .line 39
    .line 40
    invoke-static {v2}, LZ6/n;->Q(LZ6/n;)Landroid/hardware/usb/UsbInterface;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const/4 v3, 0x1

    .line 45
    invoke-virtual {v1, v2, v3}, Landroid/hardware/usb/UsbDeviceConnection;->claimInterface(Landroid/hardware/usb/UsbInterface;Z)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-static {p1, v1}, LZ6/n;->V(LZ6/n;Z)Z

    .line 50
    .line 51
    .line 52
    const-string p1, "UsbHidDeviceManager"

    .line 53
    .line 54
    new-instance v1, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v2, "initReportTypeFromDevice: "

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    iget-object v2, p0, LZ6/n$G;->c:LZ6/n;

    .line 65
    .line 66
    invoke-static {v2}, LZ6/n;->U(LZ6/n;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {p1, v1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, LZ6/n$G;->c:LZ6/n;

    .line 81
    .line 82
    invoke-static {p1}, LZ6/n;->U(LZ6/n;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_1

    .line 87
    .line 88
    iget-object p1, p0, LZ6/n$G;->c:LZ6/n;

    .line 89
    .line 90
    invoke-static {p1}, LZ6/n;->W(LZ6/n;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :catchall_0
    move-exception p1

    .line 95
    goto :goto_1

    .line 96
    :cond_1
    const-string p1, "UsbHidDeviceManager"

    .line 97
    .line 98
    const-string v1, "initReportTypeFromDevice Failed!!"

    .line 99
    .line 100
    invoke-static {p1, v1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 101
    .line 102
    .line 103
    :goto_0
    :try_start_2
    iget-object p1, p0, LZ6/n$G;->c:LZ6/n;

    .line 104
    .line 105
    iget v1, p0, LZ6/n$G;->b:I

    .line 106
    .line 107
    invoke-static {p1, v1}, LZ6/n;->S(LZ6/n;I)V

    .line 108
    .line 109
    .line 110
    monitor-exit v0

    .line 111
    return-void

    .line 112
    :catchall_1
    move-exception p1

    .line 113
    goto :goto_3

    .line 114
    :goto_1
    iget-object v1, p0, LZ6/n$G;->c:LZ6/n;

    .line 115
    .line 116
    iget v2, p0, LZ6/n$G;->b:I

    .line 117
    .line 118
    invoke-static {v1, v2}, LZ6/n;->S(LZ6/n;I)V

    .line 119
    .line 120
    .line 121
    throw p1

    .line 122
    :cond_2
    :goto_2
    monitor-exit v0

    .line 123
    return-void

    .line 124
    :goto_3
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 125
    throw p1
.end method

.method public onComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n$G;->c:LZ6/n;

    .line 2
    .line 3
    iget v1, p0, LZ6/n$G;->b:I

    .line 4
    .line 5
    invoke-static {v0, v1}, LZ6/n;->S(LZ6/n;I)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, LZ6/n$G;->a()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n$G;->c:LZ6/n;

    .line 2
    .line 3
    iget v1, p0, LZ6/n$G;->b:I

    .line 4
    .line 5
    invoke-static {v0, v1}, LZ6/n;->S(LZ6/n;I)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, LZ6/n$G;->a()V

    .line 9
    .line 10
    .line 11
    const-string v0, "UsbHidDeviceManager"

    .line 12
    .line 13
    const-string v1, "initReportTypeFromDevice Failed!!"

    .line 14
    .line 15
    invoke-static {v0, v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LZ6/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ6/n$G;->b(LZ6/p;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$G;->a:Loa/c;

    .line 2
    .line 3
    return-void
.end method
