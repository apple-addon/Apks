.class public final synthetic Lׅ/cd0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:J

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;JI)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/cd0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/cd0;->X:Ljava/lang/Object;

    .line 4
    .line 5
    iput-wide p2, p0, Lׅ/cd0;->A:J

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final В()Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/cd0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/md0;

    .line 4
    .line 5
    iget-wide v1, p0, Lׅ/cd0;->A:J

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-wide v3, v0, Lׅ/md0;->O:J

    .line 9
    .line 10
    iget-wide v5, v0, Lׅ/md0;->О:J

    .line 11
    .line 12
    const/4 v7, 0x1

    .line 13
    const/4 v8, 0x0

    .line 14
    cmp-long v9, v3, v5

    .line 15
    .line 16
    if-gez v9, :cond_0

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-wide/16 v3, 0x1

    .line 21
    .line 22
    add-long/2addr v5, v3

    .line 23
    iput-wide v5, v0, Lׅ/md0;->О:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    monitor-exit v0

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    sget-object v2, Lׅ/t10;->x:Lׅ/t10;

    .line 31
    .line 32
    invoke-virtual {v0, v2, v2, v1}, Lׅ/md0;->В(Lׅ/t10;Lׅ/t10;Ljava/io/IOException;)V

    .line 33
    .line 34
    .line 35
    const-wide/16 v1, -0x1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :try_start_1
    iget-object v3, v0, Lׅ/md0;->f:Lׅ/ud0;

    .line 39
    .line 40
    invoke-virtual {v3, v7, v8, v8}, Lׅ/ud0;->Х(IIZ)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catch_0
    move-exception v3

    .line 45
    sget-object v4, Lׅ/t10;->x:Lׅ/t10;

    .line 46
    .line 47
    invoke-virtual {v0, v4, v4, v3}, Lׅ/md0;->В(Lׅ/t10;Lׅ/t10;Ljava/io/IOException;)V

    .line 48
    .line 49
    .line 50
    :goto_1
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0

    .line 55
    :catchall_0
    move-exception v1

    .line 56
    monitor-exit v0

    .line 57
    throw v1
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lׅ/cd0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/cd0;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/wb1;

    .line 9
    .line 10
    iget-wide v1, p0, Lׅ/cd0;->A:J

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    iget-boolean v3, v0, Lׅ/wb1;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    :goto_0
    monitor-exit v0

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    :try_start_1
    iget-object v3, v0, Lׅ/wb1;->K:Lׅ/v92;

    .line 20
    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-boolean v4, v0, Lׅ/wb1;->С:Z

    .line 25
    .line 26
    const/4 v5, -0x1

    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    iget v4, v0, Lׅ/wb1;->C:I

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    goto :goto_3

    .line 34
    :cond_2
    const/4 v4, -0x1

    .line 35
    :goto_1
    iget v6, v0, Lׅ/wb1;->C:I

    .line 36
    .line 37
    const/4 v7, 0x1

    .line 38
    add-int/2addr v6, v7

    .line 39
    iput v6, v0, Lׅ/wb1;->C:I

    .line 40
    .line 41
    iput-boolean v7, v0, Lׅ/wb1;->С:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    .line 43
    monitor-exit v0

    .line 44
    const/4 v6, 0x2

    .line 45
    const/4 v8, 0x0

    .line 46
    if-eq v4, v5, :cond_3

    .line 47
    .line 48
    new-instance v3, Ljava/net/SocketTimeoutException;

    .line 49
    .line 50
    new-instance v5, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    const-string v9, "sent ping but didn\'t receive pong within "

    .line 53
    .line 54
    invoke-direct {v5, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-wide v9, v0, Lׅ/wb1;->A:J

    .line 58
    .line 59
    invoke-virtual {v5, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v9, "ms (after "

    .line 63
    .line 64
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    sub-int/2addr v4, v7

    .line 68
    const-string v7, " successful ping/pongs)"

    .line 69
    .line 70
    invoke-static {v4, v7, v5}, Lׅ/fw1;->Х(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-direct {v3, v4}, Ljava/net/SocketTimeoutException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0, v3, v8, v6}, Lׅ/wb1;->B(Lׅ/wb1;Ljava/lang/Exception;Lokhttp3/Response;I)V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    :try_start_2
    sget-object v4, Lokio/ByteString;->EMPTY:Lokio/ByteString;

    .line 82
    .line 83
    const-string v5, "payload"

    .line 84
    .line 85
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const/16 v5, 0x9

    .line 89
    .line 90
    invoke-virtual {v3, v4, v5}, Lׅ/v92;->В(Lokio/ByteString;I)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :catch_0
    move-exception v3

    .line 95
    invoke-static {v0, v3, v8, v6}, Lׅ/wb1;->B(Lׅ/wb1;Ljava/lang/Exception;Lokhttp3/Response;I)V

    .line 96
    .line 97
    .line 98
    :goto_2
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    return-object v0

    .line 103
    :goto_3
    monitor-exit v0

    .line 104
    throw v1

    .line 105
    :pswitch_0
    invoke-direct {p0}, Lׅ/cd0;->В()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    return-object v0

    .line 110
    nop

    .line 111
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
