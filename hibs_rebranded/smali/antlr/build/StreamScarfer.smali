.class Lantlr/build/StreamScarfer;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field is:Ljava/io/InputStream;

.field tool:Lantlr/build/Tool;

.field type:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Ljava/lang/String;Lantlr/build/Tool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/build/StreamScarfer;->is:Ljava/io/InputStream;

    .line 5
    .line 6
    iput-object p2, p0, Lantlr/build/StreamScarfer;->type:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lantlr/build/StreamScarfer;->tool:Lantlr/build/Tool;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/InputStreamReader;

    .line 2
    .line 3
    iget-object v1, p0, Lantlr/build/StreamScarfer;->is:Ljava/io/InputStream;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/io/BufferedReader;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_0
    iget-object v2, p0, Lantlr/build/StreamScarfer;->type:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    const-string v3, "stdout"

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iget-object v2, p0, Lantlr/build/StreamScarfer;->tool:Lantlr/build/Tool;

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Lantlr/build/Tool;->stderr(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    :goto_1
    iget-object v2, p0, Lantlr/build/StreamScarfer;->tool:Lantlr/build/Tool;

    .line 42
    .line 43
    invoke-virtual {v2, v0}, Lantlr/build/Tool;->stdout(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 48
    .line 49
    .line 50
    :goto_3
    return-void
.end method
