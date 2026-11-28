.class public LE5/r$b;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "HandlerLeak"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE5/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:LE5/r;


# direct methods
.method public constructor <init>(LE5/r;Landroid/os/Looper;)V
    .locals 0
    .param p1    # LE5/r;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, LE5/r$b;->a:LE5/r;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 12
    .param p1    # Landroid/os/Message;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {}, LE5/r;->a()J

    .line 12
    .line 13
    .line 14
    move-result-wide v3

    .line 15
    invoke-static {}, LE5/r;->m()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    int-to-long v5, p1

    .line 20
    invoke-static {}, LE5/r;->o()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    const-string v7, ""

    .line 25
    .line 26
    if-eqz p1, :cond_3

    .line 27
    .line 28
    const-wide/16 v8, 0x0

    .line 29
    .line 30
    cmp-long p1, v5, v8

    .line 31
    .line 32
    if-eqz p1, :cond_3

    .line 33
    .line 34
    cmp-long p1, v3, v8

    .line 35
    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    cmp-long p1, v1, v3

    .line 39
    .line 40
    if-gtz p1, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object p1, p0, LE5/r$b;->a:LE5/r;

    .line 44
    .line 45
    invoke-static {p1}, LE5/r;->c(LE5/r;)LE5/r$b;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-wide/16 v10, 0x1f4

    .line 50
    .line 51
    invoke-virtual {p1, v0, v10, v11}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 52
    .line 53
    .line 54
    const-wide/16 v10, 0x3c

    .line 55
    .line 56
    mul-long v5, v5, v10

    .line 57
    .line 58
    sub-long/2addr v1, v3

    .line 59
    const-wide/16 v3, 0x3e8

    .line 60
    .line 61
    div-long/2addr v1, v3

    .line 62
    sub-long/2addr v5, v1

    .line 63
    cmp-long p1, v5, v8

    .line 64
    .line 65
    if-gtz p1, :cond_2

    .line 66
    .line 67
    iget-object p1, p0, LE5/r$b;->a:LE5/r;

    .line 68
    .line 69
    invoke-static {p1, v7}, LE5/r;->b(LE5/r;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, LE5/r$b;->a:LE5/r;

    .line 73
    .line 74
    invoke-static {p1}, LE5/r;->d(LE5/r;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, LE5/r$b;->a:LE5/r;

    .line 78
    .line 79
    invoke-virtual {p1}, LE5/r;->g()V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    invoke-static {v5, v6}, LE5/r;->e(J)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_4

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iget-object v0, p0, LE5/r$b;->a:LE5/r;

    .line 102
    .line 103
    invoke-static {v0, p1}, LE5/r;->b(LE5/r;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    :goto_0
    iget-object p1, p0, LE5/r$b;->a:LE5/r;

    .line 108
    .line 109
    invoke-static {p1, v7}, LE5/r;->b(LE5/r;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    :cond_4
    :goto_1
    return-void
.end method
