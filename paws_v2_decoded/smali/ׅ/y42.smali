.class public final Lׅ/y42;
.super Ljava/lang/Thread;
.source "_"


# instance fields
.field public final synthetic A:Z

.field public final synthetic B:Lokhttp3/Request;

.field public final synthetic X:Z

.field public final synthetic x:Lׅ/z42;


# direct methods
.method public constructor <init>(Lׅ/z42;Lokhttp3/Request;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/y42;->x:Lׅ/z42;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/y42;->B:Lokhttp3/Request;

    .line 4
    .line 5
    iput-boolean p3, p0, Lׅ/y42;->A:Z

    .line 6
    .line 7
    iput-boolean p4, p0, Lׅ/y42;->X:Z

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/y42;->B:Lokhttp3/Request;

    .line 2
    .line 3
    const-string v1, "checkUpdate FAIL  FAIL url="

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    :try_start_0
    iget-object v4, p0, Lׅ/y42;->x:Lׅ/z42;

    .line 8
    .line 9
    iget-object v4, v4, Lׅ/z42;->А:Lokhttp3/OkHttpClient;

    .line 10
    .line 11
    invoke-virtual {v4, v0}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-interface {v4}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 16
    .line 17
    .line 18
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 19
    :try_start_1
    invoke-virtual {v4}, Lokhttp3/Response;->isSuccessful()Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-eqz v5, :cond_3

    .line 24
    .line 25
    invoke-virtual {v4}, Lokhttp3/Response;->isRedirect()Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-nez v5, :cond_3

    .line 30
    .line 31
    invoke-virtual {v4}, Lokhttp3/Response;->code()I

    .line 32
    .line 33
    .line 34
    move-result v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 35
    const/16 v6, 0xc8

    .line 36
    .line 37
    if-eq v5, v6, :cond_0

    .line 38
    .line 39
    invoke-static {v4}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    :try_start_2
    invoke-virtual {v4}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 44
    .line 45
    .line 46
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 47
    if-eqz v5, :cond_1

    .line 48
    .line 49
    :try_start_3
    invoke-virtual {v5}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception v2

    .line 55
    goto :goto_3

    .line 56
    :cond_1
    :goto_0
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 60
    if-eqz v6, :cond_2

    .line 61
    .line 62
    invoke-static {v5}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v4}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    const/4 v6, -0x1

    .line 70
    const/16 v7, 0xa

    .line 71
    .line 72
    :try_start_4
    invoke-static {v2, v3, v6, v7, v3}, Lcom/maxmpz/utils/ParseUtils;->parseInt(Ljava/lang/String;IIII)I

    .line 73
    .line 74
    .line 75
    move-result v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 76
    move-object v2, v5

    .line 77
    goto :goto_1

    .line 78
    :catchall_1
    move-exception v5

    .line 79
    move-object v8, v5

    .line 80
    move-object v5, v2

    .line 81
    move-object v2, v8

    .line 82
    goto :goto_3

    .line 83
    :cond_3
    :goto_1
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 84
    .line 85
    .line 86
    :goto_2
    invoke-static {v4}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 87
    .line 88
    .line 89
    goto :goto_4

    .line 90
    :catchall_2
    move-exception v4

    .line 91
    move-object v5, v2

    .line 92
    move-object v2, v4

    .line 93
    move-object v4, v5

    .line 94
    :goto_3
    :try_start_5
    const-string v6, "UpdateCheckHelper"

    .line 95
    .line 96
    new-instance v7, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v7, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {v6, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 113
    .line 114
    .line 115
    invoke-static {v5}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :goto_4
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 120
    .line 121
    new-instance v1, Lׅ/pa;

    .line 122
    .line 123
    iget-boolean v2, p0, Lׅ/y42;->A:Z

    .line 124
    .line 125
    iget-boolean v4, p0, Lׅ/y42;->X:Z

    .line 126
    .line 127
    invoke-direct {v1, p0, v3, v2, v4}, Lׅ/pa;-><init>(Lׅ/y42;IZZ)V

    .line 128
    .line 129
    .line 130
    if-eqz v4, :cond_4

    .line 131
    .line 132
    const-wide/16 v2, 0x0

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_4
    const-wide/16 v2, 0x3e8

    .line 136
    .line 137
    :goto_5
    invoke-virtual {v0, v1, v2, v3}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :catchall_3
    move-exception v0

    .line 142
    invoke-static {v5}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v4}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 146
    .line 147
    .line 148
    throw v0
.end method
