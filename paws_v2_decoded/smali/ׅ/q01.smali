.class public final Lׅ/q01;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public final B:Lׅ/gu0;

.field public А:Z

.field public final В:Lcom/maxmpz/widget/MsgBus;

.field public final х:Lׅ/v8;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;Landroid/os/Looper;Lcom/maxmpz/widget/StateBus;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p3}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lׅ/q01;->В:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    new-instance v0, Lׅ/gu0;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, p1}, Lׅ/gu0;-><init>(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lׅ/q01;->B:Lׅ/gu0;

    .line 23
    .line 24
    const p1, 0x7f0d0223

    .line 25
    .line 26
    .line 27
    invoke-interface {p3, p1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iput p1, p0, Lׅ/q01;->A:I

    .line 32
    .line 33
    new-instance p1, Lׅ/v8;

    .line 34
    .line 35
    const/16 p3, 0xd

    .line 36
    .line 37
    invoke-direct {p1, p0, p2, p3}, Lׅ/v8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lׅ/q01;->х:Lׅ/v8;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final A(Z)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/q01;->А:Z

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/q01;->B:Lׅ/gu0;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    const v3, 0x7f0d0095

    .line 12
    .line 13
    .line 14
    iget-object v4, p0, Lׅ/q01;->В:Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    invoke-interface {v4, v3, v2, v2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lׅ/q01;->X(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return v0

    .line 25
    :cond_1
    return v2
.end method

.method public final B(ZLandroid/net/Uri;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lׅ/q01;->B:Lׅ/gu0;

    .line 3
    .line 4
    invoke-virtual {v1, v0, p2}, Lׅ/gu0;->x(ZLandroid/net/Uri;)I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    invoke-virtual {v1, v2}, Lׅ/gu0;->y(I)V

    .line 9
    .line 10
    .line 11
    if-lez v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lׅ/q01;->A(Z)Z

    .line 14
    .line 15
    .line 16
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    return p1

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return v0

    .line 21
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v2, "failed to move to uri="

    .line 24
    .line 25
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const-string v1, "PSMilkHelper"

    .line 36
    .line 37
    invoke-static {v1, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 38
    .line 39
    .line 40
    return v0
.end method

.method public final X(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/q01;->А:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/q01;->B:Lׅ/gu0;

    .line 7
    .line 8
    iget v1, v0, Lׅ/gu0;->A:I

    .line 9
    .line 10
    sget-object v2, Lׅ/u01;->a:Lׅ/yf0;

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Lׅ/zf0;->у(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-wide v1, v0, Lׅ/xt0;->В:J

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/xt0;->B:Landroid/net/Uri;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const-wide/16 v1, -0x1

    .line 29
    .line 30
    const-string v0, ""

    .line 31
    .line 32
    :goto_0
    sget-object v3, Lׅ/u01;->b:Lׅ/fn0;

    .line 33
    .line 34
    invoke-virtual {v3, v1, v2}, Lׅ/gn0;->у(J)V

    .line 35
    .line 36
    .line 37
    sget-object v1, Lׅ/u01;->d:Lׅ/yx1;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    sget-object p1, Lׅ/u01;->Н:Lׅ/u01;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lׅ/m30;->c(Z)V

    .line 48
    .line 49
    .line 50
    :cond_2
    iput-boolean v0, p0, Lׅ/q01;->А:Z

    .line 51
    .line 52
    return-void
.end method

.method public final x()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/q01;->х:Lׅ/v8;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 5
    .line 6
    .line 7
    iget v2, p0, Lׅ/q01;->A:I

    .line 8
    .line 9
    if-lez v2, :cond_1

    .line 10
    .line 11
    sget-object v2, Lׅ/q20;->f:Lׅ/pt1;

    .line 12
    .line 13
    iget v2, v2, Lׅ/zf0;->А:I

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lׅ/q01;->B:Lׅ/gu0;

    .line 18
    .line 19
    iget v2, v2, Lׅ/gu0;->A:I

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    if-eq v2, v3, :cond_0

    .line 23
    .line 24
    const/4 v3, 0x3

    .line 25
    if-ne v2, v3, :cond_1

    .line 26
    .line 27
    :cond_0
    sget-object v2, Lׅ/q20;->E:Lׅ/pt1;

    .line 28
    .line 29
    iget v3, v2, Lׅ/zf0;->А:I

    .line 30
    .line 31
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    iget v2, v2, Lׅ/zf0;->А:I

    .line 39
    .line 40
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    int-to-long v1, v1

    .line 45
    const-wide/16 v4, 0x3e8

    .line 46
    .line 47
    mul-long v1, v1, v4

    .line 48
    .line 49
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public final А(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/q01;->B:Lׅ/gu0;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    sget-object v1, Lׅ/q20;->f:Lׅ/pt1;

    .line 6
    .line 7
    iget v1, v1, Lׅ/zf0;->А:I

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget v1, p0, Lׅ/q01;->A:I

    .line 12
    .line 13
    if-gtz v1, :cond_1

    .line 14
    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    const/4 v1, 0x1

    .line 17
    :try_start_0
    invoke-virtual {v0, p1}, Lׅ/gu0;->A(Z)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-lez p1, :cond_2

    .line 22
    .line 23
    iput-boolean v1, p0, Lׅ/q01;->А:Z

    .line 24
    .line 25
    iget-object p1, v0, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 26
    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, Lׅ/q01;->В:Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    const v2, 0x7f0d0095

    .line 32
    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-interface {v0, v2, v3, v3, p1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    const-string v0, "PSMilkHelper"

    .line 41
    .line 42
    const-string v2, ""

    .line 43
    .line 44
    invoke-static {v0, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 45
    .line 46
    .line 47
    :cond_2
    iget-object p1, p0, Lׅ/q01;->х:Lׅ/v8;

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/q01;->B:Lׅ/gu0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 9
    .line 10
    .line 11
    iput-object v2, v0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 12
    .line 13
    iput-object v2, v0, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 14
    .line 15
    :cond_0
    iget-object v1, v0, Lׅ/gu0;->x:Landroid/database/Cursor;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 20
    .line 21
    .line 22
    iput-object v2, v0, Lׅ/gu0;->x:Landroid/database/Cursor;

    .line 23
    .line 24
    :cond_1
    iput-object v2, v0, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 25
    .line 26
    iget-object v1, v0, Lׅ/gu0;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 31
    .line 32
    .line 33
    iput-object v2, v0, Lׅ/gu0;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 34
    .line 35
    :cond_2
    iget-object v1, v0, Lׅ/gu0;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 40
    .line 41
    .line 42
    iput-object v2, v0, Lׅ/gu0;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 43
    .line 44
    :cond_3
    iget-object v1, v0, Lׅ/gu0;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 45
    .line 46
    if-eqz v1, :cond_4

    .line 47
    .line 48
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 49
    .line 50
    .line 51
    iput-object v2, v0, Lׅ/gu0;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 52
    .line 53
    :cond_4
    return-void
.end method

.method public final Х()V
    .locals 8

    .line 1
    sget-object v0, Lׅ/u01;->a:Lׅ/yf0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/q01;->B:Lׅ/gu0;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lׅ/gu0;->Х(I)Z

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lׅ/q01;->А:Z

    .line 12
    .line 13
    sget-object v1, Lׅ/u01;->b:Lׅ/fn0;

    .line 14
    .line 15
    iget-wide v1, v1, Lׅ/gn0;->B:J

    .line 16
    .line 17
    sget-object v3, Lׅ/u01;->d:Lׅ/yx1;

    .line 18
    .line 19
    iget-object v3, v3, Lׅ/zx1;->А:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v3, v4}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    :goto_0
    sget-object v3, Lׅ/cu0;->x:Lׅ/cu0;

    .line 52
    .line 53
    sget-object v3, Lׅ/bh1;->B:Landroid/net/Uri;

    .line 54
    .line 55
    invoke-virtual {v3}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v3, v4}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    :goto_1
    const-wide/16 v4, -0x1

    .line 72
    .line 73
    const/4 v6, 0x0

    .line 74
    cmp-long v7, v1, v4

    .line 75
    .line 76
    if-eqz v7, :cond_2

    .line 77
    .line 78
    if-eqz v3, :cond_2

    .line 79
    .line 80
    invoke-virtual {p0, v6, v3}, Lׅ/q01;->B(ZLandroid/net/Uri;)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    :cond_2
    if-nez v6, :cond_3

    .line 85
    .line 86
    sget-object v1, Lׅ/cu0;->x:Lׅ/cu0;

    .line 87
    .line 88
    sget-object v1, Lׅ/bh1;->B:Landroid/net/Uri;

    .line 89
    .line 90
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    const-string v2, "1"

    .line 95
    .line 96
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {p0, v0, v1}, Lׅ/q01;->B(ZLandroid/net/Uri;)Z

    .line 105
    .line 106
    .line 107
    :cond_3
    return-void
.end method

.method public final х(IJ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/q01;->B:Lׅ/gu0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lׅ/gu0;->X(IJ)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/q01;->x()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p1}, Lׅ/q01;->A(Z)Z

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v1, "handleMilkToPresetId FAILED id="

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p2, " posHint="

    .line 28
    .line 29
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string p2, "PSMilkHelper"

    .line 40
    .line 41
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    return-void
.end method
